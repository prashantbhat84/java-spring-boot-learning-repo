
package com.duesteer.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import tools.jackson.databind.cfg.CoercionAction;
import tools.jackson.databind.cfg.CoercionInputShape;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.type.LogicalType;

@Configuration
public class StrictJacksonConfig {

    @Bean
    public JsonMapper jsonMapper() {
        return JsonMapper.builder()
                .withCoercionConfig(LogicalType.Float, config -> {
                    config.setCoercion(
                            CoercionInputShape.String,
                            CoercionAction.Fail);
                })
                .withCoercionConfig(LogicalType.Textual, config -> {
                    config.setCoercion(
                            CoercionInputShape.Integer,
                            CoercionAction.Fail);

                    config.setCoercion(
                            CoercionInputShape.Float,
                            CoercionAction.Fail);

                    config.setCoercion(
                            CoercionInputShape.Boolean,
                            CoercionAction.Fail);
                })
                .build();
    }

}
