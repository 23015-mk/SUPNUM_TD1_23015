package ma.supnum.td1.servermanagement.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "listServersRequest")
@XmlRootElement(name = "listServersRequest", namespace = "http://supnum.ma/td1/server")
public class ListServerRequest {
    // empty on purpose
}
