package my.input_menu;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Artist;

import java.util.List;


public class ArtistMenuActions {
    //public static ArtistDao artistDao = new ArtistDao();
//
    private final ArtistDao artistDao;
    private final InputHelpers inputHelpers;

    public ArtistMenuActions(ArtistDao artistDao,
                             InputHelpers inputHelpers) {
        this.artistDao = artistDao;
        this.inputHelpers = inputHelpers;
    }

    //

    public /*static*/ void filterArtistsByYear() {
        int year = inputHelpers.readPositiveInt("Enter artist year to filter:");
        //
        List<Artist> artists = artistDao.getArtistsFormedAfter(year);
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public /*static*/ void filterArtistsByType() {
        String type = inputHelpers.readArtistType();
        //
        List<Artist> artists = artistDao.getArtistsByType(type);
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public /*static*/ void deleteArtist() {
        int id = inputHelpers.readPositiveInt("Enter artist ID to delete:");
        boolean deleted = artistDao.deleteArtist(id);
        System.out.println(deleted ? "Artist and related albums deleted." : "No artist found with ID " + id + ".");
    }

    public /*static*/ void editArtist() {
        int id = inputHelpers.readPositiveInt("Enter artist ID to edit:");

        Artist artist = artistDao.getArtistById(id);
        if (artist == null) {
            System.out.println("No artist found with ID: " + id);
            return;
        }
        String name = inputHelpers.readOptionalText("New name (leave blank to keep '" + artist.getName() + "'):");
        if (name != null) artist.setName(name);

        String type = inputHelpers.readOptionalText("New type, 'solo' or 'band' (leave blank to keep '" + artist.getType() + "'):");
        if (type != null) {
            type = type.toLowerCase();
            if (!type.equals("solo") && !type.equals("band")) {
                System.out.println("Invalid type; update cancelled.");
                return;
            }
            artist.setType(type);
        }

        String formed = inputHelpers.readOptionalText("New formation year (leave blank to keep " + artist.getFormationYear() + "):");
        if (formed != null) {
            try {
                int y = Integer.parseInt(formed);
                if (y <= 0) {
                    System.out.println("Formation year must be positive; update cancelled.");
                    return;
                }
                artist.setFormationYear(y);
            } catch (NumberFormatException e) {
                System.out.println("Invalid formation year; update cancelled.");
                return;
            }
        }

        String dissolved = inputHelpers.readOptionalText("New dissolution year (leave blank to keep " + artist.getDissolutionYear() + ", or enter 'null' to clear it):");
        if (dissolved != null) {
            if (dissolved.equalsIgnoreCase("null")) artist.setDissolutionYear(null);
            else {
                try {
                    artist.setDissolutionYear(Integer.parseInt(dissolved));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid dissolution year; update cancelled.");
                    return;
                }
            }
        }
        //
        if (artist.getDissolutionYear() != null && artist.getDissolutionYear() < artist.getFormationYear()) {
            System.out.println("Dissolution year cannot be earlier than formation year.");
            return;
        }
        //
        String site = inputHelpers.readOptionalText("New official website (leave blank to keep it, or enter 'null' to remove it):");
        if (site != null) artist.setOfficialSite(site.equalsIgnoreCase("null") ? null : site);

        System.out.println(artistDao.updateArtist(id, artist) ? "Artist updated." : "Artist was not updated.");
    }

    public /*static*/ void showArtistById(/*int id*/) {
        int id = inputHelpers.readPositiveInt("Enter artist ID:");
        Artist artist = artistDao.getArtistById(id);
        System.out.println(artist != null ? artist : "No artist with ID.");
    }

    public void showAllArtists() {
        List<Artist> artists = artistDao.getAllArtists();
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public /*static*/ void addArtist() {
        Artist artist = new Artist();

        artist.setName(inputHelpers.readRequiredText("Enter artist name:"));
        artist.setType(inputHelpers.readArtistType());
        artist.setFormationYear(inputHelpers.readPositiveInt("Enter formation year:"));

        String dissolutionInput = inputHelpers.readOptionalText("Enter dissolution year, or enter 'null' if the artist is still active:");
        if (dissolutionInput == null || dissolutionInput.isBlank() || dissolutionInput.equalsIgnoreCase("null")) {
            artist.setDissolutionYear(null);
        } else {
            //
            int dissolutionYear;
            try {
                dissolutionYear = Integer.parseInt(dissolutionInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid dissolution year; artist was not added.");
                return;
            }
            //
            if (dissolutionYear < artist.getFormationYear()) {
                System.out.println("Dissolution year cannot be earlier than formation year.");
                return;
            }
            artist.setDissolutionYear(dissolutionYear);
        }

        artist.setOfficialSite(inputHelpers.readOptionalText("Enter official website, or leave blank if there is none:"));

        System.out.println(artistDao.insertArtist(artist) ? "Artist added." : "Artist could not be added.");
    }
}