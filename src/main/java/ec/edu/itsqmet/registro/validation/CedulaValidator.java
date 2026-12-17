package ec.edu.itsqmet.registro.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CedulaValidator implements ConstraintValidator<CedulaValida, String> {

    @Override
    public boolean isValid(String cedula, ConstraintValidatorContext context) {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            return true;
        }
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        int tercero = cedula.charAt(2) - '0';
        if (!((provincia >= 1 && provincia <= 24) || provincia == 30) || tercero >= 6) {
            return false;
        }
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int producto = (cedula.charAt(i) - '0') * (i % 2 == 0 ? 2 : 1);
            suma += (producto > 9) ? producto - 9 : producto;
        }
        int verificador = (10 - suma % 10) % 10;
        return verificador == cedula.charAt(9) - '0';
    }
}
