package layne;

import java.util.ArrayList; // from chatgpt
import java.util.List; // from chatgpt
import java.util.Scanner;

/*
    card functions:
    CC- change color
    CCD4- change color draw 4
    ST- skip turn
    R- reverse
    D2- draw 2
    N- none
*/

public class CardHandler {
	
	public static void takeCard(List<Card> deck, List<Card> cards, List<Card> shuffledCards,Card topCard)
	{
		Card deckCard = deck.get(0);
		
		if (CheckCard(deckCard, topCard))
		{
			shuffledCards.add(0, deckCard);
			deck.remove(deckCard);
		}
		else
		{
			cards.add(deckCard);
			deck.remove(deckCard);
		}
		
	}
	
	public static void MakeCards(List<Card> cards)
    {
        for (int i = 1; i <= 4; i++) // makes all the non +4 wild cards
        {
            cards.add(new Card("Wild", "Wild", "CC"));
        }
        
        for (int i = 1; i <= 4; i++) // makes all the +4 wild cards
        {
            cards.add(new Card("Wild +4", "Wild", "CCD4"));
        }
        
        for (int i = 1; i <= 4; i++) // makes all the special cards in all the colors
        {
            String color = "";
        
            if (i == 1) {color = "Blue";} // 1 = blue, 2 = green, 3 = yellow, 4 = red
            if (i == 2) {color = "Green";}
            if (i == 3) {color = "Yellow";}
            if (i == 4) {color = "Red";}
            
            for (int j = 1; j <= 2; j++)
            {
                cards.add(new Card("Skip", color, "ST"));
                cards.add(new Card("Reverse", color, "R"));
                cards.add(new Card("Draw Two", color, "D2"));
            }
        }
        for (int i = 1; i <= 4; i++) // makes all the special cards in all the colors
        {
            String color = "";
        
            if (i == 1) {color = "Blue";} // 1 = blue, 2 = green, 3 = yellow, 4 = red
            if (i == 2) {color = "Green";}
            if (i == 3) {color = "Yellow";}
            if (i == 4) {color = "Red";}
            
            cards.add(new Card(Integer.toString(0), color, "N"));
            
            for (int j = 1; j <= 9; j++)
            {
                cards.add(new Card(Integer.toString(j), color, "N"));
                cards.add(new Card(Integer.toString(j), color, "N"));
            }
        }
    }
    
    public static List<Card> ShuffleCards(List<Card> cards)
    {
        int maxNumber = 108;
        int randomNumber = 0;
        
        List<Card> shuffledCards = new ArrayList<>();
        
        for (int i = 1; i <= 108; i++)
        {
            randomNumber = (int) (Math.random() * maxNumber) + 0;
            shuffledCards.add(cards.get(randomNumber));
            cards.remove(cards.get(randomNumber));
            maxNumber--;
        }
        
        return shuffledCards;
    }
    
    public static void HandOutCards(List<Card> shuffledCards, List<Card> player1Cards, List<Card> player2Cards)
    {
        for (int i = 1; i <= 7; i++)
        {
            player1Cards.add(shuffledCards.get(0));
            shuffledCards.remove(shuffledCards.get(0));
        }
        for (int i = 1; i <= 7; i++)
        {
            player2Cards.add(shuffledCards.get(0));
            shuffledCards.remove(shuffledCards.get(0));
        }
        
    }
    
    public static Card GetTopCard(List<Card> deck)
    {
        
        
        return deck.get(0);
    }
    
    public static boolean CheckCard(Card card, Card topCard)
    {
        
        if (card.getColor().equals(topCard.getColor()) || card.getValue().equals(topCard.getValue()) || card.getColor().equals("Wild"))
        {
            // check if can stack (LATER)
            return true;
        }
        else 
        { 
            return false; 
            
        }
    }
    
