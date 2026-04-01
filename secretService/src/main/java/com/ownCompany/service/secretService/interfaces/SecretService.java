package com.ownCompany.service.secretService.interfaces;

import com.ownCompany.service.secretService.secretServiceDTO.UpdateRequest;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface SecretService {

    Mono<ResponseEntity<String>> updateResource(UpdateRequest request);

    Mono<ResponseEntity<String>> putResource(Integer id, UpdateRequest request);

    Mono<ResponseEntity<String>> getResource(Integer id);

    Mono<ResponseEntity<String>> deleteResource(Integer id);
}