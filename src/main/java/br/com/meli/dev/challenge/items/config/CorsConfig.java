package br.com.meli.dev.challenge.items.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // registra configuração Web MVC (CORS)
class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // aplica CORS aos endpoints da API
        registry.addMapping("/api/**")
                // em dev, liberar todos; em prod, restrinja domínios
                .allowedOriginPatterns("*")
                // GET não exige preflight, mas incluir OPTIONS evita edge cases
                .allowedMethods("GET", "OPTIONS")
                // cabeçalhos comuns aceitos; ajuste se o frontend enviar custom headers
                .allowedHeaders("Origin", "Content-Type", "Accept", "Authorization")
                // não usar credenciais com wildcard de origem (boa prática e evita erro de CORS)
                .allowCredentials(false)
                // cache do preflight (em segundos)
                .maxAge(3600);
    }
}
