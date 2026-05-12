import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TDDSongTest {

    private TDDSong song;

    @BeforeEach
    void setUp() {
        song = new TDDSong();
    }

    @Test
    void test1_ListaVacia() {
        assertEquals("", song.cantar(new ArrayList<>()));
    }

    @Test
    void test2_ListaFly() {
        String expected = "There was an old lady who swallowed a fly.\n" +
                "I don't know why she swallowed a fly perhaps she'll die!\n";
        assertEquals(expected, song.cantar(Arrays.asList("fly")));
    }

    @Test
    void test3_ListaSpider() {
        String expected = "There was an old lady who swallowed a spider.\n" +
                "I don't know why she swallowed a spider perhaps she'll die!\n";
        assertEquals(expected, song.cantar(Arrays.asList("spider")));
    }

    @Test
    void test4_ListaFlySpider() {
        String expected = "There was an old lady who swallowed a fly.\n" +
                "I don't know why she swallowed a fly perhaps she'll die!\n" +
                "\n" +
                "There was an old lady who swallowed a spider;\n" +
                "That wriggled and wiggled and tickled inside her.\n" +
                "She swallowed the spider to catch the fly;\n" +
                "I don't know why she swallowed a fly perhaps she'll die!\n";
        assertEquals(expected, song.cantar(Arrays.asList("fly", "spider")));
    }

    @Test
    void test5_ListaSpiderFly() {
        String expected = "There was an old lady who swallowed a spider.\n" +
                "I don't know why she swallowed a spider perhaps she'll die!\n" +
                "\n" +
                "There was an old lady who swallowed a fly;\n" +
                "That wriggled and wiggled and tickled inside her.\n" +
                "She swallowed the fly to catch the spider;\n" +
                "I don't know why she swallowed a spider perhaps she'll die!\n";
        assertEquals(expected, song.cantar(Arrays.asList("spider", "fly")));
    }

    @Test
    void test6_ListaFlySpiderBird() {
        String expected = "There was an old lady who swallowed a fly.\n" +
                "I don't know why she swallowed a fly perhaps she'll die!\n" +
                "\n" +
                "There was an old lady who swallowed a spider;\n" +
                "That wriggled and wiggled and tickled inside her.\n" +
                "She swallowed the spider to catch the fly;\n" +
                "I don't know why she swallowed a fly perhaps she'll die!\n" +
                "\n" +
                "There was an old lady who swallowed a bird;\n" +
                "How absurd to swallow a bird.\n" +
                "She swallowed the bird to catch the spider;\n" +
                "She swallowed the spider to catch the fly;\n" +
                "I don't know why she swallowed a fly perhaps she'll die!\n";
        assertEquals(expected, song.cantar(Arrays.asList("fly", "spider", "bird")));
    }

    @Test
    void test7_ListaBirdFlySpider() {
        String expected = "There was an old lady who swallowed a bird.\n" +
                "I don't know why she swallowed a bird perhaps she'll die!\n" +
                "\n" +
                "There was an old lady who swallowed a fly;\n" +
                "That wriggled and wiggled and tickled inside her.\n" +
                "She swallowed the fly to catch the bird;\n" +
                "I don't know why she swallowed a bird perhaps she'll die!\n" +
                "\n" +
                "There was an old lady who swallowed a spider;\n" +
                "How absurd to swallow a spider.\n" +
                "She swallowed the spider to catch the fly;\n" +
                "She swallowed the fly to catch the bird;\n" +
                "I don't know why she swallowed a bird perhaps she'll die!\n";
        assertEquals(expected, song.cantar(Arrays.asList("bird", "fly", "spider")));
    }
}