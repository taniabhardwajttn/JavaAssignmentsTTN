package ttnbootcamp.RestFulApi2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ttnbootcamp.RestFulApi2.model.UserV1;
import ttnbootcamp.RestFulApi2.model.UserV2;

@RestController
public class UserVersioningController {

    // Sample data
    private UserV1 userV1() {
        return new UserV1(1, "Tania");
    }

    private UserV2 userV2() {
        return new UserV2(1, "Tania", "tania@ttn.com", "Delhi");
    }

    // URI
    @GetMapping("/v1/users")
    public UserV1 getUserV1_URI() {
        return userV1();
    }

    @GetMapping("/v2/users")
    public UserV2 getUserV2_URI() {
        return userV2();
    }

    // Request Parameter
    @GetMapping(value = "/users", params = "version=1")
    public UserV1 getUserV1_param() {
        return userV1();
    }

    @GetMapping(value = "/users", params = "version=2")
    public UserV2 getUserV2_param() {
        return userV2();
    }

    // Custom Header
    @GetMapping(value = "/users", headers = "X-API-VERSION=1")
    public UserV1 getUserV1_header() {
        return userV1();
    }

    @GetMapping(value = "/users", headers = "X-API-VERSION=2")
    public UserV2 getUserV2_header() {
        return userV2();
    }

    // Mime Type  - Accept Header
    @GetMapping(value = "/users", produces = "application/vnd.company.app-v1+json")
    public UserV1 getUserV1_mime() {
        return userV1();
    }

    @GetMapping(value = "/users", produces = "application/vnd.company.app-v2+json")
    public UserV2 getUserV2_mime() {
        return userV2();
    }
}
