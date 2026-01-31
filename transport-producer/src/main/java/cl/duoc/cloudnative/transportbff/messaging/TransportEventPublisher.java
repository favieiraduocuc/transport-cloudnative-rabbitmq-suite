package cl.duoc.cloudnative.transportbff.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TransportEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(TransportEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    @Value("${cloudnative.rabbit.exchange}")
    private String exchangeName;

    @Value("${cloudnative.rabbit.routing-key}")
    private String routingKey;

    public TransportEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(String action, String entity, String entityId, Object payload) {
        // ✅ FIX: Instant -> String
        TransportEvent event = new TransportEvent(action, entity, entityId, payload, Instant.now().toString());

        rabbitTemplate.convertAndSend(exchangeName, routingKey, event);

        log.info("[RabbitMQ] Published event action={} entity={} id={} rk={} ex={}",
                action, entity, entityId, routingKey, exchangeName);
    }
}
