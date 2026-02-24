package com.example.greetingservice

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component


@Component
@ConfigurationProperties(prefix = "greeting-service")
class GreetingConfiguration {
    var greeting: String? = null
    var defaultValue: String? = null
}