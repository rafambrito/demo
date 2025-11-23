package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.example.demo.out.client.MeuServicoExternoClient;
import com.example.demo.out.client.MeuServicoExternoClientFake;

@Configuration
@Profile({"test", "dev"})
public class TestClientConfig {
	
	@Bean
    public MeuServicoExternoClient meuServicoExternoClient() {
        return new MeuServicoExternoClientFake();
    }
}
