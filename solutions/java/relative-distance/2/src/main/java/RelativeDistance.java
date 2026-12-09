import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

class RelativeDistance {

    private final Map<String, List<String>> twoWayConnection = new HashMap<>();


    RelativeDistance(Map<String, List<String>>  familyTree) {
        for (Map.Entry<String, List<String>> entry : familyTree.entrySet()) {
            String parent = entry.getKey();
            for (String children : entry.getValue()) {
                twoWayConnection.computeIfAbsent(parent, k -> new ArrayList<>()).add(children);
                twoWayConnection.computeIfAbsent(children, k -> new ArrayList<>()).add(parent);
            }
            List<String> children = entry.getValue();
            for (int i = 0; i < children.size(); i++) {
                for (int j = i + 1; j < children.size(); j++) {
                    String firstSibling = children.get(i);
                    String secondSibling = children.get(j);
                    twoWayConnection.get(firstSibling).add(secondSibling);
                    twoWayConnection.get(secondSibling).add(firstSibling);
                }
            }
        }
    }



    int degreeOfSeparation(String personA, String personB) {
        Map<String, Integer> distanceFromA = new HashMap<>();
        List<String> queue = new ArrayList<>();
        distanceFromA.put(personA, 0);
        queue.add(personA);
        System.out.println(twoWayConnection.get(personA));
        System.out.println(twoWayConnection.get(personB));
        while (!queue.isEmpty()) {
            String curentPerson = queue.remove(0);
            System.out.println(curentPerson);
            if (curentPerson.equals(personB)) {
                return distanceFromA.getOrDefault(curentPerson, 0);
            }
            System.out.println(twoWayConnection);
            System.out.println(twoWayConnection.get(curentPerson));
            for (String child : twoWayConnection.get(curentPerson)) {
                System.out.println("child " + distanceFromA.containsKey(child));
                if (!distanceFromA.containsKey(child)) {
                    System.out.println(distanceFromA);
                    distanceFromA.put(child, distanceFromA.get(curentPerson) + 1);
                    System.out.println(distanceFromA);
                    queue.add(child);
                }
            }
            System.out.println("====================");
        }

        return -1;
    }
}


//public class Main {
//    public static void main(String[] args) {
//
//        Map<String, List<String>> familyTree = new HashMap<>() {
//            {
//                put("Dalia", List.of("Olga", "Yassin"));
//            }
//        };
//
//        RelativeDistance rd = new RelativeDistance(familyTree);
//        System.out.println(rd.degreeOfSeparation("Olga", "Yassin"));
//        assertThat(rd.degreeOfSeparation("Olga", "Yassin")).isEqualTo(1);

//            Map<String, List<String>> familyTree = new HashMap<>() {
//                {
//                    put("Aiko", List.of("Bao", "Carlos"));
//                    put("Bao", List.of("Dalia", "Elias"));
//                    put("Carlos", List.of("Fatima", "Gustavo"));
//                    put("Dalia", List.of("Hassan", "Isla"));
//                    put("Elias", List.of("Javier"));
//                    put("Fatima", List.of("Khadija", "Liam"));
//                    put("Gustavo", List.of("Mina"));
//                    put("Hassan", List.of("Noah", "Olga"));
//                    put("Isla", List.of("Pedro"));
//                    put("Javier", List.of("Quynh", "Ravi"));
//                    put("Khadija", List.of("Sofia"));
//                    put("Liam", List.of("Tariq", "Uma"));
//                    put("Mina", List.of("Viktor", "Wang"));
//                    put("Noah", List.of("Xiomara"));
//                    put("Olga", List.of("Yuki"));
//                    put("Pedro", List.of("Zane", "Aditi"));
//                    put("Quynh", List.of("Boris"));
//                    put("Ravi", List.of("Celine"));
//                    put("Sofia", List.of("Diego", "Elif"));
//                    put("Tariq", List.of("Farah"));
//                    put("Uma", List.of("Giorgio"));
//                    put("Viktor", List.of("Hana", "Ian"));
//                    put("Wang", List.of("Jing"));
//                    put("Xiomara", List.of("Kaito"));
//                    put("Yuki", List.of("Leila"));
//                    put("Zane", List.of("Mateo"));
//                    put("Aditi", List.of("Nia"));
//                    put("Boris", List.of("Oscar"));
//                    put("Celine", List.of("Priya"));
//                    put("Diego", List.of("Qi"));
//                    put("Elif", List.of("Rami"));
//                    put("Farah", List.of("Sven"));
//                    put("Giorgio", List.of("Tomoko"));
//                    put("Hana", List.of("Umar"));
//                    put("Ian", List.of("Vera"));
//                    put("Jing", List.of("Wyatt"));
//                    put("Kaito", List.of("Xia"));
//                    put("Leila", List.of("Yassin"));
//                    put("Mateo", List.of("Zara"));
//                    put("Nia", List.of("Antonio"));
//                    put("Oscar", List.of("Bianca"));
//                    put("Priya", List.of("Cai"));
//                    put("Qi", List.of("Dimitri"));
//                    put("Rami", List.of("Ewa"));
//                    put("Sven", List.of("Fabio"));
//                    put("Tomoko", List.of("Gabriela"));
//                    put("Umar", List.of("Helena"));
//                    put("Vera", List.of("Igor"));
//                    put("Wyatt", List.of("Jun"));
//                    put("Xia", List.of("Kim"));
//                    put("Yassin", List.of("Lucia"));
//                    put("Zara", List.of("Mohammed"));
//                }
//            };
//
//            RelativeDistance rd = new RelativeDistance(familyTree);
//        System.out.println(rd.degreeOfSeparation("Dimitri", "Fabio"));
            //assertThat(rd.degreeOfSeparation("Dimitri", "Fabio")).isEqualTo(9);

//}
//}