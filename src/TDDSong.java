import java.util.List;

public class TDDSong {

    public String cantar(List<String> animals) {
        if (animals == null || animals.isEmpty()) {
            return "";
        }

        StringBuilder song = new StringBuilder();
        String firstAnimal = animals.get(0);

        for (int i = 0; i < animals.size(); i++) {
            String current = animals.get(i);

            if (i == 0) {
                song.append("There was an old lady who swallowed a ").append(current).append(".\n");
            } else {
                song.append("There was an old lady who swallowed a ").append(current).append(";\n");

                if (i == 1) {
                    song.append("That wriggled and wiggled and tickled inside her.\n");
                } else {
                    song.append("How absurd to swallow a ").append(current).append(".\n");
                }

                for (int j = i; j > 0; j--) {
                    song.append("She swallowed the ").append(animals.get(j))
                            .append(" to catch the ").append(animals.get(j - 1)).append(";\n");
                }
            }

            song.append("I don't know why she swallowed a ").append(firstAnimal).append(" perhaps she'll die!\n");

            if (i < animals.size() - 1) {
                song.append("\n");
            }
        }

        return song.toString();
    }
}