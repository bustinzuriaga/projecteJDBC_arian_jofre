package cat.projecte;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Passwords {

	private static final int ITERACIONS = 600_000;

	public static String hash(char[] password) throws GeneralSecurityException {
		byte[] salt = new byte[16];
		new SecureRandom().nextBytes(salt);
		byte[] hash = pbkdf2(password, salt, ITERACIONS);
		Base64.Encoder b64 = Base64.getEncoder();
		return ITERACIONS + ":" + b64.encodeToString(salt)
						  + ":" + b64.encodeToString(hash);
	}

	public static boolean verificar(char[] password, String desat)
			throws GeneralSecurityException {
		String[] p = desat.split(":");
		byte[] salt = Base64.getDecoder().decode(p[1]);
		byte[] esperat = Base64.getDecoder().decode(p[2]);
		byte[] calculat = pbkdf2(password, salt, Integer.parseInt(p[0]));
		return MessageDigest.isEqual(esperat, calculat);
	}

	private static byte[] pbkdf2(char[] password, byte[] salt, int iteracions)
			throws GeneralSecurityException {
		PBEKeySpec spec = new PBEKeySpec(password, salt, iteracions, 256);
		return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
							   .generateSecret(spec)
							   .getEncoded();
	}
}
