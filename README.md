# Java JDBC Project: Artists and Albums

This project demonstrates how to work with a MySQL database using Java JDBC, without an ORM. It includes CRUD operations, DAO and service layers, and mapping query results to Java objects.

## Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technologies](#technologies)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Running the Project](#running-the-project)
- [Usage Examples](#usage-examples)
- [Notes](#notes)
- [License](#license)

## Project Overview

The application manages musical artists and their albums. It uses Java classes to represent database records and maps JDBC `ResultSet` rows to those objects.

The main classes include:

- Models: `Artist`, `Album`, `Discography`, and `AlbumWithArtist`
- DAO classes: `ArtistDao` and `AlbumDao`
- Service class: `DiscographyService`
- `RowMapper` for mapping query results to Java objects

## Features

- CRUD operations for artists and albums
- Retrieve all artists or find an artist by ID
- Filter artists by type or formation year
- Retrieve an artist's discography by artist ID, using separate JDBC queries to retrieve and connect the artist and album data
- Retrieve albums from a specified publisher together with their artists using an SQL `JOIN`
- Map query results to Java objects; the application does not use an ORM

## Technologies

- Java 25
- MySQL
- JDBC
- IntelliJ IDEA or another Java IDE

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── my/
│   │       ├── Main.java
│   │       ├── dao/
│   │       │   ├── AlbumDao.java
│   │       │   ├── ArtistDao.java
│   │       │   ├── DaoHelpers.java
│   │       │   └── RowMapper.java
│   │       ├── model/
│   │       │   ├── Album.java
│   │       │   ├── AlbumWithArtist.java
│   │       │   ├── Artist.java
│   │       │   └── Discography.java
│   │       ├── service/
│   │       │   └── DiscographyService.java
│   │       └── util/
│   │           └── DatabaseUtil.java
│   └── resources/
│       └── database.sql
```

## Prerequisites

You will need:

- Java 25
- MySQL Server
- MySQL Connector/J (the MySQL JDBC driver)
- An IDE, such as IntelliJ IDEA

## Database Setup

The SQL script for creating the database and tables is located at `src/main/resources/database.sql`. Run it before starting the application.

Configure the database name and your local connection credentials in `DatabaseUtil.java`. Do not commit real passwords or other sensitive credentials to the repository.

The database name must match in the SQL script and `DatabaseUtil.java`. For example:

```java
private static final String DB_NAME = "java_data_access_jpa_perzistencija";
private static final String URL =
        "jdbc:mysql://localhost:3306/" + DB_NAME
                + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String USER = "...";
private static final String PASSWORD = "...";
```

Make sure MySQL Connector/J is available to the project, either through your build configuration or the IDE's classpath settings.

## Running the Project

1. Start the MySQL server.
2. Run `src/main/resources/database.sql` to create the database and tables.
3. Configure the database name and local credentials in `DatabaseUtil.java`.
4. Run `Main.java`.

## Usage Examples

### Retrieve all artists

```java
ArtistDao artistDao = new ArtistDao();
List<Artist> artists = artistDao.getAllArtists();

for (Artist artist : artists) {
    System.out.println(artist);
}
```

### Retrieve albums by artist ID

```java
AlbumDao albumDao = new AlbumDao();
List<Album> albums = albumDao.getAlbumsByArtistId(3);

for (Album album : albums) {
    System.out.println(album);
}
```

### Retrieve an artist's discography

```java
DiscographyService discographyService = new DiscographyService();
Discography discography =
        discographyService.getDiscographyByArtistId(1);

System.out.println(discography);
```

### Retrieve albums from a publisher with their artists

```java
List<AlbumWithArtist> results =
        discographyService.getAlbumWithArtist("EMI");

for (AlbumWithArtist result : results) {
    System.out.println(result);
}
```

## Notes

- This is an educational project for learning JDBC.
- The discography query retrieves the artist and albums using separate JDBC queries, then combines the results in Java.
- The publisher query uses an SQL `JOIN` to retrieve each album together with its artist.
- The project does not use Hibernate or another ORM.

## License

This project is intended for educational and learning purposes.

## Example Output

Below is an example of the application output for read operations. Insert, update, and delete operations are not included in this example because they modify data in the database.

```text
All artists:
Artist { id = 1, name = 'Pink Floyd', type = 'band', formationYear = 1965, dissolutionYear = 2014, officialSite = 'https://www.pinkfloyd.com' }
...

Discography {
    artist = Artist { id = 1, name = 'Pink Floyd', type = 'band', formationYear = 1965, dissolutionYear = 2014, officialSite = 'https://www.pinkfloyd.com' }
    albums =
        [Album { id = 1, artistId = 1, title = 'The Dark Side of the Moon', releaseYear = 1973, publisher = 'Harvest' }, Album { id = 6, artistId = 1, title = 'Some Album Title', releaseYear = 2026, publisher = 'EMI' }]
}

Albums from publisher EMI:
AlbumWithArtist {
    artist = Pink Floyd
    album = Some Album Title (2026), EMI
}
AlbumWithArtist {
    artist = Queen
    album = A Night at the Opera (1975), EMI
}
```
