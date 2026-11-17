package my.inputMenu;

import my.dao.ArtistDao;
import my.model.Artist;

import java.util.List;


public class ArtistMenuActions {
    public static ArtistDao artistDao = new ArtistDao();

    public static void filterArtistsByYear() {
        int year = InputHelpers.readPositiveInt("Enter artist year to filter:");
        List<Artist> artists = artistDao.getArtistsFormedAfter(year);
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public static void filterArtistsByType() {
        String type = InputHelpers.readArtistType();
        List<Artist> artists = artistDao.getArtistsByType(type);
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public static void deleteArtist(/*int id*/) {
        int id = InputHelpers.readPositiveInt("Enter artist ID to delete:");
        boolean deleted = artistDao.deleteArtist(id);
        IO.println(deleted ? "Artist and related albums deleted." : "No artist found with ID " + id + ".");
    }

    public static void editArtist(/*int id*/) {
        int id = InputHelpers.readPositiveInt("Enter artist ID to edit:");

        Artist artist = artistDao.getArtistById(id);
        if (artist == null) {
            IO.println("No artist found with ID: " + id);
            return;
        }
        String name = InputHelpers.readOptionalText("New name (leave blank to keep '" + artist.getName() + "'):");
        if (name != null) artist.setName(name);

        String type = InputHelpers.readOptionalText("New type, 'solo' or 'band' (leave blank to keep '" + artist.getType() + "'):");
        if (type != null) {
            type = type.toLowerCase();
            if (!type.equals("solo") && !type.equals("band")) {
                IO.println("Invalid type; update cancelled.");
                return;
            }
            artist.setType(type);
        }

        String formed = InputHelpers.readOptionalText("New formation year (leave blank to keep " + artist.getFormationYear() + "):");
        if (formed != null) {
            try {
                int y = Integer.parseInt(formed);
                if (y <= 0) {
                    IO.println("Formation year must be positive; update cancelled.");
                    return;
                }
                artist.setFormationYear(y);
            } catch (NumberFormatException e) {
                IO.println("Invalid formation year; update cancelled.");
                return;
            }
        }

        String dissolved = InputHelpers.readOptionalText("New dissolution year (leave blank to keep " + artist.getDissolutionYear() + ", or enter 'null' to clear it):");
        if (dissolved != null) {
            if (dissolved.equalsIgnoreCase("null")) artist.setDissolutionYear(null);
            else {
                try {
                    artist.setDissolutionYear(Integer.parseInt(dissolved));
                } catch (NumberFormatException e) {
                    IO.println("Invalid dissolution year; update cancelled.");
                    return;
                }
            }
        }
        //
        if (artist.getDissolutionYear() != null && artist.getDissolutionYear() < artist.getFormationYear()) {
            IO.println("Dissolution year cannot be earlier than formation year.");
            return;
        }
        //
        String site = InputHelpers.readOptionalText("New official website (leave blank to keep it, or enter 'null' to remove it):");
        if (site != null) artist.setOfficialSite(site.equalsIgnoreCase("null") ? null : site);

        IO.println(artistDao.updateArtist(id, artist) ? "Artist updated." : "Artist was not updated.");
    }

    public static void showArtistById(/*int id*/) {
        int id = InputHelpers.readPositiveInt("Enter artist ID:");
        Artist artist = artistDao.getArtistById(id);
        IO.println(artist != null ? artist : "No artist with ID.");
    }

    public static void showAllArtists() {
        List<Artist> artists = artistDao.getAllArtists();
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(IO::println);
    }

    public static void addArtist() {
        Artist artist = new Artist();

        artist.setName(InputHelpers.readRequiredText("Enter artist name:"));
        artist.setType(InputHelpers.readArtistType());
        artist.setFormationYear(InputHelpers.readPositiveInt("Enter formation year:"));

        String dissolutionInput = InputHelpers.readOptionalText("Enter dissolution year, or enter 'null' if the artist is still active:");
        if (dissolutionInput == null || dissolutionInput.isBlank() || dissolutionInput.equalsIgnoreCase("null")) {
            artist.setDissolutionYear(null);
        } else {
            //
            int dissolutionYear;
            try {
                dissolutionYear = Integer.parseInt(dissolutionInput);
            } catch (NumberFormatException e) {
                IO.println("Invalid dissolution year; artist was not added.");
                return;
            }
            //
            if (dissolutionYear < artist.getFormationYear()) {
                IO.println("Dissolution year cannot be earlier than formation year.");
                return;
            }
            artist.setDissolutionYear(dissolutionYear);
        }

        artist.setOfficialSite(InputHelpers.readOptionalText("Enter official website, or leave blank if there is none:"));

        IO.println(artistDao.insertArtist(artist) ? "Artist added." : "Artist could not be added.");
    }
}