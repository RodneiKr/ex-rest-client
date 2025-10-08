package org.kr.exrestclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ExRestClientApplication {

	public static void main(String[] args) {
        System.out.println("--- inicio ---");
		SpringApplication.run(ExRestClientApplication.class, args);
        System.out.println("--- fim ---");
	}

}
