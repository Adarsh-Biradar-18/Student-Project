package studentManagement.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class ApplicationSwaggerConfig {

	@Bean
	OpenAPI openApi() {
		Server localhost=new Server();
		localhost.setUrl("http://localhost:8090");
		localhost.setDescription("Local Environment");
		
		Server development=new Server();
		development.setUrl("http://192:243:67:8089");
		development.setDescription("Dev Environment");
		
		Contact contact=new Contact();
		contact.setEmail("adarshbirdar1718@gmail.com");
		contact.setName("Adarsh");
		
		Info info=new Info().title("Student Management Demo Applicatioin")
				.version("1.0").contact(contact)
				.description("This documentation exposes API endpoints"+" to manage student application");
		
		
		return new OpenAPI().info(info).servers(List.of(localhost,development));
	}
}
