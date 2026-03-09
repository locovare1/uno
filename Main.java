package layne;

import java.util.Scanner;
import java.util.ArrayList; // from chatgpt
import java.util.List; // from chatgpt

public class Main {
    
    public static void main(String[] args) {
        
        List<Card> cards = new ArrayList<>();
        List<Card> shuffledCards = new ArrayList<>();
        List<Card> deck = new ArrayList<>();
        List<Card> player1Cards = new ArrayList<>();
        List<Card> player2Cards = new ArrayList<>();
        
        Scanner scanner = new Scanner(System.in);
        
        
        
        CardHandler.MakeCards(cards);
        shuffledCards = CardHandler.ShuffleCards(cards);
        CardHandler.HandOutCards(shuffledCards, player1Cards, player2Cards);
        
        //transfer top of shuffled deck to deck
        Card topOfShuffledDeck = shuffledCards.get(0);
        deck.add(0, topOfShuffledDeck);
        shuffledCards.remove(0);
        
        /*
        for (Card card : shuffledCards) // these for loops are from chatgpt (for testing purposes)
        {
            System.out.println(card);
        }
        System.out.println();
        for (Card card : player1Cards)
        {
            System.out.println(card);
        }
        System.out.println();
        for (Card card : player2Cards)
        {
            System.out.println(card);
        }
        */
        System.out.println();
        System.out.println("============ UNO ============");
        
        System.out.println("Name: ");
        String name = scanner.nextLine();
        
        System.out.println("Welcome to Uno, " + name + ". Let the games begin!");
        
        System.out.println("Player 1 Cards: " + player1Cards);
        System.out.println("Player 2 Cards: " + player2Cards);
        
        Game.MainGameLoop(deck, shuffledCards, player1Cards, player2Cards);
        
        
    }
    
    //76 number cards (0-9 in red, yellow, green, blue), 
    //24 action cards (2 of each color: Skip, Reverse, Draw Two), 
    //and 8 wild cards (4 Wild, 4 Wild Draw Four)
    
}