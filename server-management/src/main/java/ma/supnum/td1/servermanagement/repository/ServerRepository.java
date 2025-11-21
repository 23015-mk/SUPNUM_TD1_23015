package ma.supnum.td1.servermanagement.repository;

import ma.supnum.td1.servermanagement.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServerRepository extends JpaRepository<Server, Long> {
}
