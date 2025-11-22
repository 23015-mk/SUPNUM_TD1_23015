package ma.supnum.td1.servermanagement.repository;

import ma.supnum.td1.servermanagement.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
    // no code needed, JpaRepository already gives:
    // save(), findAll(), findById(), deleteById(), ...
}
