package com.example.msproductospersonalizados.app.clients;

import com.example.msproductospersonalizados.app.dtos.ProductoBaseDTO;
import com.example.msproductospersonalizados.app.exceptions.ServicioNoDisponibleException;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

// Unico lugar que sabe COMO se habla con msproductobase (URL, HTTP, errores).
// Para el service es como un repositorio: pide un producto base por id y no le importa de donde sale.
@Component
public class ProductoBaseClient {

  private final RestClient restClient;

  // Pide el builder @LoadBalanced de RestClientConfig (sin la anotacion recibiria el @Primary, que no usa Eureka)
  public ProductoBaseClient(@LoadBalanced RestClient.Builder builder) {
    // "msproductobase" es el spring.application.name del otro servicio: Eureka lo traduce a IP y puerto
    this.restClient = builder.baseUrl("http://msproductobase").build();
  }

  // Distingue dos situaciones muy distintas:
  // - El servicio contesto "no existe" (404)  -> Optional vacio
  // - El servicio no contesto o fallo         -> ServicioNoDisponibleException
  public Optional<ProductoBaseDTO> buscarPorId(Long id) {
    try {
      return Optional.ofNullable(restClient.get()
          .uri("/producto-base/{id}", id)
          .retrieve()
          .body(ProductoBaseDTO.class)); // convierte el JSON en nuestro DTO
    } catch (HttpClientErrorException.NotFound e) {
      return Optional.empty();
    } catch (RestClientException | IllegalStateException e) {
      // IllegalStateException: Eureka no tiene ninguna instancia de msproductobase registrada
      throw new ServicioNoDisponibleException("msproductobase no esta disponible, proba de nuevo en unos segundos", e);
    }
  }
}
