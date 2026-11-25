# Artists and Albums: Java JDBC Project

A console application for managing musical artists and their albums in a MySQL database. It uses plain JDBC without an ORM, a DAO layer, a small service layer, and `RowMapper` implementations for converting database rows into Java objects.

Serbian version: [README-serbian.md](README-serbian.md)

## Contents

- [Project Overview](#project-overview)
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

The application uses two tables:

- `artist`
- `album`

Each album has an `artist_id` foreign key referencing an artist.

Main components:

- Models: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO classes: `ArtistDao`, `AlbumDao`
- Shared JDBC support: `DaoHelpers`, `RowMapper`
- Service: `DiscographyService`
- Console actions: `ArtistMenuActions`, `AlbumMenuActions`, `InputHelpers`
- Entry point: `Main`
- Connection utility: `DatabaseUtil`

## Features

- Add, show, edit and delete artists
- Show all artists or find an artist by ID
- Filter artists by type or formation year
- Manage albums belonging to a selected artist through a submenu
- Add, show, edit and delete albums
- Prevent editing or deleting an album that belongs to another artist
- Check that an album's release year is not earlier than the artist's formation year
- Show an artist's discography
- Show albums of a publisher together with their artists using an SQL `JOIN`
- Validate user input and repeat invalid prompts

## Technologies

- Java 25
- MySQL
- JDBC and MySQL Connector/J
- Maven
- IntelliJ IDEA or another Java IDE

## Project Structure

```text
java-data-access-jdbc-persistence/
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
            ├── db.properties
            └── db.properties.example
```

## Prerequisites

- JDK 25
- MySQL Server
- Maven
- MySQL Connector/J dependency in `pom.xml`

## Database Setup

Run:

```text
src/main/resources/database.sql
```

The script creates the database:

```text
java-data-access-jpa-perzistencija
```

It also recreates the `artist` and `album` tables and inserts sample data.

Deleting an artist automatically deletes their albums through:

```sql
ON DELETE CASCADE
```

### Artist table

| Column | Type | Required |
|---|---|---|
| `id` | `INT` | Yes |
| `name` | `VARCHAR(255)` | Yes |
| `type` | `VARCHAR(10)` | Yes |
| `formation_year` | `INT` | Yes |
| `dissolution_year` | `INT` | No |
| `official_site` | `VARCHAR(255)` | No |

### Album table

| Column | Type | Required |
|---|---|---|
| `id` | `INT` | Yes |
| `artist_id` | `INT` | Yes |
| `title` | `VARCHAR(255)` | Yes |
| `release_year` | `INT` | Yes |
| `publisher` | `VARCHAR(255)` | Yes |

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
| 3 | Show discography |
| 4 | Exit |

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
| 8 | Back |

### Album submenu

| Option | Action |
|---|---|
| 1 | Choose an artist and manage their albums |
| 2 | Show albums from a publisher |
| 3 | Back |

After choosing an artist, an album CRUD submenu is displayed:

| Submenu option | Action |
|---|---|
| 1 | Show the artist's albums |
| 2 | Add album |
| 3 | Edit album |
| 4 | Delete album |
| 5 | Back |

## Usage Examples

### Show all artists

```java
ArtistDao artistDao = new ArtistDao();
List<Artist> artists = artistDao.getAllArtists();

for (Artist artist : artists) {
    System.out.println(artist);
}
```

### Show one artist's albums

```java
AlbumDao albumDao = new AlbumDao();
List<Album> albums = albumDao.getAlbumsByArtistId(3);

for (Album album : albums) {
    System.out.println(album);
}
```

### Show an artist's discography

```java
DiscographyService service =
        new DiscographyService(artistDao, albumDao);

Discography discography =
        service.getDiscographyByArtistId(1);

System.out.println(discography);
```

## Notes

- This is an educational JDBC project and does not use Hibernate, JPA or another ORM.
- SQL parameters are passed through `PreparedStatement`, never concatenated into SQL text.
- `DaoHelpers.executeQuery` maps each `ResultSet` row using `RowMapper`.
- The discography is built from two DAO queries and combined in Java.
- Album editing and deletion verify that the album belongs to the selected artist.
- Album insert and edit operations verify that the release year is not earlier than the artist's formation year.
- DAO exceptions are converted to `RuntimeException` and handled by the console menu.
- Real passwords should not be committed to the repository.

## License

Personal learning project. All rights reserved.