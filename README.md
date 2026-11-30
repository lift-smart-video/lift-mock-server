# LIFT Mock Server

LIFT Smart Video Platform mock server for 3PP Integrations

## Getting Started

This project is based on Spring Boot (4.1.3 , was 2.6.6) framework. It exposes services via REST APIs exposed via Apache Camel Routes.

## Requirements 

For building and running the application you need:

- [JDK25](https://docs.aws.amazon.com/corretto/latest/corretto-25-ug/downloads-list.html)
- [Maven 4](https://maven.apache.org/)

## Running the application locally

### Configuration

    [1]server:
        port: 6002
    
    [2]ep5g:
        response_path: C:\Softwares\workspace\lift\mock-server\ResponseFiles\
        host: 127.0.0.1
        port: 7080
        list_imsi_endpoint: /v2/organization/{OrganizationName}/site/{SiteName}/nc/imsi
        get_imsi_endpoint: /v2/organization/{OrganizationName}/site/{SiteName}/nc/imsi/{imsi}
    
    [3]cces:
        response_path: C:\Softwares\workspace\lift\mock-server\ResponseFiles\
        host: 127.0.0.1
        port: 7081
        fetch_ue_identifier: /eees-ueidentifier/v1/ue-identifier/fetch
    
    [4]ep5g_certificate_path: C:\Softwares\workspace\dst-cis-cn\mock-server\certificate\keystore\mock-server.keystore


- [1] Server Port configuration
- [2] For **EP5G Mock Server**: Change the **response_path = project_folder/ResponseFiles/ep5g** to the folder that exists in the project directory. **Port** can also be changed. **list_imsi_endpoint** and **get_imsi_endpoint** of EP5G environment on which these APIs will be exposed
- [3] For **CCES Mock Server**: Change the **response_path = project_folder/ResponseFiles/cces** to the folder that exists in the project directory. **Port** can also be changed. **fetch_ue_identifier** of CCES environment on which the APIs will be exposed
- [4] To enable SSL certificate. Not in used right now. The dummy cert already exists in the **project_folder/certificate/keystore**

### To run the application

There are several ways to run a Spring Boot application on your local machine.  One way is to execute the `main` method in the `org.none.mock.MockServerApplication` class from your IDE.

Alternatively you can use the [Spring Boot Maven plugin](https://docs.spring.io/spring-boot/docs/current/reference/html/build-tool-plugins-maven-plugin.html) like so:

```shell
mvn spring-boot:run
```

## Troubleshooting

- **X-Api-Key** is a mandatory header required for calling EP5G APIs 

## License

This code base is licensed under the MIT license.

## Acknowledgment

This project was developed as a prototype for demonstration purposes at Ericsson AB.
This project and its code are now maintained by the lift project maintainers.

