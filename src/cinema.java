import java.util.Scanner;

public class cinema {

    Scanner input = new Scanner(System.in);

    char[][] seats = new char[5][6];

    String[] movies = {
            "Superman",
            "Avatar",
            "Minecraft",
            "Inside Out",
            "F1"
    };

    public static void main(String[] args) {

        cinema c = new cinema();

        c.initialize();

        int choice;

        do {

            System.out.println("\n===== Cinema Booking System =====");
            System.out.println("1- Display Seats");
            System.out.println("2- Book Seat");
            System.out.println("3- Cancel Booking");
            System.out.println("4- Show Movies");
            System.out.println("5- Seat Count");
            System.out.println("0- Exit");
            System.out.print("Enter Choice: ");

            choice = c.input.nextInt();

            switch (choice) {

                case 1:
                    c.displaySeats();
                    break;

                case 2:
                    c.bookSeat();
                    break;

                case 3:
                    c.cancelSeat();
                    break;

                case 4:
                    c.showMovies();
                    break;

                case 5:
                    c.showCount();
                    break;

                case 0:
                    System.out.println("Good Bye");
                    break;

                default:
                    System.out.println("Wrong Choice");

            }

        } while (choice != 0);

    }

    public void initialize() {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                seats[i][j] = 'O';
            }
        }

    }

    public void displaySeats() {

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 6; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }

    }

    public void bookSeat() {

        System.out.print("Enter Seat Number: ");
        int seat = input.nextInt();

        int row = seat / 10;
        int col = seat % 10;

        if (row >= 1 && row <= 5 && col >= 1 && col <= 6) {

            if (seats[row - 1][col - 1] == 'O') {

                seats[row - 1][col - 1] = 'X';
                System.out.println("Seat Booked");

            } else {

                System.out.println("Seat Already Booked");

            }

        } else {

            System.out.println("Invalid Seat");

        }

    }

    public void cancelSeat() {

        System.out.print("Enter Seat Number: ");
        int seat = input.nextInt();

        int row = seat / 10;
        int col = seat % 10;

        if (row >= 1 && row <= 5 && col >= 1 && col <= 6) {

            if (seats[row - 1][col - 1] == 'X') {

                seats[row - 1][col - 1] = 'O';
                System.out.println("Booking Cancelled");

            } else {

                System.out.println("Seat is Already Empty");

            }

        } else {

            System.out.println("Invalid Seat");

        }

    }

    public void showMovies() {

        for (int i = 0; i < movies.length; i++) {

            System.out.println((i + 1) + "- " + movies[i]);

        }

    }

    public void showCount() {

        int available = 0;
        int booked = 0;

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 6; j++) {

                if (seats[i][j] == 'O') {
                    available++;
                } else {
                    booked++;
                }

            }

        }

        System.out.println("Available Seats = " + available);
        System.out.println("Booked Seats = " + booked);

        if (booked >= 24) {
            System.out.println("Almost Full");
        }

    }

}

