package com.softvalley.springboot_rabbitmq.config;

// import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
// import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
// import org.springframework.amqp.rabbit.connection.ConnectionFactory;
// import org.springframework.amqp.rabbit.core.RabbitAdmin;
// import org.springframework.amqp.rabbit.core.RabbitTemplate;
// import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
// import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.queue.name}")
    private String queue;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    @Bean
    public Queue queue() {
        return new Queue(queue);
    }

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchange);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(queue()).to(exchange()).with(routingKey);
    }




// // Connection Factory
// @Bean
// public ConnectionFactory connectionFactory() {
//     CachingConnectionFactory connectionFactory = new CachingConnectionFactory();
//     connectionFactory.setHost("localhost");
//     connectionFactory.setPort(5672);
//     connectionFactory.setUsername("guest");
//     connectionFactory.setPassword("guest");
//     return connectionFactory;
// }

// // RabbitTemplate
// @Bean
// public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
//     RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
//     rabbitTemplate.setMessageConverter(jsonMessageConverter());
//     return rabbitTemplate;
// }
// // RabbitAdmin
// @Bean
// public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
//     return new RabbitAdmin(connectionFactory);
// }




}