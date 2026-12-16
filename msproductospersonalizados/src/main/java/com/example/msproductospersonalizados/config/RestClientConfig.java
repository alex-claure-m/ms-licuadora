package com.example.msproductospersonalizados.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

// Configuracion para llamar a OTROS microservicios por su NOMBRE en Eureka.
@Configuration
public class RestClientConfig {

  // @LoadBalanced: cuando se pida "http://msproductobase/...", en vez de buscar un host llamado
  // "msproductobase" en internet, se le pregunta a Eureka en que IP/puerto esta (ej: localhost:8081).
  // Asi ningun servicio tiene puertos hardcodeados de los otros.
  // Para usarlo hay que pedirlo con @LoadBalanced (ver ProductoBaseClient).
  @Bean
  @LoadBalanced
  public RestClient.Builder loadBalancedRestClientBuilder() {
    return RestClient.builder();
  }

  // OJO, ESTE TAMBIEN HACE FALTA: el propio cliente de Eureka usa un RestClient.Builder para
  // registrarse en http://localhost:8700. Si el unico builder que existe es el @LoadBalanced,
  // Eureka lo agarra, intenta resolver "localhost" como si fuera un microservicio y el servicio
  // NUNCA se registra (error "No instances available for localhost").
  // @Primary = este es el que se usa cuando alguien pide un builder sin aclarar cual.
  @Bean
  @Primary
  public RestClient.Builder restClientBuilder() {
    return RestClient.builder();
  }
}
