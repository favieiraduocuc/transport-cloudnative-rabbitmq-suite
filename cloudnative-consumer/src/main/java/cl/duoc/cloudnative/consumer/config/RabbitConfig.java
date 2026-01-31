package cl.duoc.cloudnative.consumer.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${cloudnative.rabbit.exchange}")
    private String exchange;

    @Value("${cloudnative.rabbit.queue}")
    private String queue;

    @Value("${cloudnative.rabbit.routing-key}")
    private String routingKey;

    @Bean
    public TopicExchange cloudnativeExchange() {
        return new TopicExchange(exchange, true, false);
    }

    @Bean
    public Queue cloudnativeQueue() {
        return QueueBuilder.durable(queue).build();
    }

    @Bean
    public Binding cloudnativeBinding(TopicExchange cloudnativeExchange, Queue cloudnativeQueue) {
        return BindingBuilder.bind(cloudnativeQueue).to(cloudnativeExchange).with(routingKey);
    }

    // ✅ Hace que el payload JSON se convierta automáticamente a Map
    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    // ✅ Fuerza a los @RabbitListener a usar ese converter
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            MessageConverter jacksonMessageConverter
    ) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(jacksonMessageConverter);
        return factory;
    }
}
