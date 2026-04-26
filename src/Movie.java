class Movie extends Media{
    String Title;
    String Director;
    boolean isRented;

    Movie(String Title,String Director){
        this.Title=Title;
        this.Director=Director;
        this.isRented=false;
    }

    void rented(){

        isRented=true;
    }
    void returned(){
        isRented=false;
    }
    void displayStatus(){
        String status;
        if(isRented){
            status="Rented";
        }
        else{
            status="Available";
        }
        System.out.println("The title is "+ Title);
        System.out.println("The director is "+ Director);
        System.out.println("Status: "+ status);
        System.out.println();
    }
}