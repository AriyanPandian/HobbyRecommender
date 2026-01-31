import java.util.Scanner;

public class HobbyRecommender {
    
    // Questions
    public static final String WELCOME_MESSAGE = "Welcome to the Hobby Recommender!";
    public static final String INITIAL = "Are you interested in finding a new hobby?";
    public static final String INDOOR = "Do you prefer indoor hobbies?";
    public static final String ART = "Do you enjoy artistic activities?";
    public static final String TECHNICAL = "Do you like technical hobbies?";
    public static final String SOCIAL = "Do you prefer social activities?";
    public static final String PHYSICAL = "Do you like physical exercise?";
    public static final String NATURE = "Do you enjoy being close to nature?";
    public static final String THRILLING = "Do you enjoy thrilling activities?";
    public static final String SPORTS = "Do you enjoy team sports?";
    public static final String TRAINING = "Do you like strength training?";
    public static final String GYM = "Do you enjoy the gym environment?";
    public static final String WATER = "Do you enjoy water based activities?";
    public static final String GOODBYE_MESSAGE = "Thank you for using" +
            " the Hobby Recommender!";

    // Hobby recommendations
    public static final String HOBBY_ONE = "Painting";
    public static final String HOBBY_TWO = "Programming";
    public static final String HOBBY_THREE = "Board Games";
    public static final String HOBBY_FOUR = "Cooking";
    public static final String HOBBY_FIVE = "Football";
    public static final String HOBBY_SIX = "Cycling";
    public static final String HOBBY_SEVEN = "Weightlifting";
    public static final String HOBBY_EIGHT = "Jogging";
    public static final String HOBBY_NINE = "Fishing";
    public static final String HOBBY_TEN = "Wildlife Photography";
    public static final String HOBBY_ELEVEN = "Go-karting";
    public static final String HOBBY_TWELVE = "Kite Flying";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(WELCOME_MESSAGE);
        System.out.println();
        
        System.out.println(INITIAL);
        String initialResponse = getYesNoResponse(scanner);
        
        if (!initialResponse.equalsIgnoreCase("yes")) {
            System.out.println(GOODBYE_MESSAGE);
            scanner.close();
            return;
        }
        
        System.out.println(INDOOR);
        boolean prefersIndoor = getYesNoAnswer(scanner);
        
        String recommendedHobby;
        
        if (prefersIndoor) {
            System.out.println(ART);
            boolean enjoysArt = getYesNoAnswer(scanner);
            
            if (enjoysArt) {
                recommendedHobby = HOBBY_ONE; // Painting
            } else {
                System.out.println(TECHNICAL);
                boolean likesTechnical = getYesNoAnswer(scanner);
                
                if (likesTechnical) {
                    recommendedHobby = HOBBY_TWO; // Programming
                } else {
                    System.out.println(SOCIAL);
                    boolean prefersSocial = getYesNoAnswer(scanner);
                    
                    if (prefersSocial) {
                        recommendedHobby = HOBBY_THREE; // Board Games
                    } else {
                        recommendedHobby = HOBBY_FOUR; // Cooking
                    }
                }
            }
        } else {
            System.out.println(PHYSICAL);
            boolean likesPhysical = getYesNoAnswer(scanner);
            
            if (likesPhysical) {
                System.out.println(SPORTS);
                boolean enjoysSports = getYesNoAnswer(scanner);
                
                if (enjoysSports) {
                    recommendedHobby = HOBBY_FIVE; // Football
                } else {
                    System.out.println(TRAINING);
                    boolean likesTraining = getYesNoAnswer(scanner);
                    
                    if (likesTraining) {
                        System.out.println(GYM);
                        boolean enjoysGym = getYesNoAnswer(scanner);
                        
                        if (enjoysGym) {
                            recommendedHobby = HOBBY_SEVEN; // Weightlifting
                        } else {
                            recommendedHobby = HOBBY_SIX; // Cycling
                        }
                    } else {
                        recommendedHobby = HOBBY_EIGHT; // Jogging
                    }
                }
            } else {
                System.out.println(NATURE);
                boolean enjoysNature = getYesNoAnswer(scanner);
                
                if (enjoysNature) {
                    System.out.println(WATER);
                    boolean enjoysWater = getYesNoAnswer(scanner);
                    
                    if (enjoysWater) {
                        recommendedHobby = HOBBY_NINE; // Fishing
                    } else {
                        recommendedHobby = HOBBY_TEN; // Wildlife Photography
                    }
                } else {
                    System.out.println(THRILLING);
                    boolean enjoysThrilling = getYesNoAnswer(scanner);
                    
                    if (enjoysThrilling) {
                        recommendedHobby = HOBBY_ELEVEN; // Go-karting
                    } else {
                        recommendedHobby = HOBBY_TWELVE; // Kite Flying
                    }
                }
            }
        }
        
        System.out.println();
        System.out.println("Based on your answers, I recommend: " + recommendedHobby);
        System.out.println(GOODBYE_MESSAGE);
        
        scanner.close();
    }
    
    private static String getYesNoResponse(Scanner scanner) {
        String response;
        do {
            if (scanner.hasNextLine()) {
                response = scanner.nextLine().trim();
            } else {
                response = "";
            }
            if (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no")) {
                System.out.println("Please enter 'yes' or 'no':");
            }
        } while (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no"));
        return response;
    }
    
    private static boolean getYesNoAnswer(Scanner scanner) {
        String response = getYesNoResponse(scanner);
        return response.equalsIgnoreCase("yes");
    }
}
