# Artists and Albums: Java JDBC Project

A console application for managing musical artists and their albums in a MySQL database. It uses plain JDBC, no ORM, a DAO layer, a small service layer, and classes that handle console menu actions.

Serbian version: [README-serbian.md](README-serbian.md)

## Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technologies](#technologies)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Credentials](#credentials)
- [Running the Project](#running-the-project)
- [Console Menu](#console-menu)
- [Usage Examples](#usage-examples)
- [Example Output](#example-output)
- [Notes](#notes)
- [License](#license)

## Project Overview

The application uses two database tables:

- `artist`
- `album`

An album belongs to one artist through `album.artist_id`. One artist can have many albums.

Main components:

- Models: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO classes: `ArtistDao`, `AlbumDao`
- Shared JDBC support: `DaoHelpers`, `RowMapper`
- Service: `DiscographyService`
- Console actions: `ArtistMenuActions`, `AlbumMenuActions`, `InputHelpers`
- Entry point: `Main`
- Utility: `DatabaseUtil`

## Features

- Add, show, edit and delete artists
- Show all artists or find an artist by ID
- Filter artists by type or formation year
- Show all albums or the albums of one artist
- Manage the albums of a selected artist through a dedicated submenu
- Add a new album for a selected artist
- Edit an existing album for a selected artist
- Delete an existing album for a selected artist
- Show an artist's discography using separate JDBC queries
- Show albums from a publisher together with their artists using an SQL `JOIN`

## Technologies

- Java 25
- MySQL
- JDBC/MySQL Connector/J
- Maven
- IntelliJ IDEA or another Java IDE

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
        │       ├── Main.java
        │       ├── input_menu/
        │       │   ├── AlbumMenuActions.java
        │       │   ├── ArtistMenuActions.java
        │       │   └── InputHelpers.java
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
            ├── database.sql
            └── db.properties
```

## Prerequisites

- JDK 25
- MySQL Server
- Maven
- MySQL Connector/J through `pom.xml`

## Database Setup

Run `src/main/resources/database.sql` before starting the application.

The script:

- creates the `java-data-access-jpa-perzistencija` database
- recreates the `artist` and `album` tables
- inserts five sample artists
- inserts five sample albums
- adds `ON DELETE CASCADE`, so deleting an artist also deletes that artist's albums

The script deletes existing rows and tables and recreates them.

### Artist table

| Column | Type | Rule |
|---|---|---|
| `id` | `INT` | Primary key and auto-increment |
| `name` | `VARCHAR(255)` | Required |
| `type` | `VARCHAR(10)` | `solo` or `band` |
| `formation_year` | `INT` | Required |
| `dissolution_year` | `INT` | Can be `NULL` |
| `official_site` | `VARCHAR(255)` | Can be `NULL` |

### Album table

| Column | Type | Rule |
|---|---|---|
| `id` | `INT` | Primary key and auto-increment |
| `artist_id` | `INT` | Foreign key to `artist.id` |
| `title` | `VARCHAR(255)` | Required |
| `release_year` | `INT` | Required |
| `publisher` | `VARCHAR(255)` | Required |

## Credentials

The database credentials are read in this order:

1. `DB_USER` environment variable
2. `DB_USER` value in `src/main/resources/db.properties`
3. default username `root`

The password is read in this order:

1. `DB_PASSWORD` environment variable
2. `DB_PASSWORD` value in `src/main/resources/db.properties`
3. empty password

Example `db.properties`:

```properties
DB_USER=root
DB_PASSWORD=
```

Do not commit real database passwords. A local credentials file is not a long-term solution for production credentials.

In IntelliJ IDEA, environment variables can be set with:

```text
Run → Edit Configurations → Environment variables
```

Example:

```text
DB_USER=root;DB_PASSWORD=my-password
```

## Running the Project

1. Start MySQL.
2. Run `src/main/resources/database.sql`.
3. Set credentials in environment variables or `db.properties`.
4. Run `my.Main` from IntelliJ IDEA.

## Console Menu

| Option | Action |
|---|---|
| 1 | Add an artist |
| 2 | Show all artists |
| 3 | Show an artist by ID |
| 4 | Delete an artist |
| 5 | Edit an artist |
| 7 | Filter artists by type |
| 8 | Filter artists by formation year |
| 9 | Manage albums of a selected artist |
| 10 | Show an artist's discography |
| 11 | Show albums of a publisher |
| 12 | Exit |

Option 9 opens a submenu:

| Submenu option | Action |
|---|---|
| 1 | Show the selected artist's albums |
| 2 | Add an album for the selected artist |
| 3 | Edit an album for the selected artist |
| 4 | Delete an album for the selected artist |
| 5 | Back to the main menu |

## Usage Examples

### Get all artists

```java
ArtistDao artistDao = new ArtistDao();
List<Artist> artists = artistDao.getAllArtists();

for (Artist artist : artists) {
    System.out.println(artist);
}
```

### Get albums by artist ID

```java
AlbumDao albumDao = new AlbumDao();
List<Album> albums = albumDao.getAlbumsByArtistId(3);

for (Album album : albums) {
    System.out.println(album);
}
```

### Get an artist's discography

```java
DiscographyService service =
        new DiscographyService(artistDao, albumDao);

Discography discography =
        service.getDiscographyByArtistId(1);

System.out.println(discography);
```

### Get albums from a publisher with their artists

```java
List<AlbumWithArtist> results =
        albumDao.getAlbumsWithArtistsByPublisher("EMI");

for (AlbumWithArtist result : results) {
    System.out.println(result);
}
```

## Example Output

Filter artists by type:

```text
Artist { id = 2, name = 'Adele', type = 'solo', formationYear = 2006, dissolutionYear = null, officialSite = 'https://www.adele.com' }
Artist { id = 4, name = 'Sia', type = 'solo', formationYear = 1999, dissolutionYear = null, officialSite = 'https://www.sia.net' }
```

Artist discography:

```text
Discography {
    artist = Artist { id = 1, name = 'Pink Floyd', type = 'band', formationYear = 1965, dissolutionYear = 2014, officialSite = 'https://www.pinkfloyd.com' }
    albums =
        Album { id = 1, artistId = 1, title = 'The Dark Side of the Moon', releaseYear = 1973, publisher = 'Harvest' }
}
```

Albums from publisher `EMI`:

```text
AlbumWithArtist  {
    artist = Artist { id = 5, name = 'Queen', type = 'band', formationYear = 1970, dissolutionYear = 2018, officialSite = 'https://www.queenonline.com' }
    album =
        Album { id = 5, artistId = 5, title = 'A Night at the Opera', releaseYear = 1975, publisher = 'EMI' }
}
```

## Notes

- This is an educational JDBC project and does not use Hibernate or JPA.
- SQL parameters are passed through `PreparedStatement`.
- `DaoHelpers.executeQuery` maps each `ResultSet` row using a `RowMapper`.
- The discography is built from two DAO queries and combined in Java.
- Album edit and delete operations verify that the selected album belongs to the selected artist.
- DAO exceptions are converted to `RuntimeException` values and handled by the console menu.
- Database credentials should not be committed as real passwords.

## License

Personal learning project. All rights reserved.