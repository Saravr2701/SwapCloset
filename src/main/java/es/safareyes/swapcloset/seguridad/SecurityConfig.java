package es.safareyes.swapcloset.seguridad;

import es.safareyes.swapcloset.service.UsuarioAplicacionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity

public class SecurityConfig {
    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(UsuarioAplicacionService detallesService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider proveedor = new DaoAuthenticationProvider(detallesService);
        proveedor.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(proveedor);
    }

    @Bean
    SecurityFilterChain cadenaApi(HttpSecurity http, JWTService jwtService, UsuarioAplicacionService usuarioDetailsService) throws Exception {
        return http
                .securityMatcher("/**")
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/usuario/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/informes/actividad").hasAnyAuthority("ADMINISTRADOR","MODERADOR")
                        .requestMatchers(HttpMethod.GET, "/api/v1/prendas/prendasPaginadas").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/estilos").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/categorias").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/fotos/*").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/prendas/crearPrenda", "/api/v1/prendas/*/fotos", "/api/v1/solicitudes/crearSolicitud")
                        .hasAuthority("USUARIO")
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/prendas/*/publicarPrenda", "/api/v1/solicitudes/*/estado/cambiarEstadoSolicitud")
                        .hasAuthority("USUARIO")
                        .requestMatchers(HttpMethod.GET, "/api/v1/usuarios/me")
                        .hasAuthority("USUARIO")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/usuarios/me", "/api/v1/prendas/*/modificarPrenda")
                        .hasAuthority("USUARIO")
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/prendas/eliminarPrendaLogico/*")
                        .hasAnyAuthority("USUARIO", "ADMINISTRADOR", "MODERADOR")
                        .anyRequest().authenticated())
                .addFilterBefore(
                        new JwtAuthenticationFilter(jwtService, usuarioDetailsService),
                        UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(
                                (request, response, exception) -> response.sendError(401, "No autenticado"))
                )
                .build();
    }
}
