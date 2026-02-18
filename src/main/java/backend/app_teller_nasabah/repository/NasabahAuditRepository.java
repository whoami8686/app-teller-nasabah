package backend.app_teller_nasabah.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.app_teller_nasabah.entity.NasabahAudit;

@Repository
public interface NasabahAuditRepository extends JpaRepository<NasabahAudit, String> {

}
