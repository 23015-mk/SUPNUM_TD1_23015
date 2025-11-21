package ma.supnum.td1.servermanagement.controller;

import ma.supnum.td1.servermanagement.model.Server;
import ma.supnum.td1.servermanagement.service.ServerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
public class ServerController {

    private final ServerService serverService;

    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    // 1) créer un serveur
    @PostMapping
    public ResponseEntity<Server> create(@RequestBody Server server) {
        return ResponseEntity.ok(serverService.createServer(server));
    }

    // 2) lister tous les serveurs
    @GetMapping
    public ResponseEntity<List<Server>> list() {
        return ResponseEntity.ok(serverService.listServers());
    }

    // 3) renommer un serveur
    @PutMapping("/{id}/name")
    public ResponseEntity<Server> rename(@PathVariable Long id,
                                         @RequestParam String name) {
        return ResponseEntity.ok(serverService.renameServer(id, name));
    }

    // 4) récupérer le statut d’un serveur
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> status(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.getServerStatus(id));
    }

    // 5) démarrer un serveur
    @PatchMapping("/{id}/start")
    public ResponseEntity<Server> start(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.startServer(id));
    }

    // 6) arrêter un serveur
    @PatchMapping("/{id}/stop")
    public ResponseEntity<Server> stop(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.stopServer(id));
    }

    // 7) supprimer un serveur
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            serverService.deleteServer(id);
            return ResponseEntity.noContent().build();   // 204 if deleted
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)  // 409
                    .body(e.getMessage());                     // "Cannot delete a running server"
        }
    }
}

