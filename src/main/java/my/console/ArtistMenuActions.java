package my.console;

import my.dao.ArtistDao;
import my.model.Artist;

import java.util.List;
import java.util.Optional;


public record ArtistMenuActions(ArtistDao artistDao, InputHelpers inputHelpers) {
    //
    public void manageArtists() {
        boolean managing = true;
        while (managing) {
            System.out.println("""
                    
                    Artist operations:
                    
                    1. Add artist
                    2. Show all artists
                    3. Show artist by ID
                    4. Edit artist
                    5. Delete artist
                    6. Filter by type
                    7. Filter by formation year
                    0. Back
                    """);
            //int choice = inputHelpers.readPositiveInt("Choose option 1-8:");
            int choice = inputHelpers.readIntInRange("Choose option 0-7:", 0, 7);
            //
            switch (choice) {
                case 1 -> addArtist();
                case 2 -> showAllArtists();
                case 3 -> showArtistById();
                case 4 -> editArtist();
                case 5 -> deleteArtist();
                case 6 -> filterArtistsByType();
                case 7 -> filterArtistsByYear();
                case 0 -> managing = false;
                default -> System.out.println("Invalid option, choose 0-7.");
            }
        }
    }
    //

    public void filterArtistsByYear() {
        int year = inputHelpers.readPositiveInt("Show artists formed after year:");
        List<Artist> artists = artistDao.getArtistsFormedAfter(year);
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public void filterArtistsByType() {
        String type = inputHelpers.readArtistType();
        List<Artist> artists = artistDao.getArtistsByType(type);
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public void deleteArtist() {
        int id = inputHelpers.readPositiveInt("Enter artist ID to delete:");
        boolean deleted = artistDao.deleteArtist(id);
        System.out.println(deleted ? "Artist and related albums deleted." : "No artist found with ID " + id + ".");
    }

    public void editArtist() {
        int id = inputHelpers.readPositiveInt("Enter artist ID to edit:");
        //
        /*Artist artist = artistDao.getArtistById(id);
        if (artist == null) {            return;        }*/
        //
        Optional<Artist> artistResult = artistDao.getArtistById(id);
        if (artistResult.isEmpty()) {
            System.out.println("No artist found with ID " + id + ".");
            return;
        }
        Artist artist = artistResult.get();
        //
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

        Integer formed = inputHelpers.readOptionalPositiveInt("New formation year (leave blank to keep " + artist.getFormationYear() + "):");
        if (formed != null) {
            artist.setFormationYear(formed);
        }
        //
        /*String dissolved = inputHelpers.readOptionalText("New dissolution year (leave blank to keep " + artist.getDissolutionYear() + ", or enter 'null' to clear it):");
        if (dissolved != null) {
            if (dissolved.equalsIgnoreCase("null")) artist.setDissolutionYear(null);
            else {                    artist.setDissolutionYear(Integer.parseInt(dissolved));            }
        }*/
        //
        String dissolved = inputHelpers.readOptionalText("New dissolution year (leave blank to keep " + artist.getDissolutionYear() + ", or enter 'null' to clear):");
        if (dissolved != null) {
            if (dissolved.equalsIgnoreCase("null")) {
                artist.setDissolutionYear(null);
            } else {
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

    public void showArtistById() {
        int id = inputHelpers.readPositiveInt("Enter artist ID:");
        //
        /*Artist artist = artistDao.getArtistById(id);
        System.out.println(artist != null ? artist : "No artist found with ID " + id + ".");*/
        //
        artistDao
                .getArtistById(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("No artist found with ID " + id + ".")
                );
        //
    }

    public void showAllArtists() {
        List<Artist> artists = artistDao.getAllArtists();
        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            return;
        }
        artists.forEach(System.out::println);
    }

    public void addArtist() {
        Artist artist = new Artist();
        artist.setName(inputHelpers.readRequiredText("Enter artist name:"));
        artist.setType(inputHelpers.readArtistType());
        artist.setFormationYear(inputHelpers.readPositiveInt("Enter formation year:"));
        //
        /*String dissolutionInput = inputHelpers.readOptionalText("Enter dissolution year, or enter 'null' if the artist is still active:");
        if (dissolutionInput == null || dissolutionInput.equalsIgnoreCase("null")) {
            artist.setDissolutionYear(null);
        } else {
            int dissolutionYear = Integer.parseInt(dissolutionInput);
              if (dissolutionYear < artist.getFormationYear()) {                return;            }
            artist.setDissolutionYear(dissolutionYear);
        }*/
        //
        Integer dissolutionYear = inputHelpers.readOptionalPositiveInt("Enter dissolution year, or leave blank if the artist is still active:");
        if (dissolutionYear != null && dissolutionYear < artist.getFormationYear()) {
            System.out.println("Dissolution year cannot be earlier than formation year.");
            return;
        }
        artist.setDissolutionYear(dissolutionYear);
        //
        artist.setOfficialSite(inputHelpers.readOptionalText("Enter official website, or leave blank if there is none:"));
        //
        //System.out.println(artistDao.insertArtist(artist) ? "Artist added." : "Artist could not be added.");
        //
        System.out.println("Artist added with ID " + artistDao.insertArtist(artist) + ".");
        //
    }
}