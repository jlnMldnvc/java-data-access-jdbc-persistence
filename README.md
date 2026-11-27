# Artists and Albums: Java JDBC Project

A console application that manages musical artists and their albums in a MySQL database. It uses plain JDBC (no ORM), a DAO layer, a small service layer and a `RowMapper` that turns database rows into Java objects.

Serbian version: [README-serbian.md](README-serbian.md)

## Contents

- [Project Overview](#project-overview)
- [Origin](#origin)
- [Features](#features)
- [Technologies](#technologies)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Running the Project](#running-the-project)
- [Console Menu](#console-menu)
- [Usage Examples](#usage-examples)
- [Example Output](#example-output)
- [Notes](#notes)
- [License](#license)

## Project Overview

The program reads and changes two tables, `artist` and `album`. An album belongs to one artist (`album.artist_id`), and one artist can have many albums.

Main classes:

- Models: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO classes: `ArtistDao`, `AlbumDao`, with shared code in `DaoHelpers`
- `RowMapper<T>`: a functional interface that maps one `ResultSet` row to an object of type `T`
- Service: `DiscographyService`
- Console classes: `Main` (menu), `ArtistCRUD` and `AlbumCRUD` (one method for each menu action), `InputHelpers` (reads and checks what the user types)
- Console classes: `ArtistCRUD` and `AlbumCRUD` (the menu actions) and `InputHelpers` (reads and checks the user's input)
- Utility: `DatabaseUtil` (creates the JDBC connection)

## Origin

This is my own implementation of a JDBC practice exercise (artists and albums, CRUD, discography, publisher query). The requirements come from that exercise. The code, the structure and this README are my own work.

The earlier, simpler versions of the code are kept as comments on purpose (for example, the first versions of the queries that did not use `RowMapper`). This way you can see how the solution grew step by step.

## Features

- Add, show, edit and delete artists
- Show all artists or one artist by ID
- Filter artists by type (`solo` or `band`) or by formation year (formed after a given year)
- Show all albums, or the albums of one artist
- Show an artist's discography. The artist and the albums are read with separate JDBC queries and combined in Java
- Show all albums of a publisher together with their artists, using one SQL `JOIN`
- Rows are mapped to Java objects (`Artist`, `Album`). The application never prints a `ResultSet` directly

`AlbumDao` also has insert, update and delete methods, but the console menu only reads albums.

## Technologies

- Java 25
- MySQL
- JDBC (MySQL Connector/J)
- Maven
- IntelliJ IDEA (or another Java IDE)

`Main.java` uses the module import `import module java.base;`, which needs Java 25.

## Project Structure

```text
java-data-access-jpa-perzistencija/
├── pom.xml
├── README.md
├── README-serbian.md
└── src/
    └── main/
        ├── java/
        │   └── my/
        │       ├── AlbumCRUD.java
        │       ├── ArtistCRUD.java
        │       ├── InputHelpers.java
        │       ├── Main.java
        │       ├── AlbumCRUD.java
        │       ├── ArtistCRUD.java
        │       ├── InputHelpers.java
        │       ├── dao/
        │       │   ├── AlbumDao.java
        │       │   ├── ArtistDao.java
        │       │   ├── DaoHelpers.java
        │       │   └── RowMapper.java
        │       ├── model/
        │       │   ├── Album.java
        │       │   ├── AlbumWithArtist.java
        │       │   ├── Artist.java
        │       │   └── Discography.java
        │       ├── service/
        │       │   └── DiscographyService.java
        │       └── util/
        │           └── DatabaseUtil.java
        └── resources/
            └── database.sql
```

## Prerequisites

- JDK 25
- MySQL Server
- Maven (included in IntelliJ IDEA)
- MySQL Connector/J (added as a dependency in `pom.xml`)

## Database Setup

The script `src/main/resources/database.sql` creates the database `java-data-access-jpa-perzistencija` and both tables, and inserts a few test rows (5 artists, 5 albums). The script drops and creates the tables again, so running it resets the data.

| Table | Columns |
|---|---|
| `artist` | `id`, `name`, `type` (`solo` or `band`), `formation_year`, `dissolution_year` (can be empty), `official_site` (can be empty) |
| `album` | `id`, `artist_id` (foreign key to `artist`), `title`, `release_year`, `publisher` |

If you delete an artist, the albums of that artist are deleted too (`ON DELETE CASCADE`).

The connection settings are in `DatabaseUtil.java`:

```java
private static final String DB_NAME = "java-data-access-jpa-perzistencija";
private static final String URL =
        "jdbc:mysql://localhost:3306/" + DB_NAME
                + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String USER = "...";      // your local MySQL user
private static final String PASSWORD = "...";  // your local MySQL password
```

The database name must be the same in the script and in `DatabaseUtil.java`. Do not commit your real password to the repository.

## Running the Project

1. Start the MySQL server.
2. Run `src/main/resources/database.sql`.
3. Set `USER` and `PASSWORD` in `DatabaseUtil.java`.
4. Run `Main.java` from the IDE.

## Console Menu

| Option | Action |
|---|---|
| 1 | Add a new artist (asks for name, type, years and official site) |
| 2 | Show all artists |
| 3 | Show an artist by ID |
| 4 | Delete an artist (the albums of the artist are deleted too) |
| 5 | Edit an artist |
| 6 | Show all albums |
| 7 | Filter artists by type |
| 8 | Filter artists by formation year |
| 9 | Show the albums of an artist |
| 10 | Show an artist's discography |
| 11 | Show the albums of a publisher with their artists |
| 12 | Exit |

The program asks for the ID, type, year or publisher when it needs it. While editing an artist, leave a value blank to keep the old one. For the dissolution year and the website, enter `null` to remove the value.

## Usage Examples

### Get all artists

```java
ArtistDao artistDao = new ArtistDao();
List<Artist> artists = artistDao.getAllArtists();

for (Artist artist : artists) {
    System.out.println(artist);
}
```

### Get the albums of an artist

```java
AlbumDao albumDao = new AlbumDao();
List<Album> albums = albumDao.getAlbumsByArtistId(3);

for (Album album : albums) {
    System.out.println(album);
}
```

### Get the discography of an artist

```java
DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
Discography discography = discographyService.getDiscographyByArtistId(1);

System.out.println(discography);
```

### Get the albums of a publisher together with their artists

```java
List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher("EMI");

for (AlbumWithArtist result : results) {
    System.out.println(result);
}
```

## Example Output

The output below uses the test data from `database.sql`. Operations that change data (add, edit, delete) are not shown.

Filter artists by type (`solo`):

```text
Artists where type is 'solo':
Artist { id = 2, name = 'Adele', type = 'solo', formationYear = 2006, dissolutionYear = null, officialSite = 'https://www.adele.com' }
Artist { id = 4, name = 'Sia', type = 'solo', formationYear = 1999, dissolutionYear = null, officialSite = 'https://www.sia.net' }
```

Discography of the artist with ID 1:

```text
Discography {
    artist = Artist { id = 1, name = 'Pink Floyd', type = 'band', formationYear = 1965, dissolutionYear = 2014, officialSite = 'https://www.pinkfloyd.com' }
    albums =
        [Album { id = 1, artistId = 1, title = 'The Dark Side of the Moon', releaseYear = 1973, publisher = 'Harvest' }]
}
```

Albums of the publisher `EMI` with their artists:

```text
AlbumWithArtist  {
    artist = Artist { id = 5, name = 'Queen', type = 'band', formationYear = 1970, dissolutionYear = 2018, officialSite = 'https://www.queenonline.com' }
    album =
        Album { id = 5, artistId = 5, title = 'A Night at the Opera', releaseYear = 1975, publisher = 'EMI' }
}
```

## Notes

- This is an educational project for learning JDBC. It does not use Hibernate, JPA or any other ORM.
- The discography is built with two queries (`getArtistById` and `getAlbumsByArtistId`) and combined in Java. The publisher query uses one `JOIN`.
- SQL parameters are always passed with `PreparedStatement`, never joined into the SQL text.
- User input is read and checked in `InputHelpers`. If the input is not valid, the program asks again.
- Every DAO call opens its own database connection. This keeps the code simple, but it is not meant for a real application.
- Inserts, updates and deletes throw a `RuntimeException` when the database call fails. The menu in `Main` catches it and prints a short message, so the program keeps running. Read queries print the error to the console and return an empty list. A real application would handle all errors in the same way.

## License

This is a personal learning project. All rights reserved.
