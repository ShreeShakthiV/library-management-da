package com.example.library.validator;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

@FacesValidator("isbnValidator")
public class ISBNValidator implements Validator {

    @Override
    public void validate(FacesContext context, UIComponent component, Object value) 
            throws ValidatorException {
        String isbn = value.toString().replaceAll("-", "");
        
        if (isbn.length() != 10 && isbn.length() != 13) {
            FacesMessage msg = new FacesMessage("ISBN must be 10 or 13 digits");
            msg.setSeverity(FacesMessage.SEVERITY_ERROR);
            throw new ValidatorException(msg);
        }
        
        if (!isbn.matches("\\d+")) {
            FacesMessage msg = new FacesMessage("ISBN must contain only numbers");
            msg.setSeverity(FacesMessage.SEVERITY_ERROR);
            throw new ValidatorException(msg);
        }
    }
}