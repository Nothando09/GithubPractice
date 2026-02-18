public class MovieRatingChallenge {
    

    public static String getMovieRating(int score){

        if(score < 1 || score > 100){
            System.out.println("Invalid rating");
            return "?";
        }

            int category = score /10 ;
            

            switch(category){

                case 10:
                System.out.println("Masterpiece");
                return "masterpiece";

                case 8:
                System.out.println("Excellent");
                return "Excellent";

            }
            return "Not implemented yet";
       
    }

    public static void main(String[] args){

        System.out.println("Movie rating system");
        System.out.println("======");


        //Testing different score ranges
        testRating(95);
        testRating(85);

        
    }

    public static void testRating(int score){
         String result =getMovieRating(score);
         System.out.println("score" + score + ":" + result);
    }
}
