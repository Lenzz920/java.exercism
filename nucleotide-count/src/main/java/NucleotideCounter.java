import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class NucleotideCounter {

  private final List<Character> characters = new ArrayList<>();

  NucleotideCounter(String sequence) {
    for (Character c : sequence.toCharArray()) {
      if (!(c == 'A' || c == 'C' || c == 'G' || c == 'T')) {
        throw new IllegalArgumentException("Character is not a Nucleotide");
      }
      characters.add(c);
    }
  }

  Map<Character, Integer> nucleotideCounts() {
    Map<Character, Integer> nucleotideMap =
        new HashMap<>(
            Map.of(
                'A', 0,
                'C', 0,
                'G', 0,
                'T', 0));

    characters.forEach(x -> nucleotideMap.put(x, nucleotideMap.get(x) + 1));

    return nucleotideMap;
  }
}
