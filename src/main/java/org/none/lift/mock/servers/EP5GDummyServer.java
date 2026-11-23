// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.servers;

import org.apache.camel.builder.RouteBuilder;
import org.none.lift.mock.config.EP5GConfigProperties;
import org.none.lift.mock.processors.EP5GResponseProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EP5GDummyServer extends RouteBuilder {

    @Autowired
    EP5GResponseProcessor ep5GResponseProcessor;

    @Autowired
    private EP5GConfigProperties configProperties;

    @Override
    public void configure() throws Exception {

        String airUrl = "jetty:http://" + configProperties.getHost() + ":" + configProperties.getPort();
        log.info("Inside EP5G Dummy Server {}{}", airUrl, configProperties.getList_imsi_endpoint());

        restConfiguration()
                .component("jetty")
                .host(configProperties.getHost())
                .port(configProperties.getPort());

        rest().path(configProperties.getList_imsi_endpoint()).get().to("direct:processListIMSI");
        rest().path(configProperties.getGet_imsi_endpoint()).get().to("direct:processListIMSI");

        from("direct:processListIMSI")
                .process(ep5GResponseProcessor);
    }
}
