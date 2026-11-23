// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@ConfigurationProperties("ep5g")
@Component
public class EP5GConfigProperties {

    private String response_path;
    private String host;
    private String port;
    private String list_imsi_endpoint;
    private String get_imsi_endpoint;
}
