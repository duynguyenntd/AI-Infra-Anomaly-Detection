package com.infra.backend.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.infra.backend.repository.ServerRepository;
import com.infra.backend.mapper.ServerMapper;
import com.infra.backend.dto.ServerRequest;
import com.infra.backend.dto.ServerResponse;
import com.infra.backend.entity.User;
import com.infra.backend.repository.UserRepository;
import com.infra.backend.entity.Server;
import java.util.List;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
public class ServerService {
    private final ServerRepository serverRepository;
    private final ServerMapper serverMapper;
    private final UserRepository userRepository;

    // 1. Tạo mới Server: Gọi userRepository để check FK, sau đó gọi serverRepository để save
    public ServerResponse createServer(ServerRequest serverRequest) {
        //gọi userRepository để check user đó có tồn tại không?
        User user=userRepository.findById(serverRequest.addedBy())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy User với ID: " + serverRequest.addedBy()));

        Server server=serverMapper.toEntity(serverRequest, user);

        Server savedServer=serverRepository.save(server);

        return serverMapper.toServerResponse(savedServer);
    }

    // 2. Lấy danh sách Server: Gọi serverRepository.findAll()
    public List<ServerResponse> getAllServers(){
        List<Server> servers=serverRepository.findAll();
        return servers.stream()
                .map(serverMapper::toServerResponse)
                .collect(Collectors.toList());
    }

    //3. Lấy chi tiết 1 server theo id: Gọi serverRepository.findByIdAndIsActiveTrue()
    public ServerResponse getServerbyId(Long serverId){
        Server server=serverRepository.findByIdAndIsActiveTrue(serverId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + serverId));
        return serverMapper.toServerResponse(server);
    }

    //4. Cập nhật server: gọi findById()
    public ServerResponse updateServer(Long serverId, ServerRequest serverRequest){
        Server server=serverRepository.findById(serverId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + serverId));

        //cập nhật thông tin mới từ dto vào entity
        server.setName(serverRequest.name());
        server.setIpAddress(serverRequest.ipAddress());
        if(serverRequest.isActive() != null) {
            server.setIsActive(serverRequest.isActive());
        }

        //Cập nhật user
        if(serverRequest.addedBy() != null) {
            User user=userRepository.findById(serverRequest.addedBy())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy User với ID: " + serverRequest.addedBy()));
            server.setAddedBy(user);
        }

        Server updatedServer=serverRepository.save(server);
        return serverMapper.toServerResponse(updatedServer);
    }


    public void deleteServer(Long serverId){
        Server server=serverRepository.findById(serverId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + serverId));

        serverRepository.delete(server);
    }

}
 