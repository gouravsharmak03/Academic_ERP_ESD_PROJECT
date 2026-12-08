
package edu.iiitb.academic_erp.controller;

import edu.iiitb.academic_erp.service.ResourceNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ModelAndView notFound(ResourceNotFoundException ex) {
        ModelAndView mv = new ModelAndView("error");
        mv.setStatus(HttpStatus.NOT_FOUND);
        mv.addObject("message", ex.getMessage());
        return mv;
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ModelAndView staticResourceNotFound(NoResourceFoundException ex) {
        ModelAndView mv = new ModelAndView("error");
        mv.setStatus(HttpStatus.NOT_FOUND);
        mv.addObject("message", "The requested resource was not found.");
        return mv;
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView unexpected(Exception ex) {
        ModelAndView mv = new ModelAndView("error");
        mv.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        mv.addObject(
            "message",
            "Something went wrong. Please try again or contact the ERP administrator."
        );
        return mv;
    }
}
