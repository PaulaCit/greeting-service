package com.example.greetingservice.controller

import com.example.greetingservice.config.GreetingConfiguration
import com.example.greetingservice.model.Greeting
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.concurrent.atomics.incrementAndFetch


@RequestMapping("/greeting")
@RestController
class GreetingController(
    var configuration: GreetingConfiguration
) {

    @OptIn(ExperimentalAtomicApi::class)
    val counter: AtomicLong = AtomicLong(0)

    @OptIn(ExperimentalAtomicApi::class)
    @GetMapping
    fun greeting(@RequestParam(value = "name", defaultValue = "World") name: String?): Greeting{
        var valueName = name
        if(name!!.isBlank()) valueName = configuration.defaultValue
        return Greeting(counter.incrementAndFetch(), "${configuration.greeting}, $valueName!")
    }
}