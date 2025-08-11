package com.wabtec.camel.poc.camelPoc;

import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class CustomRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        final CamelContext context = this.getCamelContext();
            context.setUseMDCLogging(true); 
        
            
        from("kafka:my-target-topic?brokers=localhost:9092")
            .log("Message received from topic-1: ${body}")
            .process(new CustomMessageProcessor());
            
    }
}