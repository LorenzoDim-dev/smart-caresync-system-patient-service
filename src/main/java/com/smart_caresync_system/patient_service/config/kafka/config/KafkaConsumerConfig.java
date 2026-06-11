package com.smart_caresync_system.patient_service.config.kafka.config;

import com.smart_caresync_system.patient_service.config.kafka.event.AppointmentApprovedEvent;
import com.smart_caresync_system.patient_service.config.kafka.event.AppointmentRejectedEvent;
import com.smart_caresync_system.patient_service.config.kafka.event.AppointmentScheduledEvent;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.converter.RecordMessageConverter;
import org.springframework.kafka.support.converter.StringJacksonJsonMessageConverter;
import org.springframework.kafka.support.mapping.DefaultJacksonJavaTypeMapper;
import org.springframework.kafka.support.mapping.JacksonJavaTypeMapper;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableKafka
public class KafkaConsumerConfig {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Bean
    public ConsumerFactory<String, Object> appointmentScheduledEventConsumerFactory() {

        Map<String, Object> configProps = new HashMap<>();

        configProps.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );
        configProps.put(
                JacksonJsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );
        configProps.put(
                JacksonJsonDeserializer.TRUSTED_PACKAGES,
                "*"
        );
        configProps.put(
                JacksonJsonDeserializer.VALUE_DEFAULT_TYPE,
                AppointmentScheduledEvent.class.getName()
        );

//        var jacksonDeserializer = new JacksonJsonDeserializer<>();
//        jacksonDeserializer.addTrustedPackages("*");

        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), new JacksonJsonDeserializer<>());
    }

    @Bean
    public ConsumerFactory<String, Object> appointmentApprovedEventConsumerFactory() {

        Map<String, Object> configProps = new HashMap<>();

        configProps.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );
        configProps.put(
                JacksonJsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );
        configProps.put(
                JacksonJsonDeserializer.TRUSTED_PACKAGES,
                "*"
        );
        configProps.put(
                JacksonJsonDeserializer.VALUE_DEFAULT_TYPE,
                AppointmentApprovedEvent.class.getName()
        );


        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), new JacksonJsonDeserializer<>());
    }

    @Bean
    public ConsumerFactory<String, Object> appointmentRejectedEventConsumerFactory() {

        Map<String, Object> configProps = new HashMap<>();

        configProps.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );
        configProps.put(
                JacksonJsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );
        configProps.put(
                JacksonJsonDeserializer.TRUSTED_PACKAGES,
                "*"
        );
        configProps.put(
                JacksonJsonDeserializer.VALUE_DEFAULT_TYPE,
                AppointmentRejectedEvent.class.getName()
        );


        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), new JacksonJsonDeserializer<>());
    }

//    @Bean
//    public RecordMessageConverter converter() {
//        StringJacksonJsonMessageConverter converter = new StringJacksonJsonMessageConverter();
//        DefaultJacksonJavaTypeMapper typeMapper = new DefaultJacksonJavaTypeMapper();
//        typeMapper.setTypePrecedence(JacksonJavaTypeMapper.TypePrecedence.TYPE_ID);
//        converter.setTypeMapper(typeMapper);
//        return converter;
//    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> appointmentScheduledEventContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(appointmentScheduledEventConsumerFactory());
//        factory.setRecordMessageConverter(converter());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> appointmentApprovedEventContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(appointmentApprovedEventConsumerFactory());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> appointmentRejectedEventContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(appointmentRejectedEventConsumerFactory());
        return factory;
    }
}
