import java.util.ArrayList;

public class Project {
        /* * ================== SCENARIO DESCRIPTION ==================
         * My project simulates a Shopping Centre Entertainment zone.
         * * The system manages a generic 'Entertainment' category which includes 
         * specific venues: an 'Arcade' for retro gaming and a 'Cinema' for movies.
         * * Before playing, customers interact with a standalone 'TokenMachine' 
         * to buy tokens (featuring a "Buy 1 Get 1 Free" promo).
         * * The Arcade offers a 'Happy Hour' discount upon entry, and the Cinema
         * provides tiered pricing for Children and Seniors.
         * ==========================================================
         */

    public static void main(String[] args) {

        // ==================================================
        // 1. INITIAL SETUP & OBJECT CREATION
        // ==================================================
        
        // Wallet to track total spending
        double totalSpent = 0.00;

        // Create Venues
        Arcade myArcade = new Arcade("Galaxy Retro Zone", 15.0);
        Cinema myCinema = new Cinema("Grand City IMAX", 25.0, true);
        TokenMachine myMachine = new TokenMachine(200, 1.50); // 200 tokens, $1.50 each

        // Populate Arcade Games (More detailed now)
        myArcade.addGame("Pac-Man [Classic]");
        myArcade.addGame("Street Fighter II [Fighting]");
        myArcade.addGame("Mario Kart DX [Racing]");
        myArcade.addGame("Time Crisis [Shooter]");
        myArcade.addGame("Dance Dance Revolution [Rhythm]");

        // ==================================================
        // 2. MAIN SCENARIO LOOP
        // ==================================================
        Scanner input = new Scanner(System.in); // We use standard Scanner or your In class
        boolean keepRunning = true;

        System.out.println("**************************************************");
        System.out.println("* WELCOME TO THE SHOPPING CENTRE ENTERTAINMENT *");
        System.out.println("**************************************************");

        while (keepRunning) {
            System.out.println("\n"); 
            System.out.println("================  MAIN MENU  =================");
            System.out.println("|  1. View All Venue Details                 |");
            System.out.println("|  2. Buy Tokens (DOUBLE TOKEN PROMO!)       |");
            System.out.println("|  3. Visit Arcade (View Games & Prices)     |");
            System.out.println("|  4. Go to Cinema (Select Ticket Type)      |");
            System.out.println("|  5. Check My Wallet (Total Spent)          |");
            System.out.println("|  6. Exit                                   |");
            System.out.println("==============================================");
            System.out.print(">> Please enter your choice (1-6): ");

            // Using your 'In' class logic here (calling In.nextInt())
            int choice = In.nextInt();

            // --- OPTION 1: VIEW DETAILS ---
            if (choice == 1) {
                System.out.println("\n~~~~~~~~~~~~~~~ VENUE STATUS ~~~~~~~~~~~~~~~");
                System.out.println(myArcade.toString());
                System.out.println("--------------------------------------------");
                System.out.println(myCinema.toString());
                System.out.println("--------------------------------------------");
                System.out.println(myMachine.toString());
                System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            }
            
            // --- OPTION 2: BUY TOKENS (Double Promo) ---
            else if (choice == 2) {
                System.out.println("\n$$$ TOKEN MACHINE PROMO: BUY 1 GET 1 FREE $$$");
                System.out.print("How many token 'packs' do you want to pay for? ");
                int payFor = In.nextInt();
                
                // The machine calculates cost and returns it
                double cost = myMachine.buyTokens(payFor);
                
                if (cost > 0) {
                    totalSpent += cost; // Add to wallet tracking
                    System.out.println("   [Transaction Complete]");
                    System.out.println("   Added $" + cost + " to your total spending.");
                }
            }
            
            // --- OPTION 3: ARCADE ---
            else if (choice == 3) {
                myArcade.openVenue(); // Lowers entry fee
                // User pays entry fee
                totalSpent += myArcade.getEntryFee();
                System.out.println("   (Entry fee of $" + myArcade.getEntryFee() + " added to bill)");
                
                myArcade.showGames(); // Shows the detailed list
            }
            
            // --- OPTION 4: CINEMA (Ticket Types) ---
            else if (choice == 4) {
                myCinema.openVenue();
                
                System.out.println("\n--- SELECT TICKET TYPE ---");
                System.out.println("1. Standard Adult ($" + myCinema.getEntryFee() + ")");
                System.out.println("2. Child / Student (50% OFF)");
                System.out.println("3. Senior Citizen (30% OFF)");
                System.out.println("4. Gold Class VIP (+$10 Surcharge)");
                System.out.print(">> Choose ticket (1-4): ");
                
                int ticketType = In.nextInt();
                double ticketPrice = myCinema.calculateTicketPrice(ticketType);
                
                System.out.println("\n   Ticket Issued: $" + ticketPrice);
                totalSpent += ticketPrice;
                System.out.println("   (Added to your total bill)");
            } 
            
            // --- OPTION 5: CHECK WALLET ---
            else if (choice == 5) {
                System.out.println("\n$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
                System.out.println("");
                System.out.println(" TOTAL SPENT THIS SESSION: $" + totalSpent);
                System.out.println("");
                System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
            }
            
            // --- OPTION 6: EXIT ---
            else if (choice == 6) {
                System.out.println("\nThank you for visiting!");
                System.out.println("Final Bill: $" + totalSpent);
                keepRunning = false;
            }
            
            // --- ERROR HANDLING ---
            else {
                System.out.println("\n[!] Invalid selection. Try again.");
            }
        }
    }
}

// ==========================================
// CLASSES START HERE
// ==========================================

// --- PARENT CLASS ---
class Entertainment {
    protected String venueName;
    protected double entryFee;

