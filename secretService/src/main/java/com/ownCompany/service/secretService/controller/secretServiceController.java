package com.ownCompany.service.secretService.controller;


import com.ownCompany.service.secretService.interfaces.SecretService;
import com.ownCompany.service.secretService.secretServiceDTO.UpdateRequest;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

import static com.ownCompany.service.secretService.constants.secretServiceConstants.SECRET_ROOT_SERVICE;
import static com.ownCompany.service.secretService.constants.secretServiceConstants.SECRET_SERVICE_OPERATIONS;

@RestController
@RequestMapping(SECRET_ROOT_SERVICE)
@Tag(name = SECRET_SERVICE_OPERATIONS)
public class secretServiceController {

    @Autowired
    SecretService secretService;
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public Mono<ResponseEntity<String>> updateResource(@RequestBody UpdateRequest request) {
        // Add your logic here

        return secretService.updateResource(request);
    }

    @RequestMapping(value = "/check", method = RequestMethod.POST)
    public Mono<ResponseEntity<String>> check(@RequestBody UpdateRequest request) {
        return Mono.just(ResponseEntity.ok("check succesful"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> putResource(@PathVariable Integer id, @RequestBody UpdateRequest request) {
        // Add your logic here for updating a resource by ID
        return ResponseEntity.ok("Resource with ID " + id + " updated successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getResource(@PathVariable Integer id) {
        // Add your logic here for retrieving a resource by ID
        return ResponseEntity.ok("Resource with ID " + id + " retrieved successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResource(@PathVariable Integer id) {
        // Add your logic here for deleting a resource by ID
        return ResponseEntity.ok("Resource with ID " + id + " deleted successfully");
    }
}

