package pe.edu.vallegrande.pedidos.infraestructure.adapter.out.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import pe.edu.vallegrande.pedidos.application.port.out.IProductoClientPort;
import pe.edu.vallegrande.pedidos.domain.model.Producto;
import reactor.core.publisher.Mono;

@Component
public class ProductoClientAdapter implements IProductoClientPort {

    private final WebClient webClient;

    public ProductoClientAdapter(@Value("${servicios.productos-url}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public Mono<Producto> findById(Long id) {
        return null;
    }

    @Override
    public Mono<Producto> decreaseStock(Long id, Integer quantity) {
        return null;
    }

}