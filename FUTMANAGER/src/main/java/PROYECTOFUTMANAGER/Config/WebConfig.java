package PROYECTOFUTMANAGER.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración global de CORS.
 * Permite que la aplicación React (http://localhost:5173) se comunique
 * con este backend sin restricciones de origen cruzado.
 *
 * Al centralizar la configuración aquí, los @RestController no necesitan
 * la anotación @CrossOrigin individualmente.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600); // Cache preflight durante 1 hora
    }
}