    public Entertainment(String name, double fee) {
        this.venueName = name;
        this.entryFee = fee;
    }

    public String getVenueName() { return venueName; }
    public double getEntryFee() { return entryFee; }

    public void openVenue() {
        System.out.println("\n>>> Opening " + venueName + "...");
    }

    // Default VIP calculation (can be overridden)
    public double calculateVIPCost() {
        return entryFee * 0.90;
    }
}

// --- CHILD 1: ARCADE (HD Features) ---
class Arcade extends Entertainment {
    
    // HD Requirement: ArrayList
    private ArrayList<String> gameList;

    public Arcade(String name, double fee) {
        super(name, fee);
        this.gameList = new ArrayList<String>();
    }

    public void addGame(String gameName) {
        gameList.add(gameName);
    }

    public void showGames() {
        System.out.println("\n   --- INSTALLED GAMES LIST ---");
        if (gameList.size() > 0) {
            for (int i = 0; i < gameList.size(); i++) {
                // Formatting with a bullet point
                System.out.println("   > Game " + (i + 1) + ": " + gameList.get(i));
            }
            System.out.println("   ----------------------------");
        } else {
            System.out.println("   [No games currently installed]");
        }
    }

    @Override
    public void openVenue() {
        // Changes parent attribute
        this.entryFee = this.entryFee - 5.00; // Big discount
        System.out.println("\n>>> WELCOME TO THE ARCADE!");
        System.out.println(">>> HAPPY HOUR ACTIVE: Entry fee dropped to $" + this.entryFee);
    }

    public String toString() {
        return "ARCADE: " + venueName + "\n   Fee: $" + entryFee + "\n   Games Count: " + gameList.size();
    }
}

// --- CHILD 2: CINEMA (New Ticket Logic) ---
class Cinema extends Entertainment {
    private boolean has3D;

    public Cinema(String name, double fee, boolean has3D) {
        super(name, fee);
        this.has3D = has3D;
    }

    // New method for specific ticket types
    public double calculateTicketPrice(int type) {
        double finalPrice = this.entryFee;
        
        if (type == 1) { // Standard
            System.out.println("   [Type: Standard Adult]");
        } 
        else if (type == 2) { // Child
            finalPrice = finalPrice * 0.50; // 50% off
            System.out.println("   [Type: Child Ticket - 50% OFF]");
        } 
        else if (type == 3) { // Senior
            finalPrice = finalPrice * 0.70; // 30% off
            System.out.println("   [Type: Senior Ticket - 30% OFF]");
        } 
        else if (type == 4) { // Gold Class
            finalPrice = finalPrice + 10.00; // Add $10
            System.out.println("   [Type: Gold Class VIP]");
        }
        
        // Add 3D surcharge if applicable
        if (has3D) {
            finalPrice += 2.00;
            System.out.println("   (Includes +$2.00 3D Glasses Fee)");
        }
        
        return finalPrice;
    }

    @Override
    public void openVenue() {
        System.out.println("\n>>> DIMMING LIGHTS at " + venueName + "...");
    }

    public String toString() {
        String type;

        if (has3D) {
            type = "IMAX 3D";
        } else {
            type = "Standard Screen";
        }

        return "CINEMA: " + venueName + "\n   Tech: " + type + "\n   Base Fee: $" + entryFee;
    }
}

// --- STANDALONE: TOKEN MACHINE (Double Logic) ---
class TokenMachine {
    private int tokensAvailable;
    private double pricePerToken;

    public TokenMachine(int startTokens, double price) {
        this.tokensAvailable = startTokens;
        this.pricePerToken = price;
    }

    public double buyTokens(int amountToPayFor) {
        // THE "DOUBLE TOKEN" LOGIC
        int tokensToDispense = amountToPayFor * 2;
        
        if (tokensToDispense <= tokensAvailable) {
            tokensAvailable -= tokensToDispense;
            double totalCost = amountToPayFor * pricePerToken;
            
            System.out.println("\n   === TRANSACTION SUCCESS ===");
            System.out.println("   You paid for: " + amountToPayFor);
            System.out.println("   PROMO APPLIED: You receive " + tokensToDispense + " tokens!");
            System.out.println("   Cost: $" + totalCost);
            return totalCost;
        }
        
        else {
            System.out.println("\n   [!] ERROR: Machine empty. Only " + tokensAvailable + " left.");
            return 0.0;
        }
    }

    public String toString() {
        return "TOKEN MACHINE STATUS:\n   Stock: " + tokensAvailable + " units\n   Price: $" + pricePerToken + " per unit (Buy 1 Get 1 Free!)";
    }
}
