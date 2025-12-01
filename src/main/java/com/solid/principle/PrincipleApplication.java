package com.solid.principle;

import com.solid.principle.notification.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrincipleApplication {

	public static void main(String[] args) {

		SpringApplication.run(PrincipleApplication.class, args);

//		## Usage (Easy to extend)

		NotificationService emailService =
				new NotificationService(new EmailNotifier());
		emailService.notify("Welcome to the bank!");

		NotificationService smsService =
				new NotificationService(new SMSNotifier());
		smsService.notify("Your balance is low.");

		NotificationService pushService =
				new NotificationService(new PushNotifier());
		pushService.notify("New promotion available!");

		TelegramNotifier telegramNotifier = new TelegramNotifier();
		NotificationService telegramService =
				new NotificationService(telegramNotifier);
		telegramService.notify("Your transaction is complete.");

	}

}
