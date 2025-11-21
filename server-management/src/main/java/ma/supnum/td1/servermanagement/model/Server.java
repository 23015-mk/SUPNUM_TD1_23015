package ma.supnum.td1.servermanagement.model;

import jakarta.persistence.*;

@Entity
public class Server {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String ipAddress;

    // true = running, false = stopped
    private boolean status;

    public Server() {
    }

    public Server(Long id, String name, String ipAddress, boolean status) {
        this.id = id;
        this.name = name;
        this.ipAddress = ipAddress;
        this.status = status;
    }

    // getters & setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getIpAddress() { return ipAddress; }

    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public boolean isStatus() { return status; }

    public void setStatus(boolean status) { this.status = status; }
}
