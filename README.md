# Artists and Albums: Java JDBC Project

A console application for managing musical artists and their albums in a MySQL database. It uses plain JDBC without an ORM, a DAO layer, a small service layer, and `RowMapper` implementations for converting database rows into Java objects.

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
- [Example Output](#example-output)
- [Validation](#validation)
- [Notes](#notes)
- [License](#license)
- [Acknowledgments](#acknowledgments)

## Project Overview

The program reads and changes two tables, `artist` and `album`. An album belongs to one artist (`album.artist_id`), and one artist can have many albums.

Main components:

- Models: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO classes: `ArtistDao`, `AlbumDao`, with shared code in `DaoHelpers`
- `RowMapper<T>`: a functional interface that maps one `ResultSet` row to an object of type `T`
- Services: `ArtistValidator`, `AlbumValidator`, `DiscographyService`
- Console layer: `Menu` is a generic menu; `ArtistMenu` and `AlbumMenu` handle menu actions; `ConsoleIO` reads and validates basic user input
- Entry point: `Main` (menu)
- Connection utility: `DatabaseUtil` (creates the JDBC connection)

## Origin

This is my implementation of a JDBC practice exercise. I used AI assistance as a learning and review tool, then reviewed, tested, and adapted the final code and documentation.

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
- Validate basic input such as required text, menu choices, positive numbers and artist type. Some business-rule validation failures cancel the current operation.
- Rows are mapped to Java objects (`Artist`, `Album`). The application never prints a `ResultSet` directly
- Generic reusable menu built with `Menu` and `Menu.item(label, action)`
- Typed artist types represented by `ArtistType` (`SOLO`, `BAND`)
- Separate album and artist validators
- Validation of existing albums before changing an artist
- Generated IDs for newly inserted artists and albums
- Custom `DataAccessException` for database errors
- Empty-list messages through `ConsoleIO.printAll()`
- Input ranges and optional/clearable values through `ConsoleIO`
- Ask for confirmation before deleting an artist or an album
- Quiet exit when the console input ends (Ctrl+D)

## Technologies

- Java 25
- MySQL
- JDBC and MySQL Connector/J
- Maven
- IntelliJ IDEA or another Java IDE

## Project Structure

```text
<project-root>/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   ├── Main.java
        │   ├── console/
        │   │   ├── AlbumMenu.java
        │   │   ├── ArtistMenu.java
        │   │   ├── ConsoleIO.java
        │   │   ├── InputClosedException.java
        │   │   └── Menu.java
        │   ├── dao/
        │   │   ├── AlbumDao.java
        │   │   ├── ArtistDao.java
        │   │   ├── DaoHelpers.java
        │   │   ├── DataAccessException.java
        │   │   └── RowMapper.java
        │   ├── model/
        │   │   ├── Album.java
        │   │   ├── AlbumWithArtist.java
        │   │   ├── Artist.java
        │   │   ├── ArtistType.java
        │   │   └── Discography.java
        │   ├── service/
        │   │   ├── AlbumValidator.java
        │   │   ├── ArtistValidator.java
        │   │   └── DiscographyService.java
        │   └── util/
        │       └── DatabaseUtil.java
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

`DatabaseUtil` reads credentials from environment variables first, then from a local `db.properties` file, and finally uses the configured defaults. See `DatabaseUtil.java` for the connection URL and fallback behavior.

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

Create `src/main/resources/db.properties` locally. This file is ignored by `.gitignore`; commit only `db.properties.example`.

## Running the Project

1. Start MySQL Server.
2. Run `src/main/resources/database.sql`.
3. Set `DB_USER` and `DB_PASSWORD`, or create a local `db.properties`.
4. Run `Main` from IntelliJ IDEA.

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
| 3 | Show albums by publisher with artist details (`JOIN`) |
| 0 | Back to the main menu |

After choosing an artist, the album submenu provides:

| Option | Action |
|---|---|
| 1 | Show the selected artist's albums |
| 2 | Add an album |
| 3 | Edit an album |
| 4 | Delete an album |
| 0 | Back to the album menu |

The program asks for the ID, type, year or publisher when it needs it. When editing an artist, leave a field blank to keep its current value. Enter `null` for the official website or the dissolution year to clear it (a cleared dissolution year means the artist is still active). Deleting an artist or an album asks for a `yes`/`no` confirmation first.

## Validation

### Artist validation

- Name is required and cannot exceed 150 characters
- Type is required
- Formation year must be between 1900 and the current year
- Dissolution year cannot be earlier than formation year
- Dissolution year cannot be in the future
- Official website cannot exceed 255 characters
- Existing albums are checked before artist changes are saved

### Album validation

- Title is required and cannot exceed 180 characters
- Publisher is required and cannot exceed 150 characters
- Release year cannot be later than the next year
- Release year cannot be earlier than the artist formation year
- Release year cannot be later than the artist dissolution year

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
int artistId = consoleIO.readPositiveInt("Enter artist ID:");
List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
albums.forEach(System.out::println);
```

### Show an artist's discography

```java
DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
int artistId = consoleIO.readPositiveInt("Enter artist ID:");
Optional<Discography> discographyByArtistId = discographyService.getDiscographyByArtistId(artistId);
discographyByArtistId.ifPresent(System.out::println);
```

### Get the albums of a publisher together with their artists

```java
Scanner scanner = new Scanner(System.in);
ConsoleIO consoleIO = new ConsoleIO(scanner);
String publisher = consoleIO.readRequiredText("Enter publisher:");
List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher(publisher);
results.forEach(System.out::println);
```

## Example Output

The output below uses the test data from `database.sql`. Operations that change data (add, edit, delete) are not shown.

Filter artists by type (`solo`):

```text
Artist { id = 2, name = 'Adele', type = 'solo', formationYear = 2006, dissolutionYear = active, officialSite = 'https://www.adele.com' }
Artist { id = 4, name = 'Sia', type = 'solo', formationYear = 1999, dissolutionYear = active, officialSite = 'https://www.sia.net' }
```

Discography of the artist with ID 1:

```text
Discography {
	artist = Artist { id = 1, name = 'Pink Floyd', type = 'band', formationYear = 1965, dissolutionYear = 2014, officialSite = 'https://www.pinkfloyd.com' }
	albums =
		Album { id = 1, artistId = 1, title = 'The Dark Side of the Moon', releaseYear = 1973, publisher = 'Harvest' }
}
```

Albums of the publisher `EMI` with their artists:

```text
AlbumWithArtist {
	artist = Artist { id = 5, name = 'Queen', type = 'band', formationYear = 1970, dissolutionYear = active, officialSite = 'https://www.queenonline.com' }
	album = Album { id = 5, artistId = 5, title = 'A Night at the Opera', releaseYear = 1975, publisher = 'EMI' }
}
```

## Notes

- This is an educational JDBC project and does not use Hibernate, JPA or another ORM.
- SQL parameters are passed through `PreparedStatement`, never concatenated into SQL text.
- `DaoHelpers.executeQuery` maps each `ResultSet` row using `RowMapper`.
- The discography is built with two DAO queries (`getArtistById` and `getAlbumsByArtistId`) and combined in Java. The publisher query uses one `JOIN`.
- Album editing and deletion verify that the album belongs to the selected artist.
- Album insert and edit operations check that the release year falls within the artist's formation and dissolution years, when a dissolution year is set.
- Read and write DAO operations convert SQL errors to `DataAccessException`. The menus catch these exceptions and display an error message.
- Real passwords should not be committed to the repository.
- `ConsoleIO` validates basic input such as required text, menu choices, positive numbers and artist type. Some business-rule validation failures cancel the current operation.
- Every DAO call opens its own database connection. This keeps the code simple, but it is not meant for a real application.
- DAO methods wrap SQL failures in `DataAccessException`
- `Menu.run()` handles `DataAccessException` and prints a database error
- `Main.run()` handles unexpected runtime errors
- `ArtistValidator.validateAgainstAlbums()` prevents artist changes that would invalidate existing albums
- `Discography` uses an immutable copy of its album list
- `ArtistType` is used instead of plain strings for artist types
- No real database credentials should be committed

## License

This is a personal learning project. All rights reserved.

## Acknowledgments

This project was developed independently as a Java JDBC exercise. AI assistance was used for code review, debugging, documentation, and implementation suggestions. The final code was reviewed and adapted by me.

I used GitHub Copilot (and Claude, ChatGPT) as an AI assistant for code review and README/documentation suggestions. I reviewed, tested, and modified all final implementation decisions.
 
