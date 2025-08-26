package utils;

import java.util.*;

public class SelectMultipleHobbiesAndSubjectsUtils {

    public static String getMultiplySubjects() {
        String[] subjects = {
                "Maths","Accounting","Arts","Social Studies","Physics","Chemistry",
                "Computer Science","Commerce","Economics","Civics","English","Hindi","Biology","History"};
        List<String> list = new ArrayList<>(Arrays.asList(subjects));
        Collections.shuffle(list);
        int count = new Random().nextInt(subjects.length + 1);
        return String.join(", ", list.subList(0, count));
    }

    public static String getMultiplyHobbies() {
        String[] hobbies = {"Sports", "Reading", "Music"};
        List<String> list = new ArrayList<>(Arrays.asList(hobbies));
        Collections.shuffle(list);
        int count = new Random().nextInt(hobbies.length + 1);
        return String.join(", ", list.subList(0, count));

    }
}
