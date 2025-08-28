package com.lugovoy.spring.mvc;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class myController {


    @RequestMapping("/askDetails")
    public String askEmployDetails(Model model){
        model.addAttribute("employee",new Employee());
        return "ask-emp-details-view";
    }


    @RequestMapping("/showDetails")
    public String showEmpDetails(@Valid @ModelAttribute("employee") Employee emp, BindingResult result, Model model){

      if (result.hasErrors()){
          return "ask-emp-details-view";
      }
      else{
          return "show-emp-details-view";
      }
    }
}


