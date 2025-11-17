package in.ashokit.Utility;

import java.security.SecureRandom;

public class PwdUtils {

	private static final String CHAR_SET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "0123456789";
    private static final int PASSWORD_LENGTH = 10; // You can change this

	public static String generateRandomPwd()
	{
	     SecureRandom random = new SecureRandom();
	        StringBuilder sb = new StringBuilder(PASSWORD_LENGTH);

	        for (int i = 0; i < PASSWORD_LENGTH; i++) {
	            int randomIndex = random.nextInt(CHAR_SET.length());
	            sb.append(CHAR_SET.charAt(randomIndex));
	        }

	        return sb.toString();
	}
}
