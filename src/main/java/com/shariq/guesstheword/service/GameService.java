package com.shariq.guesstheword.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@Scope("prototype")
public class GameService {

    private String randomlyChoosenWord = null;

    private String[] randomWords ={"father","mother","sister","string","hello","light","java"};

    private char[] allCharactersOfTheWord;

    Random random = new Random();

    public GameService() {

        randomlyChoosenWord = randomWords[random.nextInt(randomWords.length)];
        System.out.println("Randomly Choosen word is " + randomlyChoosenWord);
        allCharactersOfTheWord = new char[randomlyChoosenWord.length()];
    }

    @Override
    public String toString() {

        String ret=" ";

        for(char ch : allCharactersOfTheWord) {

            if(ch == '\u0000') {
                ret += "_";
            }
            else {
                ret += ch;
            }
            ret = ret + " ";
        }

        return ret;
    }
    public boolean addGuess(char guessedChar) {

        boolean isGuessCorrect = false;

        for(int i = 0; i < randomlyChoosenWord.length(); i++) {
        if(guessedChar == randomlyChoosenWord.charAt(i)) {

            allCharactersOfTheWord[i] = guessedChar;
            isGuessCorrect = true;
        }
        }
        return isGuessCorrect;
    }

}
