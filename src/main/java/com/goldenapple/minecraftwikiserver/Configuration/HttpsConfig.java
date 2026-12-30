package com.goldenapple.minecraftwikiserver.Configuration;

import com.goldenapple.minecraftwikiserver.MinecraftWikiServerApp;
import com.goldenapple.minecraftwikiserver.model.AppConfigStruct;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.Ssl;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HttpsConfig {
    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory>
    httpsCustomizer() {
        AppConfigStruct app_config = MinecraftWikiServerApp.get_server_file_list();
        return factory -> {
            factory.setSsl(Ssl.forBundle("web"));
        };
    }
}
