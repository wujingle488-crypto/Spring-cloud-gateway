package edu.biwu.springcloudgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class SpringCloudGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringCloudGatewayApplication.class, args);
	}

	/*网关路由的配置*/
	/*@Bean
	public RouteLocator someRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()
				.route("order-feign-consumer",
						ps -> ps.path("/order/**").uri("http://localhost:8080/order"))
				.route("user-feign-provider",
						ps -> ps.path("/user/**").uri("http://localhost:8081/user")).build();
	}*/

}
