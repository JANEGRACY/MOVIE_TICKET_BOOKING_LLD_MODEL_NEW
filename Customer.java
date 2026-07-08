class Customer{
    private int cus_id;
    private String cus_name;
    private String cus_phone;
    private int MovieID;
    private String MovieDate;
    private int MovieSeats;
    Customer(int id,String name,String phone){
        cus_id=id;
        cus_name=name;
        cus_phone=phone;
    }

    public void setcus_id(int id){
        this.cus_id=id;
    }
    public void setcus_name(String name){
        this.cus_name=name;
    }
    public void setcus_phone(String phone){
        this.cus_phone=phone;
    }

    public void setMovieID(int MovieID){
        this.MovieID=MovieID;
    }
    public void setMovieDate(String MovieDate){
        this.MovieDate=MovieDate;
    }
    public void setMovieSeats(int MovieSeats){
        this.MovieSeats=MovieSeats;
    }

    public int getcus_id(){
        return cus_id;
    }
    public String getcus_name(){
        return cus_name;
    }
    public String getcus_phone(){
        return cus_phone;
    }
    public int getMovieID(){
        return MovieID;
    }
    public String getMovieDate(){
        return MovieDate;
    }
    public int getMovieSeats(){
        return MovieSeats;
    }

}