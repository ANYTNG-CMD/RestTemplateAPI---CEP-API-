package consultacep;

import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import consultacepDTO.cepResultDTO;

@RestController
@RequestMapping("consulta-cep")
public class consultaCepAPI {

	@GetMapping("{cep}")
	public cepResultDTO consultaCep(@PathVariable( "cep")String cep) throws RestClientException {
		RestTemplate retTemplate = new RestTemplate();
		
			ResponseEntity< cepResultDTO> resp =
					RestTemplate
					.getForEntity(
							String.format("viacep.com.br/ws/%s/json/", cep),
					cepResultDTO.class);
			

		

	return resp.getBody();
}}