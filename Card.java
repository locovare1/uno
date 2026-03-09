package layne;

import java.util.ArrayList; // from chatgpt
import java.util.List; // from chatgpt

public class Card {
    private String value;
    private String color;
    private String functionOfCard;
    
    public Card(String value, String color, String functionOfCard)
    {
        this.value = value;
        this.color = color;
        this.functionOfCard = functionOfCard;
    }
    
    public String getValue()
    {
        return this.value;
    }
    
    public String getColor()
    {
        return this.color;
    }
    
    public String getFunction()
    {
        return this.functionOfCard;
    }
    
    public void alterColor(String color)
    {
        this.color = color;
    }
    
    //76 number cards (0-9 in red, yellow, green, blue), 
    //24 action cards (2 of each color: Skip, Reverse, Draw Two), 
    //and 8 wild cards (4 Wild, 4 Wild Draw Four)
    
    public String toString()
    {
        return "a " + color + " card with a value of " + value;
    }
}
