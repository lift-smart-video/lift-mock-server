// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.servers;

import org.apache.camel.builder.RouteBuilder;
import org.none.lift.mock.config.CCESConfigProperties;
import org.none.lift.mock.processors.CCESResponseProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CCESDummyServer extends RouteBuilder {

    @Autowired
    CCESResponseProcessor ccesResponseProcessor;

    @Autowired
    private CCESConfigProperties configProperties;

    @Override
    public void configure() throws Exception {

        String airUrl = "jetty:http://" + configProperties.getHost() + ":" + configProperties.getPort();
        log.info("Inside EP5G Dummy Server {}{}", airUrl, configProperties.getFetch_ue_identifier());

        restConfiguration()
                .component("jetty")
                .host(configProperties.getHost())
                .port(configProperties.getPort());

        rest().path(configProperties.getFetch_ue_identifier()).post().to("direct:ccesProcessor");

        from("direct:ccesProcessor")
                .process(ccesResponseProcessor);
    }
}
