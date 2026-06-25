package com.pawpet.msnotifications.service;

import com.pawpet.msnotifications.dto.HospitalizationDischargedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender;

    @Value("${email.from:noreply@pawpet.com}")
    private String fromEmail;

    public void sendHospitalizationDischargeNotification(HospitalizationDischargedEvent event) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("noreply@pawpet.com");
            message.setTo(event.getOwnerEmail());
            message.setSubject("Alta de Hospitalización - PawPet");

            String content = String.format(
                "Estimado dueño,\n\n" +
                "Le informamos que su mascota (ID: %d, Nombre: %s) ha sido dada de alta del hospital.\n\n" +
                "Detalles de la hospitalización:\n" +
                "- ID de Hospitalización: %s\n" +
                "- Fecha de Alta: %s\n" +
                "- Notas: %s\n\n" +
                "Gracias por confiar en PawPet!\n\n" +
                "Atentamente,\n" +
                "El equipo de PawPet",
                event.getPatientId(),
                event.getPatientName(),
                event.getHospitalizationId(),
                event.getDischargedAt(),
                event.getNotes() != null ? event.getNotes() : "Sin notas"
            );

            message.setText(content);
            javaMailSender.send(message);
            log.info("Correo de notificación de alta enviado a: {}", event.getOwnerEmail());
        } catch (Exception e) {
            log.error("Error al enviar correo de notificación a: {}", event.getOwnerEmail(), e);
        }
    }
}
