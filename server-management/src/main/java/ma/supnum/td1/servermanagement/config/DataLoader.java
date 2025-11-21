package ma.supnum.td1.servermanagement.config;

import jakarta.annotation.PostConstruct;
import ma.supnum.td1.servermanagement.model.Server;
import ma.supnum.td1.servermanagement.repository.ServerRepository;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    private final ServerRepository serverRepository;

    public DataLoader(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }

    @PostConstruct
    public void init() {
        if (serverRepository.count() == 0) {
            serverRepository.save(new Server(null, "Server01", "192.168.1.10", false));
            serverRepository.save(new Server(null, "Server02", "192.168.1.11", true));
        }
    }
}
