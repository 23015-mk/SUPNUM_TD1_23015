package ma.supnum.td1.servermanagement.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "listServersResponse", propOrder = {"servers"})
@XmlRootElement(name = "listServersResponse", namespace = "http://supnum.ma/td1/server")
public class ListServerResponse {

    @XmlElement(name = "server")
    private List<ServerSoap> servers = new ArrayList<>();

    public List<ServerSoap> getServers() {
        return servers;
    }

    public void setServers(List<ServerSoap> servers) {
        this.servers = servers;
    }
}
