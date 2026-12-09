import java.util.List;
import java.util.Set;
import java.util.HashSet;

class GottaSnatchEmAll {

    static Set<String> newCollection(List<String> cards) {
         Set<String> newCollection = new HashSet<>();
         newCollection.addAll(cards);
         return newCollection;
    }

    static boolean addCard(String card, Set<String> collection) {
          return collection.add(card);
    }

    static boolean canTrade(Set<String> myCollection, Set<String> theirCollection) {

        boolean theyHaveNewCard = !myCollection.containsAll(theirCollection);
        boolean iHaveNewCard = !theirCollection.containsAll(myCollection);

        return theyHaveNewCard && iHaveNewCard;
    }

    static Set<String> commonCards(List<Set<String>> collections) {
        
        Set<String> commonCards = new HashSet<>(collections.get(0));

        for(Set<String> cards : collections) {
            commonCards.retainAll(cards);
        }

        return commonCards;
    }

    static Set<String> allCards(List<Set<String>> collections) {
        
        Set<String> combinedCards = new HashSet<>();

        for(Set<String> cards : collections) {
            combinedCards.addAll(cards);
        }

        return combinedCards;
    }
}