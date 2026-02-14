package ttnbootcamp.RestFulApi2.controller;

import com.fasterxml.jackson.annotation.JsonView;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import ttnbootcamp.RestFulApi2.model.User;
import ttnbootcamp.RestFulApi2.model.UserDynamic;
import ttnbootcamp.RestFulApi2.model.Views;
import ttnbootcamp.RestFulApi2.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
@Tag(name = "User Controller", description = "APIs for creating, fetching and deleting users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // get user list
    @Operation(summary = "Get all users", description = "Fetches list of all users in XML format")
    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE)
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // post - create user
    @Operation(summary = "Create a new user", description = "Creates new user by accepting user details in XML format")
    @PostMapping(consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public User createUser(@RequestBody User user) {
        return service.addUser(user);
    }

    //delete user by id
    @Operation(summary = "Delete a user", description = "Deletes a user by user id")
    @DeleteMapping("/{id}")
    public String deleteUser(
            @Parameter(description = "ID of the user to be deleted")
            @PathVariable int id) {
        service.deleteUserById(id);
        return "User deleted with id: " + id;
    }
    //static filtering
    @PostMapping(value = "/static", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public User createUserWithStaticFilter(@RequestBody User user) {
        return service.addUser(user);
    }

    //dynamic filtering
    @PostMapping(value = "/dynamic", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @JsonView(Views.Public.class)
    public UserDynamic createUserWithDynamicFilter(@RequestBody UserDynamic user) {
        return user;
    }
}
