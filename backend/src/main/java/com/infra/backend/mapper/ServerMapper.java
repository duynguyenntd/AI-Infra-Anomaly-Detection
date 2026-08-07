package com.infra.backend.mapper;

import org.springframework.stereotype.Component;

import com.infra.backend.dto.ServerRequest;
import com.infra.backend.entity.Server;
import com.infra.backend.entity.User;
import com.infra.backend.dto.ServerResponse;


@Component
public class ServerMapper {
    public Server toEntity(ServerRequest serverRequest, User user) {
        if(serverRequest == null) {
            return null;
        }

        Server server = new Server();
        server.setName(serverRequest.name());
        server.setIpAddress(serverRequest.ipAddress());
        server.setIsActive(serverRequest.isActive()!=null? serverRequest.isActive() : true); 
        server.setAddedBy(user);
        return server;
    }

    public ServerResponse toServerResponse(Server server) {
        if(server == null) {
            return null;
        }

        return new ServerResponse(
            server.getId(),
            server.getName(),
            server.getIpAddress(),
            server.getIsActive(),
            server.getAddedBy() != null ? server.getAddedBy().getId() : null,
            server.getCreatedAt()
        );
    }


}
