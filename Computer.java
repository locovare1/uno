package layne;

import java.util.ArrayList; // from chatgpt
import java.util.List; // from chatgpt

public class Computer {
    public static boolean CheckCard(Card card, Card topCard)
    {
        String cFunction = card.getFunction();
        String cColor = card.getColor();
        String cValue = card.getValue();
        
        String tFunction = topCard.getFunction();
        String tColor = topCard.getColor();
        String tValue = topCard.getValue();
        
        if (cColor.equals(tColor) || cValue.equals(tValue) || cColor.equals("Wild"))
        {
            // check if can stack (LATER)
            
            return true;
        }
        else 
        { 
            return false; 
            
        }
    }
    
    public static String ChooseColor()
    {
        int number = (int) (Math.random() * 4) + 1;
        
        if (number == 1) { return "r"; }
        if (number == 2) { return "g"; }
        if (number == 3) { return "b"; }
        if (number == 4) { return "y"; }
        else { return "none"; }
    }
    
    public static void UseCard(Card topCard, 
                               List<Card> deck, List<Card> shuffledCards,
                               List<Card> computerCards, List<Card> otherCards,
                               String currentPlayer, String nextPlayer)
    {
        List<Card> usableCards = new ArrayList<>();

        String currentColor = topCard.getColor();
        
        for (int i = 0; i <= computerCards.size() - 1; i++)
        {
            if (CardHandler.CheckCard(computerCards.get(i), topCard))
            {
                usableCards.add(computerCards.get(i));
            }
        }

        if (usableCards.length() == 0)
        {
            CardHandler.takeCard(deck, computerCards, shuffledCards, topCard);
        }
        else
        {
            int randNum = (int) (Math.random() * usableCards.size()); // from chatGPT
            Card chosenCard = usableCards.get(randNum);
            
            String function = chosenCard.getFunction();
            
            System.out.println("Current player: " + currentPlayer);
            
            if (function.equals("CC"))
            {
                if (CheckCard(chosenCard, topCard))
                {
                    int indexOfCard = computerCards.indexOf(chosenCard);
                    deck.add(0, chosenCard);
                    computerCards.remove(indexOfCard);
                    System.out.println("current player : " + currentPlayer);
                    System.out.println(currentPlayer + " put down " + chosenCard);
                    
                    
                    
                    String color = ChooseColor();
                    
                    if (color.equals("r"))
                    {
                        chosenCard.alterColor("Red");
                    }
                    else if (color.equals("g"))
                    {
                        chosenCard.alterColor("Green");
                    }
                    else if (color.equals("b"))
                    {
                        chosenCard.alterColor("Blue");
                    }
                    else if (color.equals("y"))
                    {
                        chosenCard.alterColor("Yellow");
                    }
                    System.out.println("Current Player" + currentPlayer);
                    System.out.println("Card color is now " + color + " and the current player is " + currentPlayer);
                    currentPlayer = nextPlayer;
                }
            }
            else if (function.equals("CCD4"))
            {
                if (CheckCard(chosenCard, topCard))
                {
                    int indexOfCard = computerCards.indexOf(chosenCard);
                    deck.add(0, chosenCard);
                    computerCards.remove(indexOfCard);
                        
                        
                    for (int i = 1; i <= 4; i++)
                    {
                        otherCards.add(shuffledCards.get(0));
                        shuffledCards.remove(shuffledCards.get(0));
                    }
                    System.out.println("current player : " + currentPlayer);
                    System.out.println(currentPlayer + " put down " + chosenCard);
                        
                    currentPlayer = currentPlayer;
                        
                    String color = ChooseColor();
                        
                    if (color.equals("r"))
                    {
                        chosenCard.alterColor("Red");
                    }
                    else if (color.equals("g"))
                    {
                        chosenCard.alterColor("Green");
                    }
                    else if (color.equals("b"))
                    {
                        chosenCard.alterColor("Blue");
                    }
                    else if (color.equals("y"))
                    {
                        chosenCard.alterColor("Yellow");
                    }
                        
                    System.out.println("Card color is now " + color + " and the current player is " + currentPlayer);
                }
            }
            else if (function.equals("ST"))
            {
                if (CheckCard(chosenCard, topCard))
                {
                    int indexOfCard = computerCards.indexOf(chosenCard);
                    deck.add(0, chosenCard);
                    computerCards.remove(indexOfCard);
                        
                    System.out.println("current player : " + currentPlayer);
                    System.out.println(currentPlayer + " put down " + chosenCard);
                        
                    currentPlayer = nextPlayer;

                }
            }
            else if (function.equals("R"))
            {
                if (CheckCard(chosenCard, topCard))
                {
                    int indexOfCard = computerCards.indexOf(chosenCard);
                    deck.add(0, chosenCard);
                    computerCards.remove(indexOfCard);
                    System.out.println("current player : " + currentPlayer);
                    System.out.println(currentPlayer + " put down " + chosenCard);
                    currentPlayer = currentPlayer;
                }
            }
            else if (function.equals("D2"))
            {
                if (CheckCard(chosenCard, topCard))
                {
                    int indexOfCard = computerCards.indexOf(chosenCard);
                    deck.add(0, chosenCard);
                    computerCards.remove(indexOfCard);
                    
                    for (int i = 1; i <= 2; i++)
                    {
                        otherCards.add(shuffledCards.get(0));
                        shuffledCards.remove(shuffledCards.get(0));
                    }
                        
                    System.out.println("current player : " + currentPlayer);
                        
                    System.out.println(currentPlayer + " put down " + chosenCard);
                    currentPlayer = currentPlayer;
                }
            }
            else if (function.equals("N"))
            {
                if (CheckCard(chosenCard, topCard))
                {
                    int indexOfCard = computerCards.indexOf(chosenCard);
                    deck.add(0, chosenCard);
                    computerCards.remove(indexOfCard);
                    
                    System.out.println("current player : " + currentPlayer);
                    System.out.println(currentPlayer + " put down " + chosenCard);
                    currentPlayer = nextPlayer;

                }
            }
        }   
    }
}