package ttnbootcamp.RestFulApi2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TopicController {

    @GetMapping("/topics")
    public List<String> getAllTopics() {
        return List.of("Spring Boot", "REST", "HATEOAS");
    }
}
