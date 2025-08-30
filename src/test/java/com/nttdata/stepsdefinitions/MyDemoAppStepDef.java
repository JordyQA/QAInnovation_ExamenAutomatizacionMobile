package com.nttdata.stepsdefinitions;

import com.nttdata.steps.MyDemoAppSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class MyDemoAppStepDef {

    @Steps
    MyDemoAppSteps myDemoAppSteps;

    @Given("estoy en la aplicación de MyDemoApp")
    public void estoyEnLaAplicaciónDeMyDemoApp() {
        myDemoAppSteps.validacionInicioApp("Products");
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        myDemoAppSteps.validarCargaProductos();
    }

    @When("agrego {string} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(String unidades, String producto) {
        int cantidad = Integer.parseInt(unidades);
        myDemoAppSteps.agregarProductoAlCarrito(producto, cantidad);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        myDemoAppSteps.validarCarrito();
    }
}
