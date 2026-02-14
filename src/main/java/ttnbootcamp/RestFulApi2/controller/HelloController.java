package ttnbootcamp.RestFulApi2.controller;

import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
public class HelloController {

    private final MessageSource messageSource;

    public HelloController(MessageSource messageSource){
        this.messageSource = messageSource;
    }

    @GetMapping("/hello")
        public String hello(@RequestParam String username, Locale locale){
            return messageSource.getMessage(
                    "hello.message",
                    new Object[]{username},
                    locale
            );
        }
}
