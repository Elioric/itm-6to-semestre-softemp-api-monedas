package monedas.api.infraestructura.infraestructura;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

import monedas.api.dominio.DTOs.CapitalDto;

@Service
public class PaisCliente {

    @Autowired
    private RestTemplate restTemplate;

    public CapitalDto obtenerCapital(String pais) {
        String url = "http://localhost:3030/api/paises/capital/" + pais;

        ResponseEntity<CapitalDto> response = restTemplate.exchange(url, HttpMethod.GET, null, CapitalDto.class);
        return response.getBody();
    }
}
