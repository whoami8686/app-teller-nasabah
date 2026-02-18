package backend.app_teller_nasabah.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.app_teller_nasabah.entity.Nasabah;

@Repository
public interface NasabahRepository extends JpaRepository<Nasabah, String>{
	Nasabah findByNoNik(String nationalIdNumber);
	boolean existsByNoNik(String nationalIdNumber);
}
