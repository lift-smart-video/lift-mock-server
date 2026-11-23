// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.processors;

import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Message;
import org.apache.camel.Processor;
import org.none.lift.mock.config.CCESConfigProperties;
import org.none.lift.mock.util.ResponseUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

@Slf4j
@Service
public class CCESResponseProcessor implements Processor {

    @Autowired
    private ResponseUtility responseUtility;
    @Autowired
    CCESConfigProperties configProperties;

    Pattern pattern = Pattern.compile("[A-Za-z]+/[A-Za-z]+/[0-9]+");

    @Override
    public void process(Exchange exchange) throws Exception {

        if (Objects.isNull(exchange.getIn().getHeader("X-Api-Key"))) {
            Map<String, String> errorMap = new HashMap<>();
            errorMap.put("responseMessage", "API Key is required");
            exchange.getIn().setBody(errorMap);
            exchange.getIn().removeHeader("OrganizationName");
            exchange.getIn().removeHeader("SiteName");
            exchange.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
            exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 400);
        } else {
            String responsePath = configProperties.getResponse_path();
            String httpRequest = exchange.getIn().getBody(String.class);
            String responseCode = "200";
            httpRequest = httpRequest == null ? "" : httpRequest;

            log.info("HttpRequest String::::::::: {}", httpRequest);
            String path = "";
            final Message in = exchange.getIn();
            final String camelHttpUri = in.getHeader("CamelHttpUri", String.class);
            log.info("URI :{}", camelHttpUri);


            if (camelHttpUri.contains("ue-identifier/fetch")) {
                path = responsePath + "cces/success/fetchUEIdentifier.json";
            }

            responseUtility.populateResponse(path, responseCode, exchange);
        }


    }
}
