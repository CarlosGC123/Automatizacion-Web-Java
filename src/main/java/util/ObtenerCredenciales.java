package util;

public class ObtenerCredenciales {

    public static String CorreoElectronico(){
        return System.getenv("CORREO_ELECTRONICO");
    }

    public static String Password(){
        return System.getenv("PASSWORD");
    }

}
