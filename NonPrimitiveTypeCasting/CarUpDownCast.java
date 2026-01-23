package NonPrimitiveTypeCasting;

import java.util.*;

public class CarUpDownCast {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Select car type:");
        System.out.println("1. Mini");
        System.out.println("2. Sedan");
        System.out.println("3. Luxury");

        int choice = sc.nextInt();

        U ride = null;

        if (choice == 1) {
            ride = new M();   // upcasting
        } else if (choice == 2) {
            ride = new S();   // upcasting
        } else if (choice == 3) {
            ride = new L();   // upcasting
        } else {
            System.out.println("Invalid choice");
            return;
        }

        ride.bookRide();

        // Downcasting
        if (ride instanceof M) {
            M m = (M) ride;
            m.mini();
        } else if (ride instanceof S) {
            S s = (S) ride;
            s.sedan();
        } else if (ride instanceof L) {
            L l = (L) ride;
            l.luxury();
        }
    }
}

class U {
    void bookRide() {
        System.out.println("Ride booked");
    }
}

class M extends U {
    void mini() {
        System.out.println("Mini ride selected");
    }
}

class S extends U {
    void sedan() {
        System.out.println("Sedan ride selected");
    }
}

class L extends U {
    void luxury() {
        System.out.println("Luxury ride selected");
    }
}
