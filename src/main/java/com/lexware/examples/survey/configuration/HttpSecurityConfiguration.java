package com.lexware.examples.survey.configuration;

import com.lexware.examples.survey.controller.UserController;
import com.lexware.examples.survey.security.SurveyBasicAuthenticationEntryPoint;
import com.lexware.examples.survey.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.www.BasicAuthenticationEntryPoint;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.ArrayList;
import java.util.List;

/**
 * Spring SecurityConfiguration
 *
 *
 */
@Configuration
@EnableWebSecurity
public class HttpSecurityConfiguration extends WebSecurityConfigurerAdapter {
    private static final String REALM = "SURVEY_REALM";
    private static final String ANT_INDEX_HTML = "/index.html";
    private static final String ANT_ROOT = "/";
    private static final String ANT_CSS = "/css/**";
    private static final String ANT_JS = "/js/**";
    private static final String ANT_FRONTEND_DEPENDENCIES = "/node_modules/**";

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public HttpSecurityConfiguration(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    public BasicAuthenticationEntryPoint basicAuthenticationEntryPoint() {
        return new SurveyBasicAuthenticationEntryPoint(REALM);
    }

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userService).passwordEncoder(passwordEncoder);
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .cors()
                .and()
                // using custom Entrypoint for disabling browser credentials dialog
                .httpBasic()
                .authenticationEntryPoint(basicAuthenticationEntryPoint())

                // permitting required resources
                .and()
                .authorizeRequests()
                .antMatchers(HttpMethod.POST, "/api"+ UserController.PATH_USERS).permitAll()
                .antMatchers(HttpMethod.GET, ANT_INDEX_HTML, ANT_ROOT, ANT_CSS, ANT_JS,
                        ANT_FRONTEND_DEPENDENCIES).permitAll()
                .anyRequest().authenticated()

                // setting custom user details service
                .and().userDetailsService(userService)
                .csrf().disable();
    }

    @Bean
    public CorsFilter corsFilter() {
        List<String> allowedOrigins = new ArrayList<>();
        allowedOrigins.add("http://localhost:5000");
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.setAllowedOrigins(allowedOrigins);
        config.addAllowedMethod("GET");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("PUT");
        config.addAllowedMethod("DELETE");
        config.addAllowedMethod("OPTIONS");
        config.addAllowedHeader("*");
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
