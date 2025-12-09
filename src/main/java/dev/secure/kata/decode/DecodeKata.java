package dev.secure.kata.decode;


import dev.secure.kata.config.PropertiesConfig;
import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;
import org.springframework.stereotype.Component;

import static dev.secure.kata.constants.KataConstants.*;

@Component
public class DecodeKata {

    private PropertiesConfig prop;

    public DecodeKata(PropertiesConfig prop) {
        this.prop = prop;

        //NO need to do that
        String decryptedTex = getDecryptedTex(prop.getPass());
        System.out.println("Decrypted Text from Method : " + decryptedTex);

        // Just call from Application.yml, you will see it is decrypted.
        System.out.println("Decrypted Text from Application.yml : " + prop.getEncoded());
    }


    private static String getDecryptedTex(String encryptedMessage) {
        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();

        config.setAlgorithm(ALGORITHM);
        config.setKeyObtentionIterations(ITERATIONS);
        config.setPoolSize(POOL_SIZE);
        config.setSaltGeneratorClassName(SALT_GENERATOR);
        config.setIvGeneratorClassName(IV_GENERATOR);
        config.setStringOutputType(OUTPUT_TYPE);
        config.setPassword(ALGORITHM_SECRET);
        encryptor.setConfig(config);

        return encryptor.decrypt(encryptedMessage);
    }
}
