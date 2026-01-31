package cl.duoc.cloudnative.transportbff.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TransportEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(TransportEventConsumer.class);

    @RabbitListener(queues = "${cloudnative.rabbit.queue}")
    public void onMessage(TransportEvent event) {
        log.info("[RabbitMQ] Consumed event action={} entity={} id={} ts={}",
                event.getAction(), event.getEntity(), event.getEntityId(), event.getTimestamp());
        // Aquí podrías orquestar: llamar otro servicio, actualizar estado, etc.
    }
}
