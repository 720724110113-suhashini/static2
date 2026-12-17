class User {
    String username;
    int attempts = 0;

    static int maxAttempts = 3;

    // Static block
    static {
        System.out.println("Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
    }

    // Constructor
    User(String name) {
        username = name;
    }

    // Login method
    void login(boolean correctPassword) {
        if (isEligible(this)) {
            if (correctPassword) {
                System.out.println(username + " Login Successful!");
                attempts = 0;
            } else {
                attempts++;
                System.out.println(username + " Incorrect Password!");
                System.out.println("Attempts: " + attempts);

                if (attempts == maxAttempts) {
                    System.out.println(username + " Account Locked!");
                }
            }
        } else {
            System.out.println(username + " Account is Locked!");
        }
        System.out.println();
    }

    // Static method
    static boolean isEligible(User u) {
        return u.attempts < maxAttempts;
    }

    public static void main(String[] args) {

        User u1 = new User("Arun");
        User u2 = new User("Bala");
        User u3 = new User("Kumar");

        System.out.println("\n--- Login Process ---");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);
        u2.login(true);

        u3.login(false);
        u3.login(true);
    }
}
