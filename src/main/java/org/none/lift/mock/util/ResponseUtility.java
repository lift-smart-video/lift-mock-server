// SPDX-FileCopyrightText: 2026 Ericsson AB
//
// SPDX-License-Identifier: MIT

package org.none.lift.mock.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;

@Component
@Slf4j
public class ResponseUtility {
    public void populateResponse(String localPath, String responseCode, Exchange exchange) throws Exception {
        log.info("Response Path:: {}", localPath);

        try (BufferedReader reader = new BufferedReader(new FileReader(localPath))) {
            String line = null;
            StringBuilder stringBuilder = new StringBuilder();
            String ls = System.getProperty("line.separator");

            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
                stringBuilder.append(ls);
            }

            exchange.getOut().setBody(stringBuilder);
            exchange.getOut().setHeader("camelhttpresponsecode", responseCode);
        } catch (Exception e) {
            e.printStackTrace();
            exchange.getIn().setBody("File not found");
        }
    }
}