package ma.supnum.td1.servermanagement.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getServerStatusResponse", propOrder = {"status"})
@XmlRootElement(name = "getServerStatusResponse", namespace = "http://supnum.ma/td1/server")
public class GetServerStatusResponse {

    private boolean status;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
