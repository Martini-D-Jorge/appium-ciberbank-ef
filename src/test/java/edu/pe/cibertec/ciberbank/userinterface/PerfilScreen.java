package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PerfilScreen {

    private static final String PAQUETE =
            "edu.pe.cibertec.ciberbank:id/";

    private PerfilScreen() {
    }

    public static final Target BOTON_CERRAR_SESION =
            Target.the("botón Cerrar sesión")
                    .located(By.id(PAQUETE + "btn_cerrar_sesion"));

    public static final Target PANTALLA_PERFIL =
            Target.the("pantalla Perfil")
                    .located(By.id(PAQUETE + "pantalla_perfil"));

    public static final Target BOTON_ATRAS =
            Target.the("botón atrás")
                    .located(By.id(PAQUETE + "btn_atras"));
}