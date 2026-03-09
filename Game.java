package layne;

import java.util.ArrayList; // from chatgpt
import java.util.List; // from chatgpt
import java.util.Scanner;

public class Game {
    public static String MainGameLoop(List<Card> deck, List<Card> shuffledCards, List<Card> player1Cards, List<Card> player2Cards)
    {
        
        Card topCard = CardHandler.GetTopCard(deck);
        Scanner scanner = new Scanner(System.in);
        
        String winner = "";
        String value = topCard.getValue();
        String color = topCard.getColor();
        String currentPlayer = "";
        String nextPlayer = "";
        int indexToUse = 0;
        int turn = 1;
        
        while (winner.equals(""))
        {
            int amountOfCards = player1Cards.size();
            
            System.out.println("\nTop card is: " +  CardHandler.GetTopCard(deck) + "\n");
            
            System.out.println("Turn # " + turn + "\n");
            
            //System.out.println(cardToUse);
            
            if (turn % 2 == 0) { currentPlayer = "Player 2"; nextPlayer = "Player 1"; }
            else { currentPlayer = "Player 1"; nextPlayer = "Player 2"; }
            
            if (currentPlayer.equals("Player 1"))
            {
                for (int i = 0; i < player1Cards.size(); i++)
                {
                        System.out.println((i + 1) + ". " + player1Cards.get(i));
                }
                
                System.out.print("\nWhat card would you like to use? ");

                indexToUse = (scanner.nextInt()) - 1;
                Card cardToUse = player1Cards.get(indexToUse);
                System.out.println(cardToUse + "\n");
                
                CardHandler.UseCard(cardToUse, topCard, deck, shuffledCards, player1Cards, player2Cards, currentPlayer, nextPlayer);
            }
            else
            {
                Computer.UseCard(topCard, deck, shuffledCards, player2Cards, player1Cards, currentPlayer, nextPlayer);
            }
            
            turn++;
        }
        return winner;
    }
}