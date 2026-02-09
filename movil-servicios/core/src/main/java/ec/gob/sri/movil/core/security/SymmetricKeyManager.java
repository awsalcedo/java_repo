package ec.gob.sri.movil.core.security;

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import static java.util.logging.Level.FINE;
import java.util.logging.Logger;

/**
 * Created by Victor Valencia on 27/10/2015.
 */
public class SymmetricKeyManager {

    private static final String ALGORITM = "Blowfish";
    //generation KEY :"Od4ZVvzBX4fxAYYA";
    private static final Logger LOGGER = Logger.getLogger(SymmetricKeyManager.class.getName());
    private static final int NUMERO_CARACTERES_B_TO_HEXA = 16;
    private static final int NUMERO_CARACTERES_HEXA_TO_B = 2;

    public byte[] encrypt(String key, String plainText) {

        SecretKey secretKey = null;
        try {
            secretKey = new SecretKeySpec(key.getBytes("UTF-8"), ALGORITM);
            Cipher cipher = Cipher.getInstance(ALGORITM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);

            return cipher.doFinal(plainText.getBytes("UTF-8"));
        }catch (UnsupportedEncodingException | IllegalBlockSizeException |
                InvalidKeyException | BadPaddingException | NoSuchAlgorithmException |
                NoSuchPaddingException e) {
            LOGGER.log(FINE,e.toString());
            return null;
        }
    }

    public String encryptToString(String key, String plainText) {
        return bytesToHex(encrypt(key, plainText));
    }

    public String decrypt(String key, byte... encryptedText){

        SecretKey secretKey;
        byte[] decrypted;
        try {
            secretKey = new SecretKeySpec(key.getBytes("UTF-8"), ALGORITM);
            Cipher cipher = Cipher.getInstance(ALGORITM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            decrypted = cipher.doFinal(encryptedText);
            return new String(decrypted);
        }catch (UnsupportedEncodingException | IllegalBlockSizeException |
                InvalidKeyException | BadPaddingException | NoSuchAlgorithmException |
                NoSuchPaddingException e) {
            LOGGER.log(FINE, e.toString());
            return null;
        }
    }

    public String decrypt(String key, String encryptedText) {
        return decrypt(key,hexToBytes(encryptedText));
    }


    public static String bytesToHex(byte... data) {
        if (data == null) {
            return null;
        }
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < data.length; i++) {
            if ((data[i] & 0xFF) < NUMERO_CARACTERES_B_TO_HEXA) {
                buffer.append("0" + Integer.toHexString(data[i] & 0xFF));
            }else {
                buffer.append(Integer.toHexString(data[i] & 0xFF));
            }
        }
        return buffer.toString();
    }

    public static byte[] hexToBytes(String str) {
        if (str == null) {
            return null;
        } else if (str.length() < NUMERO_CARACTERES_HEXA_TO_B) {
            return null;
        } else {
            int len = str.length() / 2;
            byte[] buffer = new byte[len];
            for (int i = 0; i < len; i++) {
                buffer[i] = (byte) Integer.parseInt(str.substring(i * 2, i * 2 + 2), 16);
            }
            return buffer;
        }

    }
}
