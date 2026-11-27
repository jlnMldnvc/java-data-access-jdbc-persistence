# Artists and Albums: Java JDBC Project

A console application for managing musical artists and their albums in a MySQL database. It uses plain JDBC without an ORM, a DAO layer, a small service layer, and `RowMapper` implementations for converting database rows into Java objects.

Serbian version: [README-serbian.md](README-serbian.md)

## Contents

- [Project Overview](#project-overview)
- [Origin](#origin)
- [Features](#features)
- [Technologies](#technologies)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Connection Settings](#connection-settings)
- [Running the Project](#running-the-project)
- [Console Menu](#console-menu)
- [Usage Examples](#usage-examples)
- [Notes](#notes)
- [License](#license)

## Project Overview

The program reads and changes two tables, `artist` and `album`. An album belongs to one artist (`album.artist_id`), and one artist can have many albums.

Main components:

- Models: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO classes: `ArtistDao`, `AlbumDao`, with shared code in `DaoHelpers`
- `RowMapper<T>`: a functional interface that maps one `ResultSet` row to an object of type `T`
- Services: `AlbumService`, `DiscographyService`
- Console actions: `ArtistCRUD` and `AlbumCRUD` (one method for each menu action), `InputHelpers` (reads and checks what the user types)
- Entry point: `Main` (menu)
- Connection utility: `DatabaseUtil` (creates the JDBC connection)

## Origin

This is my own implementation of a JDBC practice exercise (artists and albums, CRUD, discography, publisher query). The requirements come from that exercise. The code, the structure and this README are my own work.

The earlier, simpler versions of the code are kept as comments on purpose (for example, the first versions of the queries that did not use `RowMapper`). This way you can see how the solution grew step by step.

## Features

- Add, show, edit and delete artists
- Show all artists or find an artist by ID
- Filter artists by type (`solo` or `band`) or by formation year (formed after a given year)
- Manage albums belonging to a selected artist through a submenu
- Add, show, edit and delete albums
- Prevent editing or deleting an album that belongs to another artist
- Validate album release years against the selected artist's formation and dissolution years
- Show an artist's discography. The artist and the albums are read with separate JDBC queries and combined in Java
- Show albums of a publisher together with their artists using an SQL `JOIN`
- Validate user input and repeat invalid prompts
- Rows are mapped to Java objects (`Artist`, `Album`). The application never prints a `ResultSet` directly

## Technologies

- Java 25
- MySQL
- JDBC and MySQL Connector/J
- Maven
- IntelliJ IDEA or another Java IDE

`Main.java` uses the module import `import module java.base;`, which needs Java 25.

## Project Structure

```text
<project-root>/
├── pom.xml
├── README.md
├── README-serbian.md
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   └── my/
        │       ├── Main.java
        │       ├── console/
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
        │       │   ├── AlbumService.java
        │       │   └── DiscographyService.java
        │       └── util/
        │           └── DatabaseUtil.java
        └── resources/
            ├── database.sql
            └── db.properties.example
```

## Prerequisites

- JDK 25
- MySQL Server
- Maven (included in IntelliJ IDEA)
- MySQL Connector/J (added as a dependency in `pom.xml`)

## Database Setup

The script `src/main/resources/database.sql` creates the database `java-data-access-jpa-perzistencija` and both tables, and inserts a few test rows (6 artists, 6 albums). The script drops and creates the tables again, so running it resets the data.

| Table | Columns |
|---|---|
| `artist` | `id`, `name`, `type` (`solo` or `band`), `formation_year`, `dissolution_year` (can be empty), `official_site` (can be empty) |
| `album` | `id`, `artist_id` (foreign key to `artist`), `title`, `release_year`, `publisher` |

If you delete an artist, the albums of that artist are deleted too (`ON DELETE CASCADE`).

The connection settings are in `DatabaseUtil.java`:

```java
private static final String DB_NAME = "java-data-access-jpa-perzistencija";
private static final String PORT = "3306";
private static final String URL =
            "jdbc:mysql://localhost:" + PORT + "/" + DB_NAME
                    + "?useSSL=false"
                    + "&serverTimezone=UTC"
                    + "&allowPublicKeyRetrieval=true";
private static final Properties properties = loadProperties();
private static final String USER = System.getenv().getOrDefault("DB_USER", properties.getProperty("DB_USER", "root"));
private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", properties.getProperty("DB_PASSWORD", ""));

private static Properties loadProperties() {
        Properties properties = new Properties();
        InputStream input = DatabaseUtil.class.getClassLoader().getResourceAsStream("db.properties");
        return properties.load(input);
    }
```

The database name must be the same in the script and in `DatabaseUtil.java`. Do not commit your real password to the repository.

### Artist table

| Column | Type | Required |
|---|---|---|
| `id` | `INT AUTO_INCREMENT` | Yes |
| `name` | `VARCHAR(150)` | Yes |
| `type` | `ENUM('solo','band')` | Yes |
| `formation_year` | `INT` | Yes |
| `dissolution_year` | `INT` | No |
| `official_site` | `VARCHAR(255)` | No |

### Album table

| Column | Type | Required |
|---|---|---|
| `id` | `INT AUTO_INCREMENT` | Yes |
| `artist_id` | `INT` | Yes |
| `title` | `VARCHAR(180)` | Yes |
| `release_year` | `INT` | Yes |
| `publisher` | `VARCHAR(150)` | Yes |

> **Warning:** `database.sql` drops and recreates the `album` and `artist` tables. Running it again deletes the existing records in those tables.

## Connection Settings

Credentials are loaded in this order:

1. `DB_USER` or `DB_PASSWORD` environment variables
2. Values from `src/main/resources/db.properties`
3. Default username `root`

Example local `db.properties`:

```properties
DB_USER=enter_your_username
DB_PASSWORD=enter_your_password
```

This file is ignored by `.gitignore`:

```gitignore
db.properties
```

In IntelliJ IDEA, environment variables can be set under:

```text
Run → Edit Configurations → Environment variables
```

Example:

```text
DB_USER=root;DB_PASSWORD=my-password
```

Do not add real database passwords to the repository.

## Running the Project

1. Start MySQL Server.
2. Run `src/main/resources/database.sql`.
3. Set `DB_USER` and `DB_PASSWORD`, or create a local `db.properties`.
4. Run `my.Main` from IntelliJ IDEA.

## Console Menu

### Main menu

| Option | Action |
|---|---|
| 1 | Manage artists |
| 2 | Manage albums |
| 3 | Show an artist's discography |
| 0 | Exit |

### Artist submenu

| Option | Action |
|---|---|
| 1 | Add artist |
| 2 | Show all artists |
| 3 | Show artist by ID |
| 4 | Edit artist |
| 5 | Delete artist |
| 6 | Filter artists by type |
| 7 | Filter artists by formation year |
| 0 | Back to the main menu |

### Album submenu

| Option | Action |
|---|---|
| 1 | Choose an artist and manage their albums |
| 2 | Show all albums |
| 3 | Show albums by publisher |
| 4 | Show albums by publisher with artist details (`JOIN`) |
| 0 | Back to the main menu |

After choosing an artist, the album submenu provides:

| Option | Action |
|---|---|
| 1 | Show the selected artist's albums |
| 2 | Add an album |
| 3 | Edit an album |
| 4 | Delete an album |
| 0 | Back to the album menu |

The program asks for the ID, type, year or publisher when it needs it. While editing an artist, leave a value blank to keep the old one. For the dissolution year and the website, enter `null` to remove the value.

## Usage Examples

### Show all artists

```java
ArtistDao artistDao = new ArtistDao();
List<Artist> artists = artistDao.getAllArtists();
artists.forEach(System.out::println);
```

### Show one artist's albums

```java
AlbumDao albumDao = new AlbumDao();
int artistId = inputHelpers.readPositiveInt("Enter artist ID:");
List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
albums.forEach(System.out::println);
```

### Show an artist's discography

```java
DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
int artistId = inputHelpers.readPositiveInt("Enter artist ID:");
Optional<Discography> discographyByArtistId = discographyService.getDiscographyByArtistId(artistId);
discographyByArtistId.ifPresent(System.out::println);
```

### Get the albums of a publisher together with their artists

```java
Scanner scanner = new Scanner(System.in);
InputHelpers inputHelpers = new InputHelpers(scanner);
String publisher = inputHelpers.readRequiredText("Enter publisher:");
List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher(publisher);
results.forEach(System.out::println);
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

- This is an educational JDBC project and does not use Hibernate, JPA or another ORM.
- SQL parameters are passed through `PreparedStatement`, never concatenated into SQL text.
- `DaoHelpers.executeQuery` maps each `ResultSet` row using `RowMapper`.
- The discography is built with two DAO queries (`getArtistById` and `getAlbumsByArtistId`) and combined in Java. The publisher query uses one `JOIN`.
- Album editing and deletion verify that the album belongs to the selected artist.
- Album insert and edit operations verify that the release year is not earlier than the artist's formation year.
- Inserts, updates and deletes throw a `RuntimeException` when the database call fails. The menu in `Main` catches it and prints a short message, so the program keeps running. Read queries print the error to the console and return an empty list. A real application would handle all errors in the same way.
- Real passwords should not be committed to the repository.
- User input is read and checked in `InputHelpers`. If the input is not valid, the program asks again.
- Every DAO call opens its own database connection. This keeps the code simple, but it is not meant for a real application.

## License

This is a personal learning project. All rights reserved.
