import java.util.*;
import java.util.stream.Collectors;

public class RebuildGottaSnatchEmAllAgain {
  Set<String> collection = new HashSet<>();

  static Set<String> newCollection(List<String> cards) {
    return new HashSet<>(cards);
  }

  RebuildGottaSnatchEmAllAgain(Set<String> collection) {
    this.collection = Set.copyOf(collection);
  }

  public static Set<String> cards(List<String> cardList) {
    return new HashSet<>(cardList);
  }

  public static boolean addCard(String card, Set<String> collection) {
    return collection.add(card);
  }

  public static boolean canTrade(Set<String> myCollection, Set<String> otherCollection) {
    return (!myCollection.containsAll(otherCollection)
        && !otherCollection.containsAll(myCollection));
  }

  public static Set<String> commonCards(List<Set<String>> collections) {
    return collections.stream()
        .reduce((firstSet, nextSet) -> {
          Set<String> common = new HashSet<>(firstSet);
          common.retainAll(nextSet);
          return common;
        })
        .orElse(new HashSet<>());
  }

  public static Set<String> allCards(List<Set<String>> collections) {
    return collections.stream()
        .flatMap(Collection::stream)
            .collect(Collectors.toSet());
  }
}
