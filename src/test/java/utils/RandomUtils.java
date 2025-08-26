package utils;

import com.github.javafaker.Faker;

public class RandomUtils {

    public static Faker faker = new Faker();

    public static String getFirstName(){
        return faker.name().firstName();
    }

    public static String getLastName(){
        return faker.name().lastName();
    }

    public static String getEmail(){
        return faker.internet().emailAddress();
    }

    public static String getGender() {
        String[] genders = {"Male", "Female", "Other"};
        return faker.options().option(genders);
    }

    public static String getNumber(){
        return faker.number().digits(10);
    }

    public static String getSubjects() {
        String[] subjects = {
                "Maths","Accounting","Arts","Social Studies","Physics","Chemistry",
                "Computer Science","Commerce","Economics","Civics","English","Hindi","Biology","History"};
//        List<String> list = new ArrayList<>(Arrays.asList(subjects));
//        Collections.shuffle(list);
//        int count = new Random().nextInt(subjects.length + 1);
//        return String.join(", ", list.subList(0, count));
        return faker.options().option(subjects);
    }

    public static String getHobbies() {
        String[] hobbies = {"Sports", "Reading", "Music"};
//        List<String> list = new ArrayList<>(Arrays.asList(hobbies));
//        Collections.shuffle(list);
//        int count = new Random().nextInt(hobbies.length + 1);
//        return String.join(", ", list.subList(0, count));
        return faker.options().option(hobbies);
    }

    public static String getPicture(){
        String[] pictures = {
                "cyberpunk_1.jpeg",
                "cyberpunk_2.jpeg",
                "cyberpunk_3.jpeg",
                "cyberpunk_4.jpeg"};
        return faker.options().option(pictures);
    }

    public static String getAddress(){
        return faker.address().streetAddress();
    }

    public static String getState(){
        String[] state = {"NCR", "Uttar Pradesh", "Haryana", "Rajasthan"};
        return faker.options().option(state);
    }

    public static String getCity(String state) {
        return switch (state) {
            case "NCR" -> faker.options().option("Delhi", "Gurgaon", "Noida");
            case "Uttar Pradesh" -> faker.options().option("Agra", "Lucknow", "Merrut");
            case "Haryana" -> faker.options().option("Karnal", "Panipat");
            case "Rajasthan" -> faker.options().option("Jaipur", "Jaiselmer");
            default -> throw new IllegalArgumentException("Unknown state: " + state);
        };

    }

}