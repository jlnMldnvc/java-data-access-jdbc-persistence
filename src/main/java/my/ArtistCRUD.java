package my;

import my.dao.ArtistDao;
import my.model.Artist;

import java.util.List;


public class ArtistCRUD {
    static ArtistDao artistDao = new ArtistDao();

    public static void filterArtistsByYear(/*int year*/) {
        //
        /*IO.println("Enter Artist year, for example 2000");
        int year = Integer.parseInt(scanner.nextLine());*/
        //
        int year = InputHelpers.readPositiveNumber("Enter artist year to filter:");
        //
        IO.println("\nArtists formed after year " + year + ":");
        List<Artist> formedAfter = artistDao.getArtistsFormedAfter(year);
        for (Artist artist : formedAfter) {
            IO.println(artist);
        }
    }

    public static void filterArtistsByType(/*String type*/) {
        //
        /*IO.println("Enter Artist type, either 'solo' or 'band'");
        String type = scanner.nextLine().toLowerCase().trim();*/
        //
        String type = InputHelpers.readArtistType();
        //
        /*if (type.equals("solo") || type.equals("band")) {*/
        IO.println("\nArtists where type is '" + type + "':");
        List<Artist> soloArtists = artistDao.getArtistsByType(type);
        for (Artist artist : soloArtists) {
            IO.println(artist);
        }
          /* } else {
            IO.println("Please enter valid Artist type, 'solo' or 'band'");
        }*/
    }

    public static void deleteArtist(/*int id*/) {
        //
        /*IO.println("Enter Artist ID, for example 6");
        int id = Integer.parseInt(scanner.nextLine());*/
        //
        int id = InputHelpers.readPositiveNumber("Enter artist ID to delete:");
        //
        //artistDao.deleteArtist(id);
        //
        //IO.println(artistDao.deleteArtist(id) ? "Deleted (albums too)." : "No artist with ID " + id);
        //
        boolean deleted = artistDao.deleteArtist(id);
        IO.println(deleted
                ? "Artist deleted. Related albums are deleted if the database foreign key uses ON DELETE CASCADE."
                : "No artist found with ID " + id + ".");
    }

