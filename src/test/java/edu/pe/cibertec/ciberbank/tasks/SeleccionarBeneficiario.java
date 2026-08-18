package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarBeneficiario implements Task {

    private final String beneficiario;

    public SeleccionarBeneficiario(String beneficiario) {
        this.beneficiario = beneficiario;
    }

    public static SeleccionarBeneficiario llamado(String beneficiario) {
        return new SeleccionarBeneficiario(beneficiario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String seleccionado =
                TransferenciaScreen.BENEFICIARIO_SELECCIONADO
                        .resolveFor(actor)
                        .getText();

        if (seleccionado.contains(beneficiario)) {
            return;
        }

        Target opcionBeneficiario =
                Target.the("beneficiario " + beneficiario)
                        .located(By.xpath(
                                "//*[contains(@text,'" + beneficiario + "')]"
                        ));

        actor.attemptsTo(
                Click.on(TransferenciaScreen.SELECTOR_BENEFICIARIO),
                WaitUntil.the(opcionBeneficiario, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(opcionBeneficiario)
        );
    }
}