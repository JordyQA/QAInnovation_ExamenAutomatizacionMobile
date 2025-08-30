package com.nttdata.steps;

import com.nttdata.screens.MyDemoAppScreen;
import org.junit.Assert;

public class MyDemoAppSteps {

    MyDemoAppScreen myDemoAppScreen;

    public void validacionInicioApp(String tituloApp) {
        Assert.assertTrue("La app no cargó correctamente", myDemoAppScreen.validarTituloApp(tituloApp));
    }

    public void validarCargaProductos() {
        Assert.assertTrue("No se cargaron los productos", myDemoAppScreen.validarProductosCargados());
    }

    public void agregarProductoAlCarrito(String producto, int cantidad) {
        myDemoAppScreen.seleccionarProducto(producto);
        myDemoAppScreen.agregarUnidades(cantidad);
    }

    public void validarCarrito() {
        Assert.assertTrue("El carrito no se actualizó correctamente", myDemoAppScreen.validarCarrito());
    }
}
