package com.wabtec.camel.poc.camelPoc;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomMessageProcessor implements Processor {

    private static final Logger log = LoggerFactory.getLogger(CustomMessageProcessor.class);

    //@Slf4j
    @Override
    public void process(Exchange exchange) throws Exception {

        String body = exchange.getIn().getBody(String.class);
        log.info("**** Message consumed ****" + body);
        String traceParent = exchange.getIn().getHeader("traceparent", String.class);
        log.info("*** traceparent  *** " + traceParent);

    }

}
