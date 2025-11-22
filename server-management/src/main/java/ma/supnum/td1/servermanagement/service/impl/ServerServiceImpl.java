package ma.supnum.td1.servermanagement.service;

import lombok.RequiredArgsConstructor;
import ma.supnum.td1.servermanagement.model.Server;
import ma.supnum.td1.servermanagement.repository.ServerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServerServiceImpl implements ServerService {

    private final ServerRepository serverRepository;

    @Override
    public Server createServer(Server server) {
        return serverRepository.save(server);
    }

    @Override
    public List<Server> listServers() {
        return serverRepository.findAll();
    }

    @Override
    public Server renameServer(Long id, String name) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setName(name);
        return serverRepository.save(server);
    }

    @Override
    public boolean getServerStatus(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        return server.isStatus();
    }

    @Override
    public Server startServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(true);
        return serverRepository.save(server);
    }

    @Override
    public Server stopServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(false);
        return serverRepository.save(server);
    }

    @Override
    public void deleteServer(Long id) {
        serverRepository.deleteById(id);
    }

    @Override
    public Server getServerById(Long id) {
        return serverRepository.findById(id).orElse(null);
    }
}
