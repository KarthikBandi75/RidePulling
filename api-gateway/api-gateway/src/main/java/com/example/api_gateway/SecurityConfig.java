//package com.example.api_gateway;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
//import org.springframework.security.config.web.server.ServerHttpSecurity;
//import org.springframework.security.web.server.SecurityWebFilterChain;
//
//@Configuration
//@EnableWebFluxSecurity
//public class SecurityConfig {
//
//    @Bean
//    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
//
//        http
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//                .authorizeExchange(exchange -> exchange
//                        .pathMatchers("/user-service/auth/login", "/user-service/auth/register").permitAll()
//                        .anyExchange().authenticated()
//                )
//                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable);
//
//        return http.build();
//    }
//}
//



package com.example.api_gateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable) // we are not doing session based thats why we disabled
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable) //
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable) // default security behaviour we disable
                .authorizeExchange(exchange -> exchange
                        // VERY IMPORTANT: allow ALL auth endpoints of user-service
                        .pathMatchers("/user-service/auth/**").permitAll()

                        // Allow actuator/eureka if needed
                        .pathMatchers("/eureka/**").permitAll()

                        // All other requests must pass JWT filter (not blocked here)
                        .anyExchange().permitAll()
                )
                .build();
    }
}