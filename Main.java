package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;


public class Main
{
    public static void main(String[] args)
    {
       
        Membership[] members = {
            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };

        for(Membership member : members)
        {
            System.out.println("Created: " + member.receipt());
        }


        try
        {
            Membership invalid = new BasicMembership("Tina", 0);
            System.out.println("Created: " + invalid.receipt());
        }
        catch(InvalidDurationException e)
        {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership[] freezeTargets = { members[2], members[2], members[3], members[0] };
        int[] freezeDays = { 20, 15, 30, 10 };

        for(int i = 0; i < freezeTargets.length; i++)
        {
            Membership member = freezeTargets[i];
            int days = freezeDays[i];
            if(member instanceof Freezable)
                {
                Freezable freezable = (Freezable) member;
                try
                {
                    freezable.freeze(days);
                    System.out.println(member.getName() + ": frozen " + days + " day(s)");
                }
                catch (FreezeLimitException e)
                {
                    System.out.println(member.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(member.getName() + ": freezing not available for " + member.type());
            }
        }

        double totalFees = 0.0;
        for(Membership member : members)
        {
            totalFees += member.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", totalFees));
    }
}
