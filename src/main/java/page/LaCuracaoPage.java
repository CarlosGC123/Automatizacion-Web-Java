package page;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LaCuracaoPage extends PageObject {
    //AGREGAR PRODUCTO AL CARRITO DE COMPRAS
    public static final Target CAMPO_BUSQUEDA = Target.the("Campo para buscar productos en LaCuracao").located(By.xpath("//input[@placeholder='¿Qué estás buscando?' and @role='combobox']"));
    public static final Target BOTON_BUSCAR = Target.the("Boton para buscar productos").located(By.xpath("//button[@title='Buscar']"));
    public static final Target RESULTADO_PRIMERA_POSICION = Target.the("Primer resultado encontrado en la busqueda").located(By.xpath("//div[@class='product-item-info']//span//img[@class='product-image-photo']"));
    public static final Target BOTON_AGREGAR_CARRITO = Target.the("Boton para agregar al carrito de compras").located(By.id("product-addtocart-button"));
    public static final Target BOTON_INCREMENTAR_CANTIDAD = Target.the("Boton para incrementar la cantidad del producto").located(By.xpath("//div[@class='control']//button[@class='qty-control qty-add']"));
    public static final Target MENSAJE_EXITO_PRODUCTO_AGREGADO = Target.the("Mensaje de éxito al agregar producto al carrito").located(By.xpath("//span[@class='modal-title' and contains(text(), 'Tu producto')]"));

    //BUSQUEDA POR CATEGORIAS
    public static final Target BOTON_CATEGORIAS = Target.the("Boton para buscar categorias").located(By.xpath("//div[@class='header-middle-left ']//span[@class='action nav-toggle']"));
    public static final Target TITULO_MENU_CATEGORIAS = Target.the("Titulo del Menu vertical desplegable de categorias").located(By.xpath("//strong[@class='gefe-drawer__title']"));
    public static final Target OPCION_CATEGORIA_ESTILO_DE_VIDA  = Target.the("Opcion para ingresar a la categoria Estilo de vida").located(By.xpath("//a[contains(@class, 'level-top  has-cat-icon')][.//span[contains(text(), 'Estilo de vida')]]"));
    public static Target SeleccionarOpcionPorCategoria(String nombre_categoria){
        return Target.the("Opcion para ingresar a la categoria " + nombre_categoria).
                located(By.xpath("//a[contains(@class, 'level-top  has-cat-icon')][.//span[contains(text(), '"+nombre_categoria+"')]]"));
    }
    public static final Target TITULO_CATEGORIA_ESTILO_DE_VIDA = Target.the("Titulo de la categoria Estilo de vida").located(By.xpath("//h1[@id='page-title-heading']//span[text()='Estilo de vida']"));
    public static Target TituloPorCategoria (String nombre_categoria){
        return Target.the("Titulo de la categoria " + nombre_categoria).
                located(By.xpath("//h1[@id='page-title-heading']//span[text()='"+nombre_categoria+"']"));

    }

    //BUSQUEDA POR SUBCATEGORIAS
    public static final Target OPCION_SUB_CATEGORIA_LAPTOPS = Target.the("Opcion para ingresar a la sub-categoria Laptops").located(By.xpath("//span[@class='cat-name' and text()='Laptops']"));
    public static Target SeleccionarOpcionPorSubCategoria(String nombre_sub_categoria){
        return Target.the("Titulo de la sub-categoria " + nombre_sub_categoria).
                located(By.xpath("//span[@class='cat-name' and text()='"+nombre_sub_categoria+"']"));
    }


    public static final Target BTN_ANADIR_CARRITO_LAPTOP_LENOVO_IDEAPAD = Target.the("Boton para añadir carrito de una Laptop Lenovo Ideapad")
            .located(By.xpath("//div[@class='product details product-item-details'][.//strong[.//*[contains(text(),'Laptop Lenovo Ideapad Slim 3 15.6')]]]//button"));

    public Target BotonAnadirCarritoSegunModelo(String nombre_modelo){
        return Target.the("Boton para añadir carrito del producto con nombre " + nombre_modelo).
                located(By.xpath("//div[@class='product details product-item-details'][.//strong[.//*[contains(text(),'"+nombre_modelo+"')]]]//button"));
    }
}
