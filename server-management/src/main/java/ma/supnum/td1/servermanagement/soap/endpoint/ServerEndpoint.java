package ma.supnum.td1.servermanagement.soap.endpoint;

import lombok.RequiredArgsConstructor;
import ma.supnum.td1.servermanagement.model.Server;
import ma.supnum.td1.servermanagement.service.ServerService;
import ma.supnum.td1.servermanagement.soap.dto.*;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
@RequiredArgsConstructor
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://supnum.ma/td1/server";

    private final ServerService serverService;

    // ======================= getServer(id) =========================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerRequest")
    @ResponsePayload
    public GetServerResponse getServer(@RequestPayload GetServerRequest request) {
        Server server = serverService.getServerById(request.getId());

        GetServerResponse response = new GetServerResponse();
        if (server != null) {
            response.setId(server.getId());
            response.setName(server.getName());
            response.setIpAddress(server.getIpAddress());
            response.setStatus(server.isStatus());
        }
        return response;
    }

    // ======================= listServers() =========================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listServersRequest")
    @ResponsePayload
    public ListServerResponse listServers(@RequestPayload ListServerRequest request) {

        List<Server> servers = serverService.listServers();

        ListServerResponse response = new ListServerResponse();

        for (Server s : servers) {
            ServerSoap soap = new ServerSoap();
            soap.setId(s.getId());
            soap.setName(s.getName());
            soap.setIpAddress(s.getIpAddress());
            soap.setStatus(s.isStatus());

            response.getServers().add(soap);
        }

        return response;
    }

    // ======================= startServer(id) =======================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "startServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {

        serverService.startServer(request.getId());

        StartServerResponse response = new StartServerResponse();
        response.setSuccess(true);
        return response;
    }

    // ======================= stopServer(id) ========================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "stopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {

        serverService.stopServer(request.getId());

        StopServerResponse response = new StopServerResponse();
        response.setSuccess(true);
        return response;
    }

    // ======================= createServer ==========================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        Server server = new Server();
        server.setName(request.getName());
        server.setIpAddress(request.getIpAddress());
        server.setStatus(false);

        Server saved = serverService.createServer(server);

        CreateServerResponse response = new CreateServerResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setIpAddress(saved.getIpAddress());
        response.setStatus(saved.isStatus());

        return response;
    }


    // ======================= renameServer ==========================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {

        Server server = serverService.renameServer(request.getId(), request.getNewName());

        RenameServerResponse response = new RenameServerResponse();
        response.setSuccess(server != null);
        return response;
    }

    // ======================= getServerStatus =======================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerStatusRequest")
    @ResponsePayload
    public GetServerStatusResponse getServerStatus(@RequestPayload GetServerStatusRequest request) {

        boolean status = serverService.getServerStatus(request.getId());

        GetServerStatusResponse response = new GetServerStatusResponse();
        response.setStatus(status);
        return response;
    }

    // ======================= deleteServer ==========================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {

        serverService.deleteServer(request.getId());

        DeleteServerResponse response = new DeleteServerResponse();
        response.setSuccess(true);
        return response;
    }
}
