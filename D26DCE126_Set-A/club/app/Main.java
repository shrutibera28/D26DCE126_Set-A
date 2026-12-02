package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {

    public static void handleFreeze(Membership member, int days) {

        if (member instanceof Freezable) {

            Freezable f = (Freezable) member;

            try {
                f.freeze(days);

                System.out.println(
                    member.getName() + ": frozen "
                    + days + " day(s)"
                );

            } catch (FreezeLimitException e) {

                System.out.println(
                    member.getName() + ": " + e.getMessage()
                );
            }

        } else {

            System.out.println(
                member.getName()
                + ": freezing not available for "
                + member.type()
            );
        }
    }

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (int i = 0; i < members.length; i++) {

            System.out.println(
                "Created: " + members[i].receipt()
            );
        }

        try {

            Membership m = new BasicMembership("Tina", 0);
            System.out.println("Created: " + m.receipt());

        } catch (InvalidDurationException e) {

            System.out.println("Rejected: " + e.getMessage());
        }

        handleFreeze(members[2], 20);
        handleFreeze(members[2], 15);
        handleFreeze(members[3], 30);
        handleFreeze(members[0], 10);
        double total = 0.0;

        for (int i = 0; i < members.length; i++) {

            total = total + members[i].totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.println(
            "Total fees: Rs. " + String.format("%.2f", total)
        );
    }
}
