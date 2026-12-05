package util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;

public final class EncriptadoBase64 {

    private EncriptadoBase64() {
    }

    public static String encriptar(String texto) {
        Objects.requireNonNull(texto, "El texto que se va a codificar no puede ser null");
        return Base64.getEncoder().encodeToString(texto.getBytes(StandardCharsets.UTF_8));
    }

    public static String desencriptar(String textoCodificado) {
        Objects.requireNonNull(textoCodificado, "El texto codificado no puede ser null");
        byte[] textoDecodificado = Base64.getDecoder().decode(textoCodificado);
        return new String(textoDecodificado, StandardCharsets.UTF_8);
    }
}
