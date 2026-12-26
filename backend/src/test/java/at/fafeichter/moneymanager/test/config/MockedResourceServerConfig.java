package at.fafeichter.moneymanager.test.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import java.io.IOException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Profile("test")
@TestConfiguration
public class MockedResourceServerConfig {

	@Value("classpath:jwt/public_key.txt")
	private Resource publicKey;

	@Bean
	public JwtDecoder jwtDecoder() throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
		byte[] encoded = Base64.getMimeDecoder().decode(publicKey.getContentAsByteArray());
		KeyFactory keyFactory = KeyFactory.getInstance("RSA");
		X509EncodedKeySpec keySpec = new X509EncodedKeySpec(encoded);
		RSAPublicKey rsaPublicKey = (RSAPublicKey) keyFactory.generatePublic(keySpec);

		return NimbusJwtDecoder.withPublicKey(rsaPublicKey).build();
	}
}