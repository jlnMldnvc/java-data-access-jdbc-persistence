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
        /*String type = scanner.nextLine().toLowerCase().trim();*/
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
        /*int id = Integer.parseInt(scanner.nextLine());*/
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
            /*String name = scanner.nextLine().trim();
            if (!name.isEmpty()) artist.setName(name);*/
        //
        String name = InputHelpers.readOptionalText("New name (leave blank to keep '" + artist.getName() + "'):");
        if (name != null) artist.setName(name);
        //
        /*String type = scanner.nextLine().trim().toLowerCase();
        if (!type.isEmpty()) {
            if (!type.equals("solo") && !type.equals("band")) {                return;            }
            artist.setType(type);
        }*/
        //
        String type = InputHelpers.readOptionalText("New type, 'solo' or 'band' (leave blank to keep '" + artist.getType() + "'):");
        if (type != null) {
            type = type.toLowerCase();
            if (!type.equals("solo") && !type.equals("band")) {
                IO.println("Invalid type; update cancelled.");
                return;
            }
            artist.setType(type);
        }
        //
            /* int year = Integer.parseInt(scanner.nextLine());
            artist.setFormationYear(year);*/
        //
        /*String formationInput = scanner.nextLine().trim();
        if (!formationInput.isEmpty()) {
            try {
                int formationYear = Integer.parseInt(formationInput);
                if (formationYear <= 0) {                    return;                }
                artist.setFormationYear(formationYear);
            } catch (NumberFormatException e) {                return;            }
        }*/
        //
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
        //
            /*int year2 = Integer.parseInt(scanner.nextLine().trim());
            artist.setDissolutionYear(year2);*/
        //
        /*String dissolutionInput = scanner.nextLine().trim();
        if (dissolutionInput.equalsIgnoreCase("null")) {            artist.setDissolutionYear(null);
        } else if (!dissolutionInput.isEmpty()) {
            try {
                int dissolutionYear = Integer.parseInt(dissolutionInput);
                if (dissolutionYear < artist.getFormationYear()) {                    return;                }
                artist.setDissolutionYear(dissolutionYear);
            } catch (NumberFormatException e) {                return;            }
        }*/
        //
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
            /*String site = scanner.nextLine().trim();
            if (!site.isEmpty()) artist.setOfficialSite(site);*/
        //
        String site = InputHelpers.readOptionalText("New official website (leave blank to keep it, or enter 'null' to remove it):");
        if (site != null) artist.setOfficialSite(site.equalsIgnoreCase("null") ? null : site);
        //
        //artistDao.updateArtist(id, artist);
        //IO.println(artistDao.updateArtist(id, artist) ? "Edited (albums too)." : "No artist with ID " + id);
        //
        /*boolean updated = artistDao.updateArtist(id, artist);
        IO.println(updated ? "Artist updated." : "Artist was not updated.");*/
        //
        IO.println(artistDao.updateArtist(id, artist) ? "Artist updated." : "Artist was not updated.");
    }

    public static void showArtistById(/*int id*/) {
        //
        //int id = Integer.parseInt(scanner.nextLine());
        //int id = InputHelpers.readPositiveNumber("Enter artist ID:");
        //
        /*Artist found = artistDao.getArtistById(id);
        IO.println(found);*/
        //
        Artist found = artistDao.getArtistById(InputHelpers.readPositiveNumber("Enter artist ID:"));
        IO.println(found != null ? found : "No artist with ID.");
    }

    public static void showAllArtists() {
        /*List<Artist> allArtists = artistDao.getAllArtists();
         *//*for (Artist artist : allArtists) {            IO.println(artist);        }*//*
        //
        allArtists.forEach(IO::println);*/
        //
        artistDao.getAllArtists().forEach(IO::println);
    }

    public static void addArtist() {
        Artist artist = new Artist();
        //
            /*String name = scanner.nextLine().trim();
            if (!name.isEmpty()) artist.setName(name);*/
        //
        artist.setName(InputHelpers.readRequiredText("Enter artist name:"));
        //
            /*String type = scanner.nextLine().trim();
            if (!type.isEmpty()) artist.setType(type);*/
        //
        artist.setType(InputHelpers.readArtistType());
        //
            /*int year1 = Integer.parseInt(scanner.nextLine().trim());
            if (year1 > 0) artist.setFormationYear(year1);            else IO.println("Invalid formation year");*/
        //
        artist.setFormationYear(InputHelpers.readPositiveNumber("Enter formation year:"));
        //
            /*int year2 = Integer.parseInt(scanner.nextLine().trim());
            if (year2 > 0) artist.setDissolutionYear(year2);            else IO.println("Invalid dissolution year");*/
        //
        //String dissolutionInput = scanner.nextLine().trim();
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
        //
            /*String site = scanner.nextLine().trim();
            if (!site.isEmpty()) artist.setOfficialSite(site);*/
        //
        artist.setOfficialSite(InputHelpers.readOptionalText("Enter official website, or leave blank if there is none:"));
        //
        //artistDao.insertArtist(artist);
        //
        /*boolean inserted = artistDao.insertArtist(artist);
        IO.println(inserted ? "Artist added." : "Artist could not be added.");*/
        //
        IO.println(artistDao.insertArtist(artist) ? "Artist added." : "Artist could not be added.");
    }
}