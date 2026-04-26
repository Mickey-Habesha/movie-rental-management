public class Main{
    public static void main(String[]args){

        Movie movie1 = new Movie("Avator","Jane");
        Movie movie2 = new Movie("Bat man","Jack");

        movie1.uniqueId="m-0001";
        movie2.uniqueId="m-0002";
        movie1.rented();
        movie1.displayStatus();
        movie2.displayStatus();

    }
}
