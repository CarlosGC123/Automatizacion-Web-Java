# Credenciales mediante variables de entorno Base64

Se agregó `util.EncriptadoBase64` en la capa de librerías base, con los métodos `encriptar` y `desencriptar`, usando UTF-8. `ObtenerCredenciales` conserva sus métodos existentes y ahora decodifica `CORREO_ELECTRONICO` y `PASSWORD` al leerlos.

Las variables de entorno deben contener el resultado Base64 de cada valor. Por ejemplo, en PowerShell se puede generar y establecer cada valor así:

```powershell
$correoBase64 = [Convert]::ToBase64String([Text.Encoding]::UTF8.GetBytes("correo"))
$passwordBase64 = [Convert]::ToBase64String([Text.Encoding]::UTF8.GetBytes("password"))
$env:CORREO_ELECTRONICO = $correoBase64
$env:PASSWORD = $passwordBase64
```

Base64 es una codificación reversible, no cifrado: no protege secretos frente a quien pueda leer las variables de entorno. Para credenciales reales, utiliza un gestor de secretos o un mecanismo de cifrado con gestión segura de claves. No guardes los valores reales ni sus versiones Base64 en el repositorio.
