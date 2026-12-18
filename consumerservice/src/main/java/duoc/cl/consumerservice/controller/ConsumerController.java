package duoc.cl.consumerservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import duoc.cl.consumerservice.service.ConsumerMgService;

@RestController
@RequestMapping("/api")
public class ConsumerController {

    private final ConsumerMgService consumerMgService;


    public ConsumerController(ConsumerMgService consumerMgService) {
        this.consumerMgService = consumerMgService;
    }


    @GetMapping("/mensaje/ultimo")
	public ResponseEntity<String> obtenerUltimoMensaje() {

		String message = consumerMgService.obtenerUltimoMensaje();

		if (null == message) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.ok(message);
		}
	}

}
