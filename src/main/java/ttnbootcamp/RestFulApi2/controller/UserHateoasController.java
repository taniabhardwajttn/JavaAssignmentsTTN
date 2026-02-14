package ttnbootcamp.RestFulApi2.controller;

import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import ttnbootcamp.RestFulApi2.model.User;

@RestController
public class UserHateoasController {

    @GetMapping("/hateoas/users/{id}")
    public EntityModel<User> getUserWithHateoas(@PathVariable int id) {

        // Dummy user (normally from DB)
        User user = new User(1, "Tania", "tania@ttn.com", "secret");

        // Wrap user with EntityModel (HATEOAS container)
        EntityModel<User> model = EntityModel.of(user);

        // Add link to show all topics
        model.add(
                linkTo(methodOn(TopicController.class).getAllTopics())
                        .withRel("all-topics")
        );

        return model;
    }
}
