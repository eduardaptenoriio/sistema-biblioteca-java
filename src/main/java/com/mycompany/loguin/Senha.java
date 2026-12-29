package com.mycompany.loguin;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Protege as senhas com PBKDF2, para que não sejam salvas em texto puro. */
public final class Senha {

    private static final String PREFIXO = "pbkdf2$";
    private static final int ITERACOES = 600_000;

    private Senha() {
    }

    /** Gera o valor que será salvo no banco: prefixo, sal e hash. */
    public static String gerarHash(String senha) {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        Base64.Encoder base64 = Base64.getEncoder();
        return PREFIXO + base64.encodeToString(sal) + "$" + base64.encodeToString(calcular(senha, sal));
    }

    /** Verifica se a senha digitada corresponde ao valor salvo. */
    public static boolean confere(String senha, String salvo) {
        if (senha == null || salvo == null || !salvo.startsWith(PREFIXO)) {
            return false;
        }
        String[] partes = salvo.split("\\$");
        Base64.Decoder base64 = Base64.getDecoder();
        byte[] esperado = base64.decode(partes[2]);
        return MessageDigest.isEqual(esperado, calcular(senha, base64.decode(partes[1])));
    }

    private static byte[] calcular(String senha, byte[] sal) {
        try {
            PBEKeySpec spec = new PBEKeySpec(senha.toCharArray(), sal, ITERACOES, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Não foi possível proteger a senha.", e);
        }
    }
}
