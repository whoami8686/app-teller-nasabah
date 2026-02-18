package backend.app_teller_nasabah.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import backend.app_teller_nasabah.model.NasabahRequest;
import backend.app_teller_nasabah.model.NasabahResponse;
import backend.app_teller_nasabah.model.WebResponse;
import backend.app_teller_nasabah.service.NasabahService;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/teller/nasabah")
public class NasabahController {

	@Autowired
	NasabahService nasabahService;

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public WebResponse<NasabahResponse> create(
	        @RequestPart("nasabah") String nasabahJson,
	        @RequestPart("file") MultipartFile file) throws IOException {

	    ObjectMapper mapper = new ObjectMapper();

	    NasabahRequest nasabahRequest = mapper.readValue(nasabahJson, NasabahRequest.class);
	    NasabahResponse response = nasabahService.create(nasabahRequest, file);

	    return WebResponse.<NasabahResponse>builder()
	            .data(response)
	            .build();
	}

	@GetMapping("/{noNik}")
	public WebResponse<NasabahResponse> get(@PathVariable String noNik){
		NasabahResponse nasabahResponse = nasabahService.findByIdentityNumber(noNik);
		return WebResponse.<NasabahResponse>builder().data(nasabahResponse).build();
	}
	

	@GetMapping
	public WebResponse<List<NasabahResponse>> getAll() {
		List<NasabahResponse> nasabahResponses = nasabahService.findAll();
		return WebResponse.<List<NasabahResponse>>builder().data(nasabahResponses).build();
		
	}
	
	@PutMapping(value = "/{noNik}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
		public WebResponse<NasabahResponse> update(
		        @RequestPart("nasabah") String nasabahJson,
		        @RequestPart(value = "file", required = false) MultipartFile file) throws IOException {

		    ObjectMapper mapper = new ObjectMapper();
		    
		    NasabahRequest nasabahRequest = mapper.readValue(nasabahJson, NasabahRequest.class);
		    NasabahResponse response = nasabahService.update(nasabahRequest, file);

		    return WebResponse.<NasabahResponse>builder()
		            .data(response)
		            .build();
		}

	
	@DeleteMapping("/{noNik}")
	public void delete(@PathVariable String noNik) throws IOException {
		nasabahService.delete(noNik);
	}
}