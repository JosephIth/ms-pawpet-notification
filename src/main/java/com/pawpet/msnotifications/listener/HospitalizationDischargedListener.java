package com.pawpet.msnotifications.listener;

import com.pawpet.msnotifications.dto.HospitalizationDischargedEvent;
import com.pawpet.msnotifications.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class HospitalizationDischargedListener {

    private final EmailService emailService;

    @RabbitListener(queues = "${rabbitmq.queue.hospitalization-discharged}")
    public void handleHospitalizationDischargedEvent(HospitalizationDischargedEvent event) {
        log.info("Recibido evento de alta de hospitalización: {}", event);
        try {
            emailService.sendHospitalizationDischargeNotification(event);
        } catch (Exception e) {
            log.error("Error al procesar evento de alta de hospitalización", e);
            // The message will be sent to DLQ automatically due to our RabbitMQ config
            throw e;
        }
    }
}