    public static void UseCard(Card card, Card topCard, 
                               List<Card> deck, List<Card> shuffledCards,
                               List<Card> playerCards, List<Card> otherCards,
                               String currentPlayer, String nextPlayer)
    {
        Scanner scanner = new Scanner(System.in);
        
        String function = card.getFunction();
        
        if (function.equals("CC"))
        {
            if (CheckCard(card, topCard))
            {
                int indexOfCard = playerCards.indexOf(card);
                deck.add(0, card);
                playerCards.remove(indexOfCard);
                currentPlayer = nextPlayer;
                
                System.out.println(currentPlayer + " put down " + card);
                
                System.out.println("What would you like to change the color to?");
                System.out.println("The accepted values are: r, g, b, y");
                String color = scanner.nextLine();
                if (color.equals("r"))
                {
                    card.alterColor("Red");
                }
                else if (color.equals("g"))
                {
                    card.alterColor("Green");
                }
                else if (color.equals("b"))
                {
                    card.alterColor("Blue");
                }
                else if (color.equals("y"))
                {
                    card.alterColor("Yellow");
                }
                else
                {
                    System.out.println("That is not an accepted color!");
                }
                
                System.out.println("Card color is now " + color + " and the current player is " + currentPlayer);
            }
            else { System.out.println("You cannot use this card!"); }
        }
        else if (function.equals("CCD4"))
        {
            if (CheckCard(card, topCard))
            {
                int indexOfCard = playerCards.indexOf(card);
                deck.add(0, card);
                playerCards.remove(indexOfCard);
                currentPlayer = currentPlayer;
                
                for (int i = 1; i <= 4; i++)
                {
                    otherCards.add(shuffledCards.get(0));
                    shuffledCards.remove(shuffledCards.get(0));
                }
                
                System.out.println(currentPlayer + " put down " + card);
                
                System.out.println("What would you like to change the color to?");
                System.out.println("The accepted values are: r, g, b, y");
                String color = scanner.nextLine();
                if (color.equals("r"))
                {
                    card.alterColor("Red");
                }
                else if (color.equals("g"))
                {
                    card.alterColor("Green");
                }
                else if (color.equals("b"))
                {
                    card.alterColor("Blue");
                }
                else if (color.equals("y"))
                {
                    card.alterColor("Yellow");
                }
                else
                {
                    System.out.println("That is not an accepted color!");
                }
                
                System.out.println("Card color is now " + color + " and the current player is " + currentPlayer);
            }
            else { System.out.println("You cannot use this card!"); }
        }
        else if (function.equals("ST"))
        {
            if (CheckCard(card, topCard))
            {
                int indexOfCard = playerCards.indexOf(card);
                deck.add(0, card);
                playerCards.remove(indexOfCard);
                
                currentPlayer = currentPlayer;
                
                System.out.println(currentPlayer + " put down " + card);
                
            }
            else { System.out.println("You cannot use this card!"); }
        }
        else if (function.equals("R"))
        {
            if (CheckCard(card, topCard))
            {
                int indexOfCard = playerCards.indexOf(card);
                deck.add(0, card);
                playerCards.remove(indexOfCard);
                currentPlayer = nextPlayer;
                
                System.out.println(currentPlayer + " put down " + card);
            }
            else { System.out.println("You cannot use this card!"); }
        }
        else if (function.equals("D2"))
        {
            if (CheckCard(card, topCard))
            {
                int indexOfCard = playerCards.indexOf(card);
                deck.add(0, card);
                playerCards.remove(indexOfCard);
                currentPlayer = currentPlayer;
                
                for (int i = 1; i <= 2; i++)
                {
                    otherCards.add(shuffledCards.get(0));
                    shuffledCards.remove(shuffledCards.get(0));
                }
                
                System.out.println(currentPlayer + " put down " + card);
            }
            else { System.out.println("You cannot use this card!"); }
        }
        else if (function.equals("N"))
        {
            if (CheckCard(card, topCard))
            {
                int indexOfCard = playerCards.indexOf(card);
                deck.add(0, card);
                playerCards.remove(indexOfCard);
                
                currentPlayer = nextPlayer;
                
                System.out.println(currentPlayer + " put down " + card);
                
            }
            else { System.out.println("You cannot use this card!"); }
        }
    }
    
    /*
    card functions:
    CC- change color
    CCD4- change color draw 4
    ST- skip turn
    R- reverse
    D2- draw 2
    N- none
*/
}