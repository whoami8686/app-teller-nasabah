package backend.app_teller_nasabah.service.impl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import backend.app_teller_nasabah.entity.NasabahAudit;
import backend.app_teller_nasabah.repository.NasabahAuditRepository;
import backend.app_teller_nasabah.service.NasabahAuditService;

@Service
public class NasabahAuditServiceImpl implements NasabahAuditService {
	
	@Autowired
	private NasabahAuditRepository repository;
	
	@Autowired
    private ObjectMapper objectMapper;

    @Override
    public void logAudit(String noNik,String action,Object oldObj, Object newObj) {
        try {
            String oldData = oldObj != null 
                    ? objectMapper.writeValueAsString(oldObj)
                    : null;

            String newData = newObj != null
                    ? objectMapper.writeValueAsString(newObj)
                    : null;

            NasabahAudit audit = NasabahAudit.builder()
                    .noNik(noNik)
                    .action(action)
                    .oldData(oldData)
                    .newData(newData)
                    .performedAt(LocalDateTime.now())
                    .performedBy("ADMIN")
                    .build();

            repository.save(audit);

        } catch (Exception e) {
            throw new RuntimeException("Failed to save audit log", e);
        }
    }
}
