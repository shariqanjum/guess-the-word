package com.shariq.guesstheword.controllers;


import com.shariq.guesstheword.service.GameService;
import com.shariq.guesstheword.utils.GameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class GameController {

    @Autowired
    GameService gameService;

    @Autowired
    GameUtils gameUtils;

    @GetMapping("/game-home")
    public String showGameHomePage(@RequestParam(value = "guessedchar", required = false) String guessedchar, Model model) {

        System.out.println("Captured word is " + guessedchar);

       String randomWord = gameService.toString();

       if(guessedchar != null) {
           boolean isGuessCorrect = gameService.addGuess(guessedchar.charAt(0));
           randomWord = gameService.toString();

           if(isGuessCorrect == false) {
               gameUtils.reduceTry();
           }
       }
        System.out.println("number of tries rem " + gameUtils.getRemainingTries());
        model.addAttribute("wordToDisplay", randomWord);

        model.addAttribute("triesLeft",gameUtils.getRemainingTries());

        return "game-home-page";

    }

    @GetMapping("/reload")
    public String reloadGame(Model model) {

        gameService = gameUtils.reload();

        gameUtils.resetTries();

        return "redirect:/game-home";
    }
}
