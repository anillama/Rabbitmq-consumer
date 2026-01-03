package com.lamaproject.mq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    @RabbitListener(queues = "message_queues")
    public void listener(CustomMessage message)
    {
        System.out.println("Message");
        System.out.println(message);
    }

}
