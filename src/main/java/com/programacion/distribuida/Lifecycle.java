package com.programacion.distribuida;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import io.vertx.mutiny.core.Vertx;
import io.vertx.mutiny.ext.consul.ConsulClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import java.net.InetAddress;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class Lifecycle {

    @Inject
    @ConfigProperty(name = "consul.host", defaultValue = "127.0.0.22")
    String consulHost;

    @Inject
    @ConfigProperty(name = "consul.port", defaultValue = "8500")
    Integer consulPort;

    @Inject
    @ConfigProperty(name = "quarkus.http.port")
    Integer appPort;

    String serviceId;

    void init(@Observes StartupEvent event, Vertx vertx) throws Exception {

        ConsulClientOptions options = new ConsulClientOptions().setHost(consulHost).setPort(consulPort);
        ConsulClient consulClient = ConsulClient.create(vertx, options);

        serviceId = UUID.randomUUID().toString();

        var ipAddress = InetAddress.getLocalHost();
        var tags = List.of(
                "traefik.enable=true",
                "traefik.http.routers.todo-app.rule=PathPrefix(`/todo-app`)",
                "traefik.http.routers.todo-app.middlewares=strip-prefix-todos",
                "traefik.http.middlewares.strip-prefix-todos.stripPrefix.prefixes=/todo-app"
        );

        ServiceOptions serviceOptions = new ServiceOptions()
                .setName("todo-app")
                .setId(serviceId)
                .setAddress(ipAddress.getHostAddress())
                .setPort(appPort)
                .setTags(tags);
        consulClient.registerServiceAndAwait(serviceOptions);
    }

    void stop(@Observes ShutdownEvent event, Vertx vertx) {
        ConsulClientOptions options = new ConsulClientOptions().setHost(consulHost).setPort(consulPort);
        ConsulClient consulClient = ConsulClient.create(vertx, options);
        consulClient.deregisterServiceAndAwait(serviceId);
    }
}
