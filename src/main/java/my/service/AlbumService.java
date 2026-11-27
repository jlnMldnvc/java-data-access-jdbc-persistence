package my.service;

import my.model.Album;
import my.model.Artist;

import java.util.Optional;

//
//public class AlbumService {
public final class AlbumService {
    private AlbumService() {
    }

    //
    //public static boolean isYearInvalid(Artist artist, Album album) {
    public static Optional<String> validate(Artist artist, Album album) {
        //
        if (artist == null || album == null) {
            return Optional.of("Artist and album are required.");
        }
        if (album.getReleaseYear() <= 0) {
            return Optional.of("Release year must be positive.");
        }
        //
        if (album.getReleaseYear() < artist.getFormationYear()) {
            //
            /*System.out.println("Album release year cannot be earlier than artist formation year.");
            return true;*/
            //
            return Optional.of("Album release year cannot be earlier than artist formation year.");
            //
        }
        //
        if (artist.getDissolutionYear() != null && album.getReleaseYear() > artist.getDissolutionYear()) {
            //
            /*System.out.println("Album release year cannot be later than artist dissolution year.");
            return true;*/
            //
            return Optional.of("Album release year cannot be later than artist dissolution year.");
            //
        }
        //
        //return false;
        //
        return Optional.empty();
        //
    }
}