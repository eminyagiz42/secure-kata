package dev.secure.kata.constants;

public final class KataConstants {
    private KataConstants() {}

    public static final String ALGORITHM = "PBEWITHHMACSHA512ANDAES_256";
    public static final String ITERATIONS = "1000";
    public static final String POOL_SIZE = "1";
    public static final String SALT_GENERATOR = "org.jasypt.salt.RandomSaltGenerator";
    public static final String IV_GENERATOR = "org.jasypt.iv.RandomIvGenerator";
    public static final String OUTPUT_TYPE = "base64";
    public static final String ALGORITHM_SECRET = "REPLACE_ME_JASYPT_SECRET";
}
