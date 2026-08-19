package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class DesplazarLista implements Task {

    public static DesplazarLista haciaAbajo() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebElement lista = MovimientosScreen.LISTA_MOVIMIENTOS
                .resolveFor(actor);

        Point ubicacion = lista.getLocation();
        Dimension tamanio = lista.getSize();

        int centroX = ubicacion.getX()
                + (tamanio.getWidth() / 2);

        int inicioY = ubicacion.getY()
                + (int) (tamanio.getHeight() * 0.80);

        int finY = ubicacion.getY()
                + (int) (tamanio.getHeight() * 0.20);

        PointerInput dedo =
                new PointerInput(
                        PointerInput.Kind.TOUCH,
                        "dedo"
                );

        Sequence desplazamiento =
                new Sequence(dedo, 1);

        desplazamiento.addAction(
                dedo.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        centroX,
                        inicioY
                )
        );

        desplazamiento.addAction(
                dedo.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

        desplazamiento.addAction(
                dedo.createPointerMove(
                        Duration.ofMillis(800),
                        PointerInput.Origin.viewport(),
                        centroX,
                        finY
                )
        );

        desplazamiento.addAction(
                dedo.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

        Interactive driver =
                (Interactive) BrowseTheWeb.as(actor).getDriver();

        driver.perform(
                Collections.singletonList(desplazamiento)
        );
    }
}