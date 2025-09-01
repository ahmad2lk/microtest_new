package com.example.step.client;


import com.example.step.response.InstructionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(name = "instructions-service", url = "${application.config.instructions-url}")
public interface InstructionClient {



    @GetMapping("/instructions/{step-id}")
    List<InstructionResponse> findAllInstructionsByStep(@RequestHeader("Authorization") String jwtToken, @PathVariable("step-id") Long stepId);

    @GetMapping("/all")
    List<InstructionResponse> findAllInstruction(@RequestHeader("Authorization") String jwtToken);

}
