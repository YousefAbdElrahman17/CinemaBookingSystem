import java.util.Scanner;

public class Main{

    static Scanner in = new Scanner(System.in);
    static int availableSeats = 0;
    static int bookedSeats =    0;


    public static void main(String[] args){

        //new char[5][6];
        //{"Superman","Avatar","Minecraft","Inside Out","F1"};

        //---------- Seats -----------
        System.out.println("Enter number of rows and columns that will represent the seats");
        System.out.print("Rows(between 1,9): ");
        int rowsNum = Integer.parseInt(in.nextLine());
        System.out.print("Columns(between 1,9): ");
        int colsNum = Integer.parseInt(in.nextLine());
        char[][] seats = new char[rowsNum][colsNum];

        for(int i=0; i<rowsNum; i++){
            for(int j=0; j<colsNum; j++){
                seats[i][j] = 'O';
            }
        }
        availableSeats = (rowsNum*colsNum);

        //---------- Movies ---------
        System.out.print("Enter number of movies: ");
        int moviesNum = Integer.parseInt(in.nextLine());
        String[] moviesNames = new String[moviesNum];
        System.out.println("movie Names");
        for(int i=0; i<moviesNum; i++){
            System.out.print("Movie("+(i+1)+"): ");
            moviesNames[i] = in.nextLine();
        }

        //-------- Menu ---------
        menu: while (true) {
            System.out.print(""" 
                    ========= Cinema =========
                    1. Display Seats
                    2. Book Seat
                    3. Cancel Booking
                    4. Show all movies
                    5. Show number of available and booked seats
                    0. Exit
                    =======================
                    """);
            System.out.print(": ");
            int choice = Integer.parseInt(in.nextLine());
            switch (choice) {
                case 1 -> displaySeats(seats, rowsNum, colsNum);
                case 2 -> bookSeat(seats, rowsNum, colsNum);
                case 3 -> cancelBooking(seats, rowsNum, colsNum);
                case 4 -> showAllMovies(moviesNames);
                case 5 -> showSeatsStatus(rowsNum, colsNum);
                case 0 -> {
                    exit();
                    break menu;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    public static void displaySeats(char[][] seats, int rows, int cols){
        System.out.print(" ");
        for(int i=1; i<=cols; i++){
            System.out.print(" "+i);
        }
        for(int i=0; i<rows; i++){
            System.out.print("\n"+ (i+1));
            for(int j=0; j<cols; j++){
                System.out.print(" "+seats[i][j]);
            }
        }
        System.out.println();
    }

    public static void bookSeat(char[][] seats, int rowsNum, int colsNum){
        System.out.print("Enter seat number (row then seat, ex:23): ");
        int book = Integer.parseInt(in.nextLine());
        int row = (book / 10);
        int col = (book % 10);
        if(row<=rowsNum && row>0 && col<=colsNum && col>0){
            if(seats[row - 1][col - 1]!='X') {
                seats[row - 1][col - 1] = 'X';
                System.out.println("Booked Successfully.");
                availableSeats--;
                bookedSeats++;
            }
            else{
                System.out.println("Not available.");
            }
        }
        else{
            System.out.println("Invalid Seat.");
        }
    }

    public static void cancelBooking(char[][] seats, int rowsNum, int colsNum){
        System.out.print("Enter your seat: ");
        int book = Integer.parseInt(in.nextLine());
        int row = (book / 10);
        int col = (book % 10);
        if(row<=rowsNum && row>0 && col<=colsNum && col>0){
            if(seats[row - 1][col - 1]=='X') {
                seats[row - 1][col - 1] = 'O';
                System.out.println("Booked cancelled Successfully.");
                availableSeats++;
                bookedSeats--;
            }
            else{
                System.out.println("This Seat already not booked.");
            }
        }
        else{
            System.out.println("Invalid Seat.");
        }
    }

    public static void showAllMovies(String[] moviesNames){
        for(int i = 0; i<moviesNames.length; i++){
            System.out.println( (i+1) + ". " +  moviesNames[i]);
        }
    }

    public static void showSeatsStatus(int rowsNum, int colsNum){
        System.out.print("Available seats: "+availableSeats + "\nBooked Seats: "+bookedSeats);
        System.out.print((bookedSeats>(rowsNum*colsNum*0.8))?"\nAlmost Full\n":"\n");
    }

    public static void exit(){
        System.out.println("Goodbye!");
    }
}