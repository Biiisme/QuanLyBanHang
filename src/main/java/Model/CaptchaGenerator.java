package Model;

import java.util.Random;

public class CaptchaGenerator {
	public static String generateCaptcha() {
		String chars = " ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		StringBuilder captcha = new StringBuilder();
		Random rand = new Random();
		for(int i=0; i<5; i++) {
			captcha.append(chars.charAt(rand.nextInt(chars.length())));
			
		}
		return captcha.toString();
		
		
	}
}
