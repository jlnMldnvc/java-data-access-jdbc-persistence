import my.AlbumCRUD;
import my.ArtistCRUD;
import my.InputHelpers;
import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.AlbumWithArtist;
import my.service.DiscographyService;


//
private ArtistDao artistDao;
        private AlbumDao albumDao;
        //
        //private Scanner scanner = new Scanner(System.in);

        //
        void main() {
            artistDao = new ArtistDao();
            albumDao = new AlbumDao();
//
    /*Artist artist1 = new Artist();
    artist1.setName("Miley Cyrus");
    artist1.setType("solo");
    artist1.setFormationYear(2001);
    artist1.setDissolutionYear(null);
    artist1.setOfficialSite("https://www.mileycyrus.com");
    artistDao.insertArtist(artist1);*/

    /*IO.println("All artists:");
    List<Artist> allArtists = artistDao.getAllArtists();
    for (Artist artist : allArtists) {
        IO.println(artist);
    }*/

    /*IO.println("All albums:");
    List<Album> allAlbums = albumDao.getAllAlbums();
    for (Album album : allAlbums) {
        IO.println(album);
    }*/

            /*IO.println("\nArtist by ID:");
            Artist found = artistDao.getArtistById(6);
            IO.println(found);*/

    /*Artist updated = new Artist();
    updated.setName("Adele");
    updated.setType("solo");
    updated.setFormationYear(2006);
    updated.setDissolutionYear(null);
    updated.setOfficialSite("https://www.adele.com");
    artistDao.updateArtist(2, updated);*/

            //artistDao.deleteArtist(6);

            /*IO.println("\nSolo artists:");
            //List<Artist> soloArtists = artistDao.getArtistsByTypeSolo();
            List<Artist> soloArtists = artistDao.getArtistsByType("solo");
            for (Artist artist : soloArtists) {
                IO.println(artist);
            }*/

            /*IO.println("\nArtists formed after year 2000:");
            //List<Artist> formedAfter = artistDao.getArtistsFormedAfter2000();
            List<Artist> formedAfter = artistDao.getArtistsFormedAfter(2000);
            for (Artist artist : formedAfter) {
                IO.println(artist);
            }*/

            /*List<Album> albumsOfArtist = albumDao.getAlbumsByArtistId(3);
            for (Album album : albumsOfArtist) {
                IO.println(album);
            }*/

            //DiscographyService discographyService = new DiscographyService();
            /*DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
            Discography discography = discographyService.getDiscographyByArtistId(1);
            System.out.println(discography);*/

            /*List<AlbumWithArtist> albumWithArtists = albumDao.getAlbumsWithArtistsByPublisher("EMI");
            for (AlbumWithArtist albumWithArtist : albumWithArtists) {
                IO.println(albumWithArtist);
            }*/
            //
            //Scanner scanner = new Scanner(System.in);
            //
            run();
            //
            /*boolean running = true;

            while (running) {
                System.out.println("""
                        1. Add new artist
                        2. Show all artists
                        3. Show artist by ID
                        4. Delete artist
                        5. Edit artist
                        6. Show all albums
                        7. Filter artists by type
                        8. Filter artists by formation year
                        9. Show albums by artist ID
                        10. Show discography by artist ID
                        11. Show albums by publisher
                        12. Exit
                        """);
                IO.println("Choose option 1–12");
                try {
                    int choice = Integer.parseInt(scanner.nextLine());

                    switch (choice) {
                        case 1 -> ArtistCRUD.addArtist();
                        case 2 -> ArtistCRUD.showAllArtists();
                        case 3 -> ArtistCRUD.showArtistById(*//*6*//*);
                        case 4 -> ArtistCRUD.deleteArtist(*//*6*//*);
                        case 5 -> ArtistCRUD.editArtist(*//*2*//*);
                        case 6 -> AlbumCRUD.showAllAlbums();
                        case 7 -> ArtistCRUD.filterArtistsByType(*//*"solo"*//*);
                        case 8 -> ArtistCRUD.filterArtistsByYear(*//*2000*//*);
                        case 9 -> AlbumCRUD.showAllAlbumsOfArtist(*//*2*//*);
                        case 10 -> showDiscographyByArtistId(*//*1*//*);
                        case 11 -> showAlbumWithArtist(*//*"EMI"*//*);
                        case 12 -> running = false;
                        default -> IO.println("Invalid option, choose 1-12");
                    }
                } catch (NumberFormatException e) {
                    //e.printStackTrace();
                    IO.println("Please enter a number 1-12");
                }
            }*/
        }

        private void showAlbumWithArtist(/*String publisher*/) {
            //
           /* IO.println("Enter Artist publisher, for example 'EMI'");
            String publisher = scanner.nextLine();*/
            //
            String publisher = InputHelpers.readRequiredText("Enter Artist publisher, for example 'EMI'");
            IO.println("\nAlbums by artists where publisher is " + publisher + ":");
            //
            List<AlbumWithArtist> albumWithArtists = albumDao.getAlbumsWithArtistsByPublisher(publisher);
            //
            /*for (AlbumWithArtist albumWithArtist : albumWithArtists) {
                IO.println(albumWithArtist);
            }*/
            albumWithArtists.forEach(IO::println);
        }

        private void showDiscographyByArtistId(/*int id*/) {
            //
            /*IO.println("Enter Artist ID, for example 1");
            int id = Integer.parseInt(scanner.nextLine());*/
            //
            int id = InputHelpers.readPositiveNumber("Enter artist ID, for example 1:");
            //
            DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
            /*Discography discography = discographyService.getDiscographyByArtistId(id);
            System.out.println(discography);*/
            //
            IO.println("\nDiscography by artists where ID is " + id + ":" + discographyService.getDiscographyByArtistId(id));
        }

        private void run() {
            boolean running = true;
            while (running) {
                System.out.println("""
                        1. Add new artist
                        2. Show all artists
                        3. Show artist by ID
                        4. Delete artist
                        5. Edit artist
                        6. Show all albums
                        7. Filter artists by type
                        8. Filter artists by formation year
                        9. Show albums by artist ID
                        10. Show discography by artist ID
                        11. Show albums by publisher
                        12. Exit
                        """);
                IO.println("Choose option 1–12");
                try {
                    int choice = Integer.parseInt(InputHelpers.scanner.nextLine());
                    switch (choice) {
                        case 1 -> ArtistCRUD.addArtist();
                        case 2 -> ArtistCRUD.showAllArtists();
                        case 3 -> ArtistCRUD.showArtistById(/*6*/);
                        case 4 -> ArtistCRUD.deleteArtist(/*6*/);
                        case 5 -> ArtistCRUD.editArtist(/*2*/);
                        case 6 -> AlbumCRUD.showAllAlbums();
                        case 7 -> ArtistCRUD.filterArtistsByType(/*"solo"*/);
                        case 8 -> ArtistCRUD.filterArtistsByYear(/*2000*/);
                        case 9 -> AlbumCRUD.showAllAlbumsOfArtist(/*2*/);
                        case 10 -> showDiscographyByArtistId(/*1*/);
                        case 11 -> showAlbumWithArtist(/*"EMI"*/);
                        case 12 -> running = false;
                        default -> IO.println("Invalid option, choose 1-12");
                    }
                } catch (NumberFormatException e) {
                    IO.println("Please enter a number 1-12");
                }
            }
        }