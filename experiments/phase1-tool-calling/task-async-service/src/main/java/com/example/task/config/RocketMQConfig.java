package com.example.task.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.converter.MessageConverter;

/**
 * RocketMQ Configuration
 */
@Configuration
public class RocketMQConfig {

    /**
     * JSON message converter for RocketMQ template
     */
    // Uncomment if you need custom message conversion
    // @Bean
    // public MessageConverter messageConverter(ObjectMapper objectMapper) {
    //     MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
    //     converter.setObjectMapper(objectMapper);
    //     return converter;
    // }
}
