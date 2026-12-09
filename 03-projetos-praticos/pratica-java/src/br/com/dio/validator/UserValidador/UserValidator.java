package br.com.dio.validator.UserValidador;

import br.com.dio.exepition.VelidatorExepition;
import br.com.dio.model.UserModel;
import org.xml.sax.SAXException;

import javax.xml.validation.Validator;

public class UserValidator {

    private UserValidator() {
    }
    public static void veryModel (final UserModel model) throws ValidatorException {
        if (stringIsBlank(model.getNome() ))
            throw new ValidatorException("informe um nome valido");
        if (model.getNome().length() <= 1)
            throw new ValidatorException("o nome deve ter mais q um caracterio");
        if (stringIsBlank(model.getEmail()))
            throw new ValidatorException("informe um e-mail valido");
        if (!model.getEmail().contains("@") ||(!model.getEmail().contains(".")))
            throw  new ValidatorException("informe um email valido");


    }



    private static  boolean stringIsBlank(final String value){
        return value == null || value.isBlank();
    }
}
