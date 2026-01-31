package cl.duoc.cloudnative.transportbff.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class RabbitConfig {

    @Value("${cloudnative.rabbit.exchange}")
    private String exchangeName;

    @Value("${cloudnative.rabbit.queue}")
    private String queueName;

    @Value("${cloudnative.rabbit.routing-key}")
    private String routingKey;

    @Bean
    public TopicExchange cloudnativeExchange() {
        return new TopicExchange(exchangeName, true, false);
    }

    @Bean
    public Queue cloudnativeQueue() {
        return new Queue(queueName, true);
    }

    @Bean
    public Binding cloudnativeBinding(TopicExchange cloudnativeExchange, Queue cloudnativeQueue) {
        return BindingBuilder.bind(cloudnativeQueue).to(cloudnativeExchange).with(routingKey);
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return new Jackson2JsonMessageConverter(mapper);
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, Jackson2JsonMessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        return template;
    }
}
