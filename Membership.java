package club.model;


public abstract class Membership
{
    private static int createdCount = 0;

    private final String id;
    private final String name;
    private final int months;

    
    protected Membership(String name, int months)
    {
        if(months < 1 || months > 24)
        {
            throw new InvalidDurationException("Invalid duration: " + months + " (allowed 1 to 24)");
        }
       
        createdCount++;
        this.id = String.format("FC%03d", createdCount);
        this.name = name;
        this.months = months;
    }

    
    protected Membership(String name)
    {
        this(name, 1);
    }

    public String getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public int getMonths()
    {
        return months;
    }

    public static int getCreated()
    {
        return createdCount;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee()
    {
        return monthlyFee() * months;
    }

    public String receipt()
    {
        return String.format("%s %s %s %d month(s) Rs. %.2f",id, name, type(), months, totalFee());
    }
}
