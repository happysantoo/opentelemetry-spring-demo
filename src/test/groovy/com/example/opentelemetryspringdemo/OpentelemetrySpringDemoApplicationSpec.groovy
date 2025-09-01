package com.example.opentelemetryspringdemo

import org.springframework.boot.test.context.SpringBootTest
import spock.lang.Specification

@SpringBootTest
class OpentelemetrySpringDemoApplicationSpec extends Specification {

    def "application context loads"() {
        expect:
        true // If we get here, the context loaded successfully
    }
}
