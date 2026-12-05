# Cierre opcional del popup de Black Friday

- Se agregó `LaCuracaoPage.BOTON_CERRAR_POPUP_BLACK_FRIDAY` con el XPath `//*[@id='interactive-close-button']`.
- `interaction.CerrarPopupBlackFriday` cierra el botón únicamente cuando está visible; si el popup no aparece, el flujo continúa sin cambios.
- `hooks.PopupBlackFridayHook` ahora está en `src/main/java`, junto con las demás capas del framework. El hook omite el primer step del escenario, donde se carga la página y se inicia el navegador.
- Antes del segundo step espera hasta 5 segundos (con consultas cada 200 ms) para detectar el popup, cubriendo su aparición aleatoria a los 2-4 segundos. La espera agotada se considera normal porque el popup es opcional; en los steps siguientes se realiza una comprobación inmediata.
- El hook y la interacción informan mediante `FormatoConsola` cuándo inicia la comprobación, si el popup aparece, si no aparece y cuándo se ejecuta el clic.
- Después del clic se espera hasta 3 segundos y se confirma que el botón dejó de estar visible. Si el clic falla o el popup sigue visible, se registra el error y el escenario falla con un mensaje explícito.
- La búsqueda usa Selenium puro (sin las esperas implícitas de Serenity) y recorre el documento principal, los shadow roots abiertos y los `iframe`/`frame` anidados (hasta 4 niveles, incluidos los iframes dentro de shadow roots), mediante `LaCuracaoPage.BOTON_CERRAR_POPUP_BLACK_FRIDAY` (XPath) y `BOTON_CERRAR_POPUP_BLACK_FRIDAY_CSS` (para el shadow DOM).
- Cierre: primero clic en la X (nativo y, si falla, por JavaScript); si no se confirma el cierre, clic exterior sobre el overlay (fuera del iframe del popup). Siempre se vuelve al documento principal al terminar.
- Si el popup no se encuentra tras la espera, se imprime un diagnóstico (URL e iframes con id, class, visibilidad y src) para identificar dónde está realmente.
- Se mantiene `hooks` en el `glue` del runner para que Cucumber descubra el hook.
