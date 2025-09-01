package com.example.opentelemetryspringdemo.controller

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*

@WebMvcTest(HelloController)
class HelloControllerSpec extends Specification {

    @Autowired
    MockMvc mockMvc

    def "hello endpoint returns greeting message"() {
        when:
        def result = mockMvc.perform(get("/api/hello"))

        then:
        result.andExpect(status().isOk())
              .andExpect(content().string("Hello from Spring Boot 3.5.0 with Java 21!"))
    }

    def "health endpoint returns status message"() {
        when:
        def result = mockMvc.perform(get("/api/health"))

        then:
        result.andExpect(status().isOk())
              .andExpect(content().string("Application is running!"))
    }

    def "endpoints return expected content types"() {
        expect:
        mockMvc.perform(get(endpoint))
               .andExpect(status().isOk())
               .andExpect(content().contentTypeCompatibleWith("text/plain"))

        where:
        endpoint << ["/api/hello", "/api/health"]
    }
}
