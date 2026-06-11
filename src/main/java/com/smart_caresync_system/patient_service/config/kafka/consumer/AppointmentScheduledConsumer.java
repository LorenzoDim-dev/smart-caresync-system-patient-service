package com.smart_caresync_system.patient_service.config.kafka.consumer;

import com.smart_caresync_system.patient_service.config.kafka.event.AppointmentApprovedEvent;
import com.smart_caresync_system.patient_service.config.kafka.event.AppointmentRejectedEvent;
import com.smart_caresync_system.patient_service.config.kafka.event.AppointmentScheduledEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AppointmentScheduledConsumer {

    @KafkaListener(
            topics = "appointment-scheduled",
            groupId = "patient-group",
            containerFactory = "appointmentScheduledEventContainerFactory"
    )

    public void consumeScheduledEvent(AppointmentScheduledEvent  event) {
        log.info("Patient Service received appointment scheduled : {}", event);

    }

    @KafkaListener(
            topics = "appointment-approved",
            groupId = "patient-group",
            containerFactory = "appointmentApprovedEventContainerFactory"
    )
    public void consumeApprovedEvent(AppointmentApprovedEvent event) {
        log.info("Doctor Service approved appointment: {}", event);

    }

    @KafkaListener(
            topics = "appointment-rejected",
            groupId = "patient-group",
            containerFactory = "appointmentRejectedEventContainerFactory"
    )
    public void consumeRejectedEvent(AppointmentRejectedEvent event) {
        log.info("Doctor Service rejected appointment: {}", event);

    }
}