    public static void editArtist(/*int id*/) {
        //
            /*IO.println("Enter Artist ID to edit, for example 2");
            int id = Integer.parseInt(scanner.nextLine());*/
        //
        int id = InputHelpers.readPositiveNumber("Enter artist ID to edit:");
        //
        //Artist artist = new Artist();
        //
        Artist artist = artistDao.getArtistById(id);
        if (artist == null) {
            IO.println("No artist found with ID: " + id);
            return;
        }
        //
            /*IO.println("New name, for example 'Adele' (Enter keeps '" + artist.getName() + "'):");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) artist.setName(name);*/
        //
        /*IO.println("New name (leave blank to keep '" + artist.getName() + "'):");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            artist.setName(name);
        }*/
        //
        artist.setName(InputHelpers.readRequiredText("New name (leave blank to keep '" + artist.getName() + "'):"));
        //
            /*IO.println("New type, for example 'solo' (Enter keeps '" + artist.getType() + "'):");
            String type = scanner.nextLine().trim();
            if (type.equals("solo") || type.equals("band")) {                artist.setType(type);            }
            else {                IO.println("Please enter valid Artist type, 'solo' or 'band'");            }*/
        //
        /*IO.println("New type ('solo' or 'band'; leave blank to keep '" + artist.getType() + "'):");
        String type = scanner.nextLine().trim().toLowerCase();
        if (!type.isEmpty()) {
            if (!type.equals("solo") && !type.equals("band")) {
                IO.println("Invalid artist type; update cancelled.");
                return;
            }
            artist.setType(type);
        }*/
        //
        artist.setType(InputHelpers.readArtistType());
        //
            /*IO.println("Enter new formation year, for example 2000");
            int year = Integer.parseInt(scanner.nextLine());
            artist.setFormationYear(year);*/
        //
        /*IO.println("New formation year (leave blank to keep " + artist.getFormationYear() + "):");
        String formationInput = scanner.nextLine().trim();*/
        //
        String formationInput = InputHelpers.readRequiredText("New formation year (leave blank to keep " + artist.getFormationYear() + "):");
        //
        if (!formationInput.isBlank()) {
            try {
                int formationYear = Integer.parseInt(formationInput);
                if (formationYear <= 0) {
                    IO.println("Formation year must be positive; update cancelled.");
                    return;
                }
                artist.setFormationYear(formationYear);
            } catch (NumberFormatException e) {
                IO.println("Invalid formation year; update cancelled.");
                return;
            }
        }
        //
        /*if (!formationInput.isEmpty()) {
            try {
                int formationYear = Integer.parseInt(formationInput);
                if (formationYear <= 0) {
                    IO.println("Formation year must be positive; update cancelled.");
                    return;
                }
                artist.setFormationYear(formationYear);
            } catch (NumberFormatException e) {
                IO.println("Invalid formation year; update cancelled.");
                return;
            }
        }*/
        //
            /*IO.println("New dissolution year or NULL:");
            int year2 = Integer.parseInt(scanner.nextLine().trim());
            artist.setDissolutionYear(year2);*/
        //
        /*IO.println("New dissolution year (leave blank to keep " + artist.getDissolutionYear() + ", or enter 'null' to clear it):");
        String dissolutionInput = scanner.nextLine().trim();*/
        //
        String dissolutionInput = InputHelpers.readOptionalText("New dissolution year (leave blank to keep " + artist.getDissolutionYear() + ", or enter 'null' to clear it):");
        //
        /*if (dissolutionInput.equalsIgnoreCase("null")) {            artist.setDissolutionYear(null);
        } else if (!dissolutionInput.isEmpty()) {
            try {
                int dissolutionYear = Integer.parseInt(dissolutionInput);
                if (dissolutionYear < artist.getFormationYear()) {
                    IO.println("Dissolution year cannot be earlier than formation year.");
                    return;
                }
                artist.setDissolutionYear(dissolutionYear);
            } catch (NumberFormatException e) {
                IO.println("Invalid dissolution year; update cancelled.");
                return;
            }
        }*/
        //
        if (dissolutionInput == null || dissolutionInput.isBlank()) {
            artist.setDissolutionYear(null);
        } else if (dissolutionInput.equalsIgnoreCase("null")) {
            artist.setDissolutionYear(null);
        } else {
            try {
                int dissolutionYear = Integer.parseInt(dissolutionInput);
                if (dissolutionYear < artist.getFormationYear()) {
                    IO.println("Dissolution year cannot be earlier than formation year.");
                    return;
                }
                artist.setDissolutionYear(dissolutionYear);
            } catch (NumberFormatException e) {
                IO.println("Invalid dissolution year; update cancelled.");
                e.printStackTrace();
                return;
            }
        }
        //
        if (artist.getDissolutionYear() != null && artist.getDissolutionYear() < artist.getFormationYear()) {
            IO.println("Dissolution year cannot be earlier than formation year.");
            return;
        }
        //
            /*IO.println("New official site, for example 'https://www.adele.com' (Enter keeps '" + artist.getOfficialSite() + "'):");
            String site = scanner.nextLine().trim();
            if (!site.isEmpty()) artist.setOfficialSite(site);*/
        //
        /*IO.println("New official website (leave blank to keep the current value):");
        String site = scanner.nextLine().trim();
        if (!site.isEmpty()) {
            artist.setOfficialSite(site);
        }*/
        //
        artist.setOfficialSite(InputHelpers.readOptionalText("New official website (leave blank to keep the current value):"));
        //
        //artistDao.updateArtist(id, artist);
        //IO.println(artistDao.updateArtist(id, artist) ? "Edited (albums too)." : "No artist with ID " + id);
        //
        boolean updated = artistDao.updateArtist(id, artist);
        IO.println(updated ? "Artist updated." : "Artist was not updated.");
    }

