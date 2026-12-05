import java.util.HashSet;
import java.util.List;
import java.util.Set;

class RebuildGottaSnatchEmAll {

  Set<String> collection = new HashSet<>();

  RebuildGottaSnatchEmAll(Set<String> collection) {
    this.collection = Set.copyOf(collection);
  }

  static Set<String> newCollection(List<String> cards) {
    return new HashSet<>(Set.copyOf(cards));
  }

  public static void addCard(String card, Set<String> collection) {
    collection.add(card);
  }

  public static boolean canTrade(Set<String> myCollection, Set<String> friendsCollection) {
    return (!myCollection.containsAll(friendsCollection)
        && !friendsCollection.containsAll(myCollection));
  }

  public static Set<String> commonCards(List<Set<String>> listWithSets) {
    Set<String> cards = new HashSet<>(listWithSets.getFirst());

    for (Set<String> commonSet : listWithSets) {
      cards.retainAll(listWithSets);
    }

    return cards;
  }

  public static Set<String> allCards (List<Set<String>> collection) {
      Set<String> cards = new HashSet<>(collection.getFirst());

      for(Set<String> tempCollection : collection) {
          cards.addAll(tempCollection);
      }

      return cards;
  }
}
