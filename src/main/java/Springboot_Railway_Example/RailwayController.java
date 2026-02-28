package Springboot_Railway_Example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class RailwayController {
	
	@GetMapping("/railway")
	public String getRailway() {
		return "Welcome to Railway System";
	}

}