    public static void showArtistById(/*int id*/) {
        //
        /*IO.println("Enter Artist ID, for example 6");
        int id = Integer.parseInt(scanner.nextLine());*/
        //
        int id = InputHelpers.readPositiveNumber("Enter artist ID:");
        //
        IO.println("\nArtist by ID:");
        Artist found = artistDao.getArtistById(id);
        IO.println(found);
    }

    public static void showAllArtists() {
        IO.println("All artists:");
        List<Artist> allArtists = artistDao.getAllArtists();
        for (Artist artist : allArtists) {
            IO.println(artist);
        }
    }

    public static void addArtist() {
        Artist artist = new Artist();
        //
            /*IO.println("Enter name, for example 'Adele':");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) artist.setName(name);*/
        //
        artist.setName(InputHelpers.readRequiredText("Enter artist name:"));
        //
            /*IO.println("Enter type, 'solo' or 'band':");
            String type = scanner.nextLine().trim();
            if (!type.isEmpty()) artist.setType(type);*/
        //
        artist.setType(InputHelpers.readArtistType());
        //
            /*IO.println("Enter formation year, for example '2006':");
            int year1 = Integer.parseInt(scanner.nextLine().trim());
            if (year1 > 1930) artist.setFormationYear(year1);
            else IO.println("Invalid formation year");*/
        //
        artist.setFormationYear(InputHelpers.readPositiveNumber("Enter formation year:"));
        //
            /*IO.println("Enter dissolution year (Enter keeps 'null'):");
            int year2 = Integer.parseInt(scanner.nextLine().trim());
            if (year2 > 1930*//* && year2 > year1*//*) artist.setDissolutionYear(year2);
            else IO.println("Invalid dissolution year");*/
        //
        IO.println("Enter dissolution year, or leave blank if the artist is still active:");
        //
        //String dissolutionInput = scanner.nextLine().trim();
        String dissolutionInput = InputHelpers.readOptionalText("Enter dissolution year, or enter 'null' to clear it:");
        //
        /*if (dissolutionInput.isEmpty()) {            artist.setDissolutionYear(null);
        } else {
            try {
                int dissolutionYear = Integer.parseInt(dissolutionInput);
                if (dissolutionYear < artist.getFormationYear()) {
                    IO.println("Dissolution year cannot be earlier than formation year.");
                    return;
                }
                artist.setDissolutionYear(dissolutionYear);
            } catch (NumberFormatException e) {
                IO.println("Invalid dissolution year; artist was not added.");
                return;
            }
        }*/
        //
        if (dissolutionInput == null || dissolutionInput.isBlank()) {
            artist.setDissolutionYear(null);
        } else if (dissolutionInput.equalsIgnoreCase("null")) {
            artist.setDissolutionYear(null);
        } else {
            try {
                int dissolutionYear = Integer.parseInt(dissolutionInput);
                if (dissolutionYear < artist.getFormationYear()) {
                    IO.println("Dissolution year cannot be earlier than formation year.");
                    return;
                }
                artist.setDissolutionYear(dissolutionYear);
            } catch (NumberFormatException e) {
                IO.println("Invalid dissolution year; artist was not added.");
                // e.printStackTrace();
                return;
            }
        }
        //
            /*IO.println("Enter official site, for example 'https://www.adele.com':");
            String site = scanner.nextLine().trim();
            if (!site.isEmpty()) artist.setOfficialSite(site);*/
        //
        artist.setOfficialSite(InputHelpers.readOptionalText("Enter official website, or leave blank if there is none:"));
        //
        //artistDao.insertArtist(artist);
        //
        boolean inserted = artistDao.insertArtist(artist);
        IO.println(inserted ? "Artist added." : "Artist could not be added.");
    }
}