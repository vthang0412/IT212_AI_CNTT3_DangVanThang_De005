import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public CustomAccessDeniedHandler accessDeniedHandler() {

        return new CustomAccessDeniedHandler();

    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http

                .exceptionHandling(exception ->

                        exception

                                .accessDeniedHandler(accessDeniedHandler())

                );

        return http.build();

    }

}