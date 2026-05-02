package com.re.bai3.controller;

import com.re.bai3.dto.WithdrawDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class WithdrawController {
    @GetMapping
    public String showWithdrawForm(Model model){
        model.addAttribute("withdraw", new WithdrawDto());
        return "/withdraw-form";
    }

    @PostMapping("/withdraw")
    public String withdrawMoney(
            @Valid @ModelAttribute("withdraw") WithdrawDto withdraw,
            BindingResult bindingResult
    ){
        if(bindingResult.hasErrors()){
            return "/withdraw-form";
        }

        return "redirect:/success";
    }
}
