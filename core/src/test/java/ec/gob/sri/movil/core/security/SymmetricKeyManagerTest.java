package ec.gob.sri.movil.core.security;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

/**
 * Created by vovm010815 on 27/10/2015.
 */
public class SymmetricKeyManagerTest {

    private static final String SC_PCQ_AR3_WY6J = "scPCQAr3Wy6j";
	private static final String OD4Z_VVZ_BX4FX_AYYA = "Od4ZVvzBX4fxAYYA";

	@Test
    public void testSymmetricKeyManager(){

        SymmetricKeyManager symManager = new SymmetricKeyManager();

            byte[] encrypted = symManager.encrypt(OD4Z_VVZ_BX4FX_AYYA, SC_PCQ_AR3_WY6J);
       
            String decrypted = symManager.decrypt(OD4Z_VVZ_BX4FX_AYYA, encrypted);
            assertEquals(decrypted,SC_PCQ_AR3_WY6J);

            String encryptedToString = symManager.encryptToString(OD4Z_VVZ_BX4FX_AYYA, SC_PCQ_AR3_WY6J);

            String decryptedAlt = symManager.decrypt(OD4Z_VVZ_BX4FX_AYYA, encryptedToString);
            assertEquals(decryptedAlt,SC_PCQ_AR3_WY6J);

            byte[] encrypted2 = symManager.encrypt(OD4Z_VVZ_BX4FX_AYYA, "zyphopnam91V");

            String decrypted2 = symManager.decrypt(OD4Z_VVZ_BX4FX_AYYA, "9b863d0e6d4a7898ad4b0e0c7cf6841a");
            assertEquals(decrypted2,"zyphopnam91V");
            assertNotEquals(decrypted2, "CLAVEPARAENCRIPTAR");

    }
}
