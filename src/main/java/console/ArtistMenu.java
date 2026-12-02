package console;

import dao.AlbumDao;
import dao.ArtistDao;
import model.Artist;
import model.ArtistType;
import service.ArtistValidator;

import java.util.Optional;

public final class ArtistMenu {
    private final ArtistDao artistDao;
    private final AlbumDao albumDao;
    private final ConsoleIO consoleIO;

    public ArtistMenu(ArtistDao artistDao, AlbumDao albumDao, ConsoleIO consoleIO) {
        this.artistDao = artistDao;
        this.albumDao = albumDao;
        this.consoleIO = consoleIO;
    }

    public void manageArtists() {
        new Menu("Artist operations:", consoleIO,
                Menu.item("Add artist", this::addArtist),
                Menu.item("Show all artists", this::showAllArtists),
                Menu.item("Show artist by ID", this::showArtistById),
                Menu.item("Edit artist", this::editArtist),
                Menu.item("Delete artist", this::deleteArtist),
                Menu.item("Filter by type", this::filterArtistsByType),
                Menu.item("Filter by formation year", this::filterArtistsByYear)
        ).run();
    }

    public void filterArtistsByYear() {
        int year = consoleIO.readPositiveInt("Show artists formed after year:");
        ConsoleIO.printAll(artistDao.getArtistsFormedAfter(year), "No artists formed after year " + year + ".");
    }

    public void filterArtistsByType() {
        ArtistType type = consoleIO.readArtistType();
        ConsoleIO.printAll(artistDao.getArtistsByType(type), "No artists found with type " + type + ".");
    }

    public void deleteArtist() {
        int id = consoleIO.readPositiveInt("Enter artist ID to delete:");
        Optional<Artist> artistOptional = artistDao.getArtistById(id);
        if (artistOptional.isEmpty()) {
            System.out.println("No artist found with ID " + id + ".");
            return;
        }
        Artist artist = artistOptional.get();
        System.out.println(artist);
        //
        int albumCount = albumDao.countAlbumsByArtistId(id);
        //int albumCount = albumDao.getAlbumsByArtistId(id).size();
        //
        if (!consoleIO.readConfirmation("Delete '" + artist.getName() + "' and " + albumCount + " album(s)?")) {
            System.out.println("Deletion cancelled.");
            return;
        }
        System.out.println(artistDao.deleteArtist(id) ? "Artist and related albums deleted." : "Artist was not deleted with ID " + id + ".");
    }

    //
    private void readArtistChanges(Artist artist) {
        artist.setName(consoleIO.readTextOrKeep("New name", artist.getName()));
        artist.setType(consoleIO.readArtistTypeOrKeep(artist.getType()));
        artist.setFormationYear(consoleIO.readPositiveIntOrKeep("New formation year", artist.getFormationYear()));
        artist.setDissolutionYear(consoleIO.readIntKeepOrClear("New dissolution year", artist.getDissolutionYear()));
        artist.setOfficialSite(consoleIO.readTextKeepOrClear("New official website", artist.getOfficialSite()));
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

        readArtistChanges(artist);

        Optional<String> error = ArtistValidator.validate(artist).or(() -> ArtistValidator.validateAgainstAlbums(artist, albumDao.getAlbumsByArtistId(id)));
        if (error.isPresent()) {
            System.out.println(error.get() + " Update cancelled.");
            return;
        }

        System.out.println(artistDao.updateArtist(id, artist) ? "Artist updated." : "Artist was not updated.");
    }

    public void showArtistById() {
        int id = consoleIO.readPositiveInt("Enter artist ID:");
        artistDao.getArtistById(id).ifPresentOrElse(System.out::println, () -> System.out.println("No artist found with ID " + id + "."));
    }

    public void showAllArtists() {
        ConsoleIO.printAll(artistDao.getAllArtists(), "No artists found.");
    }

    public void addArtist() {
        Artist artist = new Artist();
        artist.setName(consoleIO.readRequiredText("Enter artist name:"));
        artist.setType(consoleIO.readArtistType());
        artist.setFormationYear(consoleIO.readPositiveInt("Enter formation year:"));
        artist.setDissolutionYear(consoleIO.readOptionalPositiveInt("Enter dissolution year, or leave blank if the artist is still active:"));
        artist.setOfficialSite(consoleIO.readOptionalText("Enter official website, or leave blank if there is none:"));
        Optional<String> error = ArtistValidator.validate(artist);
        if (error.isPresent()) {
            System.out.println(error.get() + " Artist was not added.");
            return;
        }
        System.out.println("Artist added with ID " + artistDao.insertArtist(artist) + ".");
    }
}