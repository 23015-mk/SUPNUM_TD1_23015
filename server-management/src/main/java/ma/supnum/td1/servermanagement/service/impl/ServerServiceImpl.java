package ma.supnum.td1.servermanagement.service.impl;

import ma.supnum.td1.servermanagement.model.Server;
import ma.supnum.td1.servermanagement.repository.ServerRepository;
import ma.supnum.td1.servermanagement.service.ServerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServerServiceImpl implements ServerService {

    private final ServerRepository serverRepository;

    public ServerServiceImpl(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }

    @Override
    public Server createServer(Server server) {
        // par défaut, un nouveau serveur est arrêté
        if (server.isStatus() == false) {
            server.setStatus(false);
        }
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
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));

        if (server.isStatus()) { // status == true ⇒ running
            throw new IllegalStateException("Cannot delete a running server");
        }

        serverRepository.delete(server);
    }

}
