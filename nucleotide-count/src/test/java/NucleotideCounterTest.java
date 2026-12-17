import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NucleotideCounterTest {

  @Test
  @DisplayName("empty strand")
  public void emptyStrand() {
    NucleotideCounter counter = new NucleotideCounter("");

    assertThat(counter.nucleotideCounts())
        .containsExactlyInAnyOrderEntriesOf(Map.of('A', 0, 'C', 0, 'G', 0, 'T', 0));
  }

  @Test
  @DisplayName("can count one nucleotide in single-character input")
  public void canCountOneNucleotideInSingleCharacterInput() {
    NucleotideCounter counter = new NucleotideCounter("G");

    assertThat(counter.nucleotideCounts())
        .containsExactlyInAnyOrderEntriesOf(Map.of('A', 0, 'C', 0, 'G', 1, 'T', 0));
  }

  @Test
  @DisplayName("strand with repeated nucleotide")
  public void strandWithRepeatedNucleotide() {
    NucleotideCounter counter = new NucleotideCounter("GGGGGGG");

    assertThat(counter.nucleotideCounts())
        .containsExactlyInAnyOrderEntriesOf(Map.of('A', 0, 'C', 0, 'G', 7, 'T', 0));
  }

  @Test
  @DisplayName("strand with multiple nucleotides")
  public void strandWithMultipleNucleotides() {
    NucleotideCounter counter =
        new NucleotideCounter(
            "AGCTTTTCATTCTGACTGCAACGGGCAATATGTCTCTGTGTGGATTAAAAAAAGAGTGTCTGATAGCAGC");

    assertThat(counter.nucleotideCounts())
        .containsExactlyInAnyOrderEntriesOf(Map.of('A', 20, 'C', 12, 'G', 17, 'T', 21));
  }

  @Test
  @DisplayName("strand with invalid nucleotides")
  public void strandWithInvalidNucleotides() {
    assertThatThrownBy(() -> new NucleotideCounter("AGXXACT"))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("lowercase character a throws")
  public void strandWithLowercaseA() {
    assertThatThrownBy(() -> new NucleotideCounter("GCAaT"))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  @DisplayName("space in the input throws an error")
  public void strandWithSpaceInInput() {
    assertThatThrownBy(() -> new NucleotideCounter("GCA TCA"))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
