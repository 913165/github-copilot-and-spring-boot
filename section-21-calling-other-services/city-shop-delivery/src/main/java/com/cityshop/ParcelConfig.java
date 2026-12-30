package com.cityshop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(group = "parcel", types = ParcelClient.class)
public class ParcelConfig {

    @Bean
    RestClientHttpServiceGroupConfigurer parcelKey(
            @Value("${PARCEL_KEY}") String key) {
        return groups -> groups.filterByName("parcel")
                .forEachClient((group, builder) ->
                        builder.defaultHeader("X-Shop-Key", key));
    }
}
