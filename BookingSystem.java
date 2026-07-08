import java.util.*;
class BookingSystem{
    private ArrayList<Movie> movie=new ArrayList<>();
    private ArrayList<Customer> cus=new ArrayList<>();

    void addMovie(Movie m){
        movie.add(m);
        System.out.println("Movie Added successfully");
    }

    void viewMovie(){
        if(movie.isEmpty()){
            System.out.println("No movies in System");
        }
        else{
            for(Movie m:movie){
                System.out.println(m.getMovieID());
                System.out.println(m.getMovieName());
                System.out.println(m.getMovieDate());
                System.out.println(m.getMovieSeats());
            }
        }
    }

    void bookTicket(Customer c, int MovieID, String MovieDate, int MovieSeats){
        for(Movie m : movie){
            if(MovieID == m.getMovieID() && MovieDate.equals(m.getMovieDate()) && m.getMovieSeats() >= MovieSeats){
                m.setMovieSeats(m.getMovieSeats() - MovieSeats);
                c.setMovieID(MovieID);
                c.setMovieDate(MovieDate);
                c.setMovieSeats(MovieSeats);
                System.out.println("Ticket Booked Successfully");
                System.out.println( c.getcus_id());
                System.out.println( c.getcus_name());
                System.out.println(c.getcus_phone());
                System.out.println( m.getMovieName());
                System.out.println(MovieSeats);
                return;
        }
    }
            System.out.println("Seats not available");
            
    }

    void cancelBooking(int MovieID, int MovieSeats){
        for(Movie m : movie){
            if(m.getMovieID() == MovieID){
                m.setMovieSeats(m.getMovieSeats() + MovieSeats);
                System.out.println("Canceled");
                return;
            }
        }
            System.out.println("Didn't Cancel");
        
    }

    void searchMovie(int MovieID){
            boolean found = false;
            for(Movie m : movie){
                if(m.getMovieID() == MovieID){
                    System.out.println("Movie is present " + m.getMovieName());
                    found = true;
                }
            }

            if(!found){
                System.out.println("Movie is Not There");
            }
    }

    void countAvailable(int movieId){
        
        for(Movie m:movie){
            if(movieId==m.getMovieID()){
                System.out.println(m.getMovieSeats());
                return;
            }
        }
        System.out.println("Movie not found");
        
    }

    void addCustomer(Customer c){
        cus.add(c);
        System.out.println("Customers added successfully");
    }

    void customer_details(){
        if(cus.isEmpty()){
        System.out.println("No customers registered.");
        return;
    }
    for(Customer c : cus){
        System.out.println(c.getcus_id());
        System.out.println(c.getcus_name());
        System.out.println(c.getcus_phone());
    }
    }

    void viewBooking(int cus_id){
    for(Customer c : cus){
        if(c.getcus_id() == cus_id){
            System.out.println("Customer ID    " + c.getcus_id());
            System.out.println("Customer Name  " + c.getcus_name());
            System.out.println("Phone Number   " + c.getcus_phone());
            System.out.println("Movie ID       " + c.getMovieID());
            System.out.println("Movie Date     " + c.getMovieDate());
            System.out.println("Seats Booked   " + c.getMovieSeats());
            return;
        }
    }
    System.out.println("Booking not found.");
}

}