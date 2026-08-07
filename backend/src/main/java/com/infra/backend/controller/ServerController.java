package com.infra.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import com.infra.backend.service.ServerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.infra.backend.dto.ServerRequest;
import com.infra.backend.dto.ServerResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;


@RestController
@RequestMapping("v1/api/servers")
@RequiredArgsConstructor
public class ServerController {
    private final ServerService serverService;

    @PostMapping
    public ResponseEntity<ServerResponse> createServer(@Valid @RequestBody ServerRequest serverRequest) {
        ServerResponse response = serverService.createServer(serverRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ServerResponse>> getAllServers(){
        return ResponseEntity.ok(serverService.getAllServers());
    }

    @GetMapping("/{serverId}")
    public ResponseEntity<ServerResponse> getServerById(@PathVariable Long serverId){
        return ResponseEntity.ok(serverService.getServerbyId(serverId));
    }

    @PutMapping("/{serverId}")
    public ResponseEntity<ServerResponse> updateServer(@PathVariable Long serverId, @Valid @RequestBody ServerRequest serverRequest){
        return ResponseEntity.ok(serverService.updateServer(serverId, serverRequest));
    }

    @DeleteMapping("/{serverId}")
    public ResponseEntity<Void> deleteServer(@PathVariable Long serverId){
        serverService.deleteServer(serverId);
        return ResponseEntity.noContent().build();
    }

}

