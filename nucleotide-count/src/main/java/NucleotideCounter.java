import java.util.HashMap;
import java.util.Map;

class NucleotideCounter {

  private static final Map<Character, Integer> NUCLEOTIDES =
      Map.of(
          'A', 0,
          'C', 0,
          'G', 0,
          'T', 0);
  private final Map<Character, Integer> nucleotidesCounts;

  NucleotideCounter(String sequence) {
    Map<Character, Integer> nucleotideMap = new HashMap<>(NUCLEOTIDES);
    for (Character nucleotide : sequence.toCharArray()) {
      if (!NUCLEOTIDES.containsKey(nucleotide)) {
        throw new IllegalArgumentException("Character is not a Nucleotide");
      }
      nucleotideMap.put(nucleotide, nucleotideMap.get(nucleotide) + 1);
    }
    this.nucleotidesCounts = Map.copyOf(nucleotideMap);
  }

  Map<Character, Integer> nucleotideCounts() {
    return nucleotidesCounts;
  }
}
