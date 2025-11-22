package ma.supnum.td1.servermanagement.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getServerResponse",
        propOrder = {"id", "name", "ipAddress", "status"})
@XmlRootElement(name = "getServerResponse", namespace = "http://supnum.ma/td1/server")
public class GetServerResponse {

    @jakarta.xml.bind.annotation.XmlElement(name = "id")
    private Long id;

    @jakarta.xml.bind.annotation.XmlElement(name = "name")
    private String name;

    @jakarta.xml.bind.annotation.XmlElement(name = "ipAddress")
    private String ipAddress;

    @jakarta.xml.bind.annotation.XmlElement(name = "status")
    private boolean status;

    // getters/setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
