class Movie{
    private int MovieID;
    private String MovieName;
    private String MovieDate;
    private int MovieSeats;
    Movie(int MovieID,String MovieName,String MovieDate,int MovieSeats){
        this.MovieID=MovieID;
        this.MovieName=MovieName;
        this.MovieDate=MovieDate;
        this.MovieSeats=MovieSeats;
    }

    public void setMovieID(int MovieID){
        this.MovieID=MovieID;
    }
    public void setMovieName(String MovieName){
        this.MovieName=MovieName;
    }
    public void setMovieDate(String MovieDate){
        this.MovieDate=MovieDate;
    }
    public void setMovieSeats(int MovieSeats){
        this.MovieSeats=MovieSeats;
    }

    public int getMovieID(){
        return MovieID;
    }
     public String getMovieName(){
        return MovieName;
    }
     public String getMovieDate(){
        return MovieDate;
    }
     public int getMovieSeats(){
        return MovieSeats;
    }

}