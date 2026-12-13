import java.util.*;

public class Gents {

    // People Names
    static String[] people = {
            "Agale", "Gogte", "Shikhare", "Gholap",
            "Giranje", "Phalke", "Javalkar",
            "Vaibhav Akhade", "Masal", "Pilane",
            "Nitin Patil", "Bhiungade",
            "Bhosale", "Rambhau Akhade"
    };

    // Places
    static String[] places = {
            "Lonavala", "Somatane", "Dehuroad Vikasnagar", "Ghotawade",
            "Chandkhed", "Hinjawadi", "Talegaon St", "Tungarli",
            "Ambavne", "Devle", "Vadgoan", "Karla",
            "Kamshet", "Pawananagar", "Talegoan Station",
            "Nane", "Wadeshwar", "Kanhe"
    };

    // Days for each place
    static String[] days = {
            "Monday", "Monday", "Monday", "Monday",
            "Tuesday", "Tuesday", "Tuesday", "Tuesday",
            "Tuesday", "Tuesday", "Wednesday",
            "Thursday", "Thursday", "Thursday",
            "Thursday", "Friday", "Sunday", "Sunday"
    };

    // Store assignments
    static ArrayList<String>[] assignedPlaces = new ArrayList[people.length];
    static ArrayList<String>[] assignedDays = new ArrayList[people.length];

    public static void main(String[] args) {

        Random random = new Random();

        // Initialize ArrayLists
        for (int i = 0; i < people.length; i++) {
            assignedPlaces[i] = new ArrayList<>();
            assignedDays[i] = new ArrayList<>();
        }

        // Convert place indexes into list
        ArrayList<Integer> placeIndexes = new ArrayList<>();

        for (int i = 0; i < places.length; i++) {
            placeIndexes.add(i);
        }

        // Shuffle places randomly
        Collections.shuffle(placeIndexes);

        // STEP 1 → Give one place to each person
        for (int i = 0; i < people.length; i++) {

            int placeIndex = placeIndexes.get(i);

            assignedPlaces[i].add(places[placeIndex]);
            assignedDays[i].add(days[placeIndex]);
        }

        // STEP 2 → Assign remaining places
        for (int i = people.length; i < places.length; i++) {

            int placeIndex = placeIndexes.get(i);

            // Randomly try people
            ArrayList<Integer> personIndexes = new ArrayList<>();

            for (int j = 0; j < people.length; j++) {
                personIndexes.add(j);
            }

            Collections.shuffle(personIndexes);

            for (int person : personIndexes) {

                // Max 2 places
                if (assignedPlaces[person].size() < 2) {

                    String newDay = days[placeIndex];

                    // Check same day already assigned or not
                    if (!assignedDays[person].contains(newDay)) {

                        assignedPlaces[person].add(places[placeIndex]);
                        assignedDays[person].add(newDay);
                        break;
                    }
                }
            }
        }

        // PRINT OUTPUT
        System.out.println("===== Assignment List =====\n");

        for (int i = 0; i < people.length; i++) {

            System.out.print(people[i] + " -> ");

            for (int j = 0; j < assignedPlaces[i].size(); j++) {

                System.out.print(
                        assignedPlaces[i].get(j)
                                + " (" + assignedDays[i].get(j) + ")"
                );

                if (j != assignedPlaces[i].size() - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println();
        }
    }
}