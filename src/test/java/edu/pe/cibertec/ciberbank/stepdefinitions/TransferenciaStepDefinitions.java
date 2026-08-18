package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.AbrirTransferencia;
import edu.pe.cibertec.ciberbank.tasks.ConfirmarTransferencia;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IngresarMontoTransferencia;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.tasks.SeleccionarBeneficiario;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class TransferenciaStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before("@transferencia")
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After("@transferencia")
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} inició sesión con el usuario {string}")
    public void queInicioSesionConElUsuario(String actor, String usuario) {

        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE),
                AbrirTransferencia.desdeElDashboard()
        );
    }

    @Cuando("intenta transferir {word} al beneficiario {string}")
    public void intentaTransferirAlBeneficiario(
            String monto,
            String beneficiario
    ) {
        theActorInTheSpotlight().attemptsTo(
                SeleccionarBeneficiario.llamado(beneficiario),
                IngresarMontoTransferencia.de(monto)
        );
    }

    @Cuando("transfiere {word} al beneficiario {string}")
    public void transfiereAlBeneficiario(
            String monto,
            String beneficiario
    ) {
        theActorInTheSpotlight().attemptsTo(
                SeleccionarBeneficiario.llamado(beneficiario),
                IngresarMontoTransferencia.de(monto)
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void aceptaElDialogoDeConfirmacion() {

        theActorInTheSpotlight().attemptsTo(
                ConfirmarTransferencia.aceptandoElDialogo()
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberiaVerUnNumeroDeOperacionGenerado() {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        TextoDe.el(TransferenciaScreen.NUMERO_OPERACION)
                ).startsWith("OP-")
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void elSaldoDeberiaQuedarEn(String saldo) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        TextoDe.el(TransferenciaScreen.SALDO_ACTUALIZADO)
                ).isEqualTo(saldo)
        );
    }

    @Entonces("debería ver el mensaje de error de transferencia {string}")
    public void deberiaVerElMensajeDeErrorDeTransferencia(String mensaje) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        TextoDe.el(TransferenciaScreen.ERROR_TRANSFERENCIA)
                ).isEqualTo(mensaje)
        );
    }
}