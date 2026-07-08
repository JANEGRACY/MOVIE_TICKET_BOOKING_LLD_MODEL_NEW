import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("WELCOME TO TEAM 6 MOVIE BOOKING SYSTEM");
        BookingSystem bs=new BookingSystem();
        while(true){
            System.out.println("1.Admin");
            System.out.println("2.Customer");
            System.out.println("3.Ticket counter staff");
            System.out.println("4.Exit Application");
            System.out.println("Enter your role: ");
            int role=s.nextInt();
            System.out.println();
            switch(role){
                case 1:{

                while(true){
                System.out.println(" ADMIN MENU ");
                System.out.println("1.Add a new movie");
                System.out.println("2.View all available movies."); 
                System.out.println("3.Display the total number of available seats for specific movies."); 
                System.out.println("4.View Customer Details");
                System.out.println("5.Exit the admin interface.");
                System.out.println("Enter your choice:");
                int choice=s.nextInt();
                switch(choice){
                    case 1:{
                        System.out.print("Enter MovieID:");
                        int MovieID=s.nextInt();
                        s.nextLine();
                        System.out.print("Enter Movie name:");
                        String MovieName=s.nextLine();
                        System.out.print("Enter movie date:");
                        String MovieDate=s.nextLine();
                        System.out.print("Enter available seats:");
                        int MovieSeats=s.nextInt();
                        bs.addMovie(new Movie(MovieID,MovieName,MovieDate,MovieSeats));
                        break;
                    }
                     case 2:{
                        bs.viewMovie();
                        break;
                    }
                    case 3: {
                        System.out.println("Enter movie ID");
                        int mid=s.nextInt();
                        bs.countAvailable(mid);
                        break;  
                    }
                    case 4: {
                        bs.customer_details();
                        break;
                    }
                    case 5: {
                        break;
                    }
                    default :{
                        System.out.println("Invalid chocie");
                        break;
                    }        
                }
                if (choice == 5)
                        break;
                    }
                    break;        
            }

            case 2:{
                while(true){
                System.out.println("CUSTOMER MENU");
                System.out.println("1.View all available movies.");
                System.out.println("2.Book a ticket for a movie."); 
                System.out.println("3.Cancel a booked ticket."); 
                System.out.println("4.Search for a movie using the Movie ID."); 
                System.out.println("5.Display the total number of available seats for specific movie."); 
                System.out.println("6.View Bookings");
                System.out.println("7.Exit the customer interface.");
                System.out.println("Enter your choice: ");
                int choice=s.nextInt();
                switch(choice){
                    case 1: {
                        bs.viewMovie();
                        break;
                    }
                    case 2: {
                        bs.viewMovie();

                        System.out.print("Enter Customer ID : ");
                        int id = s.nextInt();
                        s.nextLine();
                        System.out.print("Enter Customer Name : ");
                        String name = s.nextLine();
                        System.out.print("Enter Phone Number : ");
                        String phone = s.nextLine();
                        if (phone.length() != 10) {
                                System.out.println("Invalid Phone Number.");
                                break;
                                }
                        Customer customer = new Customer(id, name, phone);
                        bs.addCustomer(customer);
                        System.out.print("Enter MovieID: ");
                        int mid=s.nextInt();
                        s.nextLine();
                        System.out.print("Enter date: ");
                        String mdate=s.nextLine();
                        System.out.print("Enter number of seats: ");
                        int mseats=s.nextInt();
                        bs.bookTicket(customer,mid,mdate,mseats);
                        break;
                    }
                    case 3: {
                        System.out.print("Enter movieID to cancel the booking: ");
                        int mid=s.nextInt();
                        System.out.print("Enter the seats: ");
                        int seats=s.nextInt();
                        bs.cancelBooking(mid,seats);
                        break;
                    }
                    case 4: {
                        System.out.println("Enter movie id to search: ");
                        int mid=s.nextInt();
                        bs.searchMovie(mid);
                        break;
                    }
                    case 5: {
                        System.out.println("Enter movie ID");
                        int mid=s.nextInt();
                        bs.countAvailable(mid);
                        break;
                    }
                    case 6: {
                        System.out.println("Enter customer id");
                        int id=s.nextInt();
                        bs.viewBooking(id);
                        break;
                    }
                    case 7: {
                        break;
                    }
                    default: {
                        System.out.println("Invalid choice");
                        break;
                    }               
                }
                if(choice==7){
                        break;
                    }             
            }
            break;
            }

            case 3:{
                while(true){
                System.out.println("TICKET COUNTER STAFF MENU");
                System.out.println("1.View all available movies.");
                System.out.println("2.Book a ticket for a movie."); 
                System.out.println("3.Cancel a booked ticket."); 
                System.out.println("4.Exit ticket counter staff interface");
                System.out.println("Enter your choice");
                int choice=s.nextInt();
                switch(choice){
                    case 1: {
                        bs.viewMovie();
                        break;
                    }
                    case 2:{
                         bs.viewMovie();

                        System.out.print("Enter Customer ID : ");
                        int id = s.nextInt();
                        s.nextLine();
                        System.out.print("Enter Customer Name : ");
                        String name = s.nextLine();
                        System.out.print("Enter Phone Number : ");
                        String phone = s.nextLine();
                        if (phone.length() != 10) {
                                System.out.println("Invalid Phone Number.");
                                break;
                                }
                        Customer customer = new Customer(id, name, phone);
                        bs.addCustomer(customer);
                        System.out.print("Enter MovieID: ");
                        int mid=s.nextInt();
                        s.nextLine();
                        System.out.print("Enter date: ");
                        String mdate=s.nextLine();
                        System.out.print("Enter number of seats: ");
                        int mseats=s.nextInt();
                        bs.bookTicket(customer,mid,mdate,mseats);
                        break;
                    }
                    case 3:{
                        System.out.print("Enter movieID to cancel the booking: ");
                        int mid=s.nextInt();
                        System.out.print("Enter the seats: ");
                        int seats=s.nextInt();
                        bs.cancelBooking(mid,seats);
                        break;
                    }
                    case 4: {
                        break;
                    }
                    default: {
                        System.out.println("Invalid choice");
                        break;
                    }  
                    }
                    if(choice==4){
                        break;
                    }                    
                }
                break;
                }

            case 4:
                {
                    System.exit(0);
                }

            default: {
                System.out.println("Invalid role");
                break;
            }
            }

        }       
    }
}
