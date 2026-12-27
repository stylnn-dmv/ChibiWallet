package com.example.ChibiWallet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@SpringBootApplication
public class ChibiWalletApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChibiWalletApplication.class, args);
	}

}
