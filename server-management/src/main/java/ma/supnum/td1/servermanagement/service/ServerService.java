package ma.supnum.td1.servermanagement.service;

import ma.supnum.td1.servermanagement.model.Server;

import java.util.List;

public interface ServerService {

    Server createServer(Server server);          // créer un serveur
    List<Server> listServers();                  // lister tous les serveurs
    Server renameServer(Long id, String name);   // renommer un serveur
    boolean getServerStatus(Long id);           // récupérer le statut
    Server startServer(Long id);                // démarrer (status = true)
    Server stopServer(Long id);                 // arrêter  (status = false)
    void deleteServer(Long id);                 // supprimer un serveur

    // 🔹 New method used by the SOAP endpoint:
    Server getServerById(Long id);

}


