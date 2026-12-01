public class NewPlayer extends Player
{
    NewPlayer(String name, String symbol)
    {
        super(name,symbol);
    }
    @Override
    public String toString()
    {
        return super.toString() + "Press button to roll dice whoever rolls higher goes first.";
    }
}