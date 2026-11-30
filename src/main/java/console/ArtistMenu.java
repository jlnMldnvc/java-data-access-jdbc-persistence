package console;

import dao.AlbumDao;
import dao.ArtistDao;
import model.Artist;
import model.ArtistType;
import service.ArtistValidator;

import java.util.List;
import java.util.Optional;

public record ArtistMenu(ArtistDao artistDao, AlbumDao albumDao, ConsoleIO consoleIO) {

    public void manageArtists() {
        /*boolean managing = true;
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
            int choice = consoleIO.readIntInRange("Choose option 0-7:", 0, 7);
            switch (choice) {
                case 1 -> addArtist();
                case 2 -> showAllArtists();
                case 3 -> showArtistById();
                case 4 -> editArtist();
                case 5 -> deleteArtist();
                case 6 -> filterArtistsByType();
                case 7 -> filterArtistsByYear();
                case 0 -> managing = false;
            }
        }*/
        //
        new Menu("Artist operations:", consoleIO,
                Menu.item("Add artist", this::addArtist),
                Menu.item("Show all artists", this::showAllArtists),
                Menu.item("Show artist by ID", this::showArtistById),
                Menu.item("Edit artist", this::editArtist),
                Menu.item("Delete artist", this::deleteArtist),
                Menu.item("Filter by type", this::filterArtistsByType),
                Menu.item("Filter by formation year", this::filterArtistsByYear)
        ).run();
        //
    }

    public void filterArtistsByYear() {
        int year = consoleIO.readPositiveInt("Show artists formed after year:");
        List<Artist> artists = artistDao.getArtistsFormedAfter(year);
        ConsoleIO.printAll(artists, "No artists formed after year " + year + ".");
    }

    public void filterArtistsByType() {
        ArtistType type = consoleIO.readArtistType();
        List<Artist> artists = artistDao.getArtistsByType(type);
        ConsoleIO.printAll(artists, "No artists found with type " + type + ".");
    }

    public void deleteArtist() {
        int id = consoleIO.readPositiveInt("Enter artist ID to delete:");
        boolean deleted = artistDao.deleteArtist(id);
        System.out.println(deleted ? "Artist and related albums deleted." : "No artist found with ID " + id + ".");
    }

    //
    private void readArtistChanges(Artist artist) {
    //private boolean readArtistChanges(Artist artist) {
        //
        /*String name = consoleIO.readOptionalText("New name (leave blank to keep '" + artist.getName() + "'):");
        if (name != null) artist.setName(name);*/
        //
        artist.setName(consoleIO.readTextOrKeep("New name", artist.getName()));
        //
        /*String typeInput = consoleIO.readOptionalText("New type, 'solo' or 'band' (leave blank to keep '" + artist.getType() + "'):");
        if (typeInput != null) {*/
        /*String typeInput = consoleIO.readTextOrKeep("New type, 'solo' or 'band'", artist.getType().dbValue());
        Optional<ArtistType> parsed = ArtistType.parse(typeInput);
        if (parsed.isEmpty()) {            return false;        }
        artist.setType(parsed.get());*/
        //
        artist.setType(consoleIO.readArtistTypeOrKeep(artist.getType()));
        //}
        /*Integer formationYear = consoleIO.readOptionalPositiveInt("New formation year (leave blank to keep " + artist.getFormationYear() + "):");
        if (formationYear != null) artist.setFormationYear(formationYear);*/
        //
        artist.setFormationYear(consoleIO.readPositiveIntOrKeep("New formation year", artist.getFormationYear()));
        //
        /*String currentDissolution = artist.getDissolutionYear() == null ? "active" : String.valueOf(artist.getDissolutionYear());
        String dissolutionInput = consoleIO.readOptionalText("New dissolution year (leave blank to keep " + currentDissolution + ", or enter 'null' to clear):");
        if (dissolutionInput != null) {
            if (dissolutionInput.equalsIgnoreCase("null")) {                artist.setDissolutionYear(null);
            } else {
                try {                    artist.setDissolutionYear(Integer.parseInt(dissolutionInput));
                } catch (NumberFormatException e) {                    return false;                }
            }
        }*/
        //
        artist.setDissolutionYear(consoleIO.readIntKeepOrClear("New dissolution year", artist.getDissolutionYear()));
        //
        /*String site = consoleIO.readOptionalText("New official website (leave blank to keep it, or enter 'null' to remove it):");
        if (site != null) artist.setOfficialSite(site.equalsIgnoreCase("null") ? null : site);*/
        //
        artist.setOfficialSite(consoleIO.readTextKeepOrClear("New official website", artist.getOfficialSite()));
        //
        //return true;
    }
    //

    public void editArtist() {
        int id = consoleIO.readPositiveInt("Enter artist ID to edit:");
        Optional<Artist> optionalArtist = artistDao.getArtistById(id);
        if (optionalArtist.isEmpty()) {
            System.out.println("No artist found with ID " + id + ".");
            return;
        }
        Artist artist = optionalArtist.get();

        /*String name = consoleIO.readOptionalText("New name (leave blank to keep '" + artist.getName() + "'):");
        if (name != null)            artist.setName(name);*/
        /*String typeInput = consoleIO.readOptionalText("New type, 'solo' or 'band' (leave blank to keep '" + artist.getType() + "'):");
        if (typeInput != null) {
            Optional<ArtistType> parsed = ArtistType.parse(typeInput);
            if (parsed.isEmpty()) {                return;            }
            artist.setType(parsed.get());
        }*/
        /*Integer formed = consoleIO.readOptionalPositiveInt("New formation year (leave blank to keep " + artist.getFormationYear() + "):");
        if (formed != null)            artist.setFormationYear(formed);*/
        /*String currentDissolution = artist.getDissolutionYear() == null ? "active" : String.valueOf(artist.getDissolutionYear());
        String dissolved = consoleIO.readOptionalText("New dissolution year (leave blank to keep " + currentDissolution + ", or enter 'null' to clear):");
        if (dissolved != null) {
            if (dissolved.equalsIgnoreCase("null")) {                artist.setDissolutionYear(null);            }
            else {
                try {                    artist.setDissolutionYear(Integer.parseInt(dissolved));
                } catch (NumberFormatException e) {                    return;                }
            }
        }*/
        /*String site = consoleIO.readOptionalText("New official website (leave blank to keep it, or enter 'null' to remove it):");
        if (site != null)            artist.setOfficialSite(site.equalsIgnoreCase("null") ? null : site);*/
        //
        readArtistChanges(artist);
        //
        /*if (!readArtistChanges(artist))
            return;*/
        //
        Optional<String> error = ArtistValidator
                .validate(artist)
                .or(() -> ArtistValidator.validateAgainstAlbums(artist, albumDao.getAlbumsByArtistId(id)));
        if (error.isPresent()) {
            System.out.println(error.get() + " Update cancelled.");
            return;
        }
        //
        System.out.println(artistDao.updateArtist(id, artist) ? "Artist updated." : "Artist was not updated.");
    }

    public void showArtistById() {
        int id = consoleIO.readPositiveInt("Enter artist ID:");
        Optional<Artist> artistOptional = artistDao.getArtistById(id);
        artistOptional.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No artist found with ID " + id + ".")
        );
    }

    public void showAllArtists() {
        List<Artist> artists = artistDao.getAllArtists();
        ConsoleIO.printAll(artists, "No artists found.");
    }

    public void addArtist() {
        Artist artist = new Artist();
        artist.setName(consoleIO.readRequiredText("Enter artist name:"));
        artist.setType(consoleIO.readArtistType());
        artist.setFormationYear(consoleIO.readPositiveInt("Enter formation year:"));
        /*Integer dissolutionYear = consoleIO.readOptionalPositiveInt("Enter dissolution year, or leave blank if the artist is still active:");
        artist.setDissolutionYear(dissolutionYear);*/
        artist.setDissolutionYear(consoleIO.readOptionalPositiveInt("Enter dissolution year, or leave blank if the artist is still active:"));
        //
        artist.setOfficialSite(consoleIO.readOptionalText("Enter official website, or leave blank if there is none:"));
        //
        Optional<String> error = ArtistValidator.validate(artist);
        if (error.isPresent()) {
            System.out.println(error.get() + " Artist was not added.");
            return;
        }
        System.out.println("Artist added with ID " + artistDao.insertArtist(artist) + ".");
    }
}