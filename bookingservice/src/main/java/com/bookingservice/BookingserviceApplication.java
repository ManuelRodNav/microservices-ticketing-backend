	package com.bookingservice;

	import org.springframework.boot.SpringApplication;
	import org.springframework.boot.autoconfigure.SpringBootApplication;

	import io.swagger.v3.oas.annotations.OpenAPIDefinition;
	import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
	import io.swagger.v3.oas.annotations.info.Info;
	import io.swagger.v3.oas.annotations.security.SecurityRequirement;
	import io.swagger.v3.oas.annotations.security.SecurityScheme;
	import io.swagger.v3.oas.annotations.servers.Server;
	import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
	@OpenAPIDefinition(info = @Info(title = "Booking Service API", version = "1.0", description = "API for managing bookings in the ticketing system"),
	security = @SecurityRequirement(name = "Keycloack"),
	servers = {@Server(url = "http://localhost:8081")
	})
	@SecurityScheme(
		name = "Keycloak",
		type = SecuritySchemeType.HTTP,
		bearerFormat = "JWT",
		scheme = "bearer"
	)

	@SpringBootApplication
	public class BookingserviceApplication {
	
		public static void main(String[] args) {
			SpringApplication.run(BookingserviceApplication.class, args);
		}

	}
