# Cierre opcional del popup de Black Friday

- Se agregó `LaCuracaoPage.BOTON_CERRAR_POPUP_BLACK_FRIDAY` con el XPath `//*[@id='interactive-close-button']`.
- `interaction.CerrarPopupBlackFriday` cierra el botón únicamente cuando está visible; si el popup no aparece, el flujo continúa sin cambios.
- `hooks.PopupBlackFridayHook` ahora está en `src/main/java`, junto con las demás capas del framework. El hook omite el primer step del escenario, donde se carga la página y se inicia el navegador.
- Antes del segundo step espera hasta 5 segundos (con consultas cada 200 ms) para detectar el popup, cubriendo su aparición aleatoria a los 2-4 segundos. La espera agotada se considera normal porque el popup es opcional; en los steps siguientes se realiza una comprobación inmediata.
- El hook y la interacción informan mediante `FormatoConsola` cuándo inicia la comprobación, si el popup aparece, si no aparece y cuándo se ejecuta el clic.
- Después del clic se espera hasta 3 segundos y se confirma que el botón dejó de estar visible. Si el clic falla o el popup sigue visible, se registra el error y el escenario falla con un mensaje explícito.
- La búsqueda inspecciona el documento principal y sus `iframe`/`frame`, manteniendo el contexto del frame donde encontró el botón.
- Si el botón X no cierra el popup, el flujo intenta hacer clic fuera del frame/caja y verifica nuevamente el cierre.
- Se mantiene `hooks` en el `glue` del runner para que Cucumber descubra el hook.
