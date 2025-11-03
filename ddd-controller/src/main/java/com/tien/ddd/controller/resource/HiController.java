package com.tien.ddd.controller.resource;

import com.tien.ddd.service.event.EventAppService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HiController {
    private final EventAppService eventAppService;

    public HiController(EventAppService eventAppService) {
        this.eventAppService = eventAppService;
    }

    @GetMapping("hello")
    public String hello() {
        return eventAppService.sayHi("tien");
    }
}
