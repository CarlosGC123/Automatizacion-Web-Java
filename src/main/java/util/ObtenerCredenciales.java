package util;

public class ObtenerCredenciales {

    public static String decodificar(String textoCodificado) {
        byte[] decodedBytes = java.util.Base64.getDecoder().decode(textoCodificado);
        return new String(decodedBytes);
    }

    public static String QuitarCodificacion(String textoCodificado) {
        if (textoCodificado.startsWith("base64:")) {
            String base64Part = textoCodificado.substring(7); // Eliminar "base64:" del inicio
            return decodificar(base64Part);
        } else {
            return textoCodificado; // No es una cadena codificada en Base64
        }
    }

    public static String CorreoElectronico(){
        return System.getenv("CORREO_ELECTRONICO");
    }

    public static String Password(){
        return System.getenv("PASSWORD");
    }
}
