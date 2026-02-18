package backend.app_teller_nasabah.service;

public interface NasabahAuditService {

	void logAudit(String noNik, String action, Object oldData, Object newData);
}
