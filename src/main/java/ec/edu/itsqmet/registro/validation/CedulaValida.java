package ec.edu.itsqmet.registro.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CedulaValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CedulaValida {
    String message() default "La cédula ingresada no es válida";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
