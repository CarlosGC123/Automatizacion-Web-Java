package util;

public class ObtenerCredenciales {

    public static String CorreoElectronico(){
        return obtenerCredencial("CORREO_ELECTRONICO");
    }

    public static String Password(){
        return obtenerCredencial("PASSWORD");
    }

    private static String obtenerCredencial(String nombreVariable) {
        String valorCodificado = System.getenv(nombreVariable);
        if (valorCodificado == null || valorCodificado.isBlank()) {
            throw new IllegalStateException(
                    "La variable de entorno " + nombreVariable + " no está definida o está vacía"
            );
        }
        return EncriptadoBase64.desencriptar(valorCodificado);
    }

}
