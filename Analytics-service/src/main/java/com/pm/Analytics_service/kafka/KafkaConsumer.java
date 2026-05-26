package com.pm.Analytics_service.kafka;


import com.google.protobuf.InvalidProtocolBufferException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Service
public class KafkaConsumer {
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

//    private final RedisTemplate<String, Object> redisTemplate;
//
//    public KafkaConsumer(RedisTemplate<String, Object> redisTemplate) {
//        this.redisTemplate = redisTemplate;
//    }

    //since from KafkaProducer we are sending event.toByteArray here we are receiving as byte only.

    @KafkaListener(topics = "patient", groupId = "analytics-service")
    public void consumedEvent(byte[] event){

        try {
            PatientEvent patientEvent = PatientEvent.parseFrom(event);
            // ... perform any business related to analytics here::::
            log.info("Received Patient Event: [PatientId={}, PatientName={}," +
                    "PatientEmail={}", patientEvent.getPatientId(), patientEvent.getName(), patientEvent.getEmail());
        } catch (InvalidProtocolBufferException e) {
            log.error("Error deserializing event {}", e.getMessage());
        }
    }

//    private void evictCache(PatientEvent event) {
//        // Example: evict affected pages
//        String affectedKey = "patients-name-asc-page-1"; // compute dynamically
//        if (redisTemplate.hasKey(affectedKey)) {
//            redisTemplate.delete(affectedKey);
//            System.out.println("Evicted cache key: " + affectedKey);
//        }
//    }
}
