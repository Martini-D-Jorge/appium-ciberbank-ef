package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ConfirmacionScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConfirmacionScreen() {
    }

    public static final Target BOTON_CONFIRMAR =
            Target.the("botón Confirmar")
                    .located(By.id(PAQUETE + "btn_confirmar"));

    public static final Target BOTON_ACEPTAR =
            Target.the("botón Aceptar del diálogo de confirmación")
                    .located(By.id("android:id/button1"));

    public static final Target BOTON_CANCELAR =
            Target.the("botón Cancelar del diálogo de confirmación")
                    .located(By.id("android:id/button2"));
}