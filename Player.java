public abstract class Player
{
    protected String name;
    protected String symbol;
    Player(String name, String symbol)
    {
        this.name = name;
        this.symbol = symbol;
    }
    public String getName()
    {
        return name;
    }
    public String getSymbol()
    {
        return symbol;
    }
    @Override
    public String toString()
    {
        return name + " " + symbol + " ";
    }
}