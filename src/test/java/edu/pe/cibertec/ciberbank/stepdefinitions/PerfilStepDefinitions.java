package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.AbrirPerfil;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;

public class PerfilStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before("@perfil")
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After("@perfil")
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} inició sesión para gestionar su perfil con el usuario {string}")
    public void queInicioSesionParaGestionarSuPerfil(
            String actor,
            String usuario
    ) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }

    @Y("abre la pantalla de perfil")
    public void abreLaPantallaDePerfil() {
        theActorInTheSpotlight().attemptsTo(
                AbrirPerfil.desdeElDashboard()
        );
    }

    @Cuando("cierra la sesión")
    public void cierraLaSesion() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(PerfilScreen.BOTON_CERRAR_SESION),
                WaitUntil.the(
                        LoginScreen.CAMPO_USUARIO,
                        isVisible()
                ).forNoMoreThan(20).seconds()
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.CAMPO_USUARIO)
                        .isDisplayed(),
                Ensure.that(LoginScreen.CAMPO_CLAVE)
                        .isDisplayed(),
                Ensure.that(LoginScreen.BOTON_INGRESAR)
                        .isDisplayed()
        );
    }

    @Cuando("presiona el botón atrás del sistema")
    public void presionaElBotonAtrasDelSistema() {
        BrowseTheWeb.as(theActorInTheSpotlight())
                .getDriver()
                .navigate()
                .back();
    }

    @Entonces("no debería volver al dashboard")
    public void noDeberiaVolverAlDashboard() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DashboardScreen.SALUDO)
                        .isNotDisplayed()
        );
    }
}