# Java JDBC Project - Artists and Albums

Ovaj projekat demonstrira rad sa MySQL bazom podataka koristeći Java JDBC bez ORM alata. U fokusu su:
- CRUD operacije za tabelu `artist`
- CRUD operacije za tabelu `album`
- ručno povezivanje između `artist` i `album` tabela
- `DAO` sloj i `Service` sloj
- `RowMapper` pristup za mapiranje `ResultSet` u Java objekte

## Sadržaj

- [Opis projekta](#opis-projekta)
- [Tehnologije](#tehnologije)
- [Struktura projekta](#struktura-projekta)
- [Preduvjeti](#preduvjeti)
- [Podešavanje baze podataka](#podešavanje-baze-podataka)
- [Pokretanje projekta](#pokretanje-projekta)
- [Primer korišćenja](#primer-korišćenja)
- [Napomene](#napomene)

## Opis projekta

Projekat prikazuje kako se u Javi radi pristup SQL bazi pomoću JDBC-a, bez framework-a kao što su Hibernate ili JPA. Fokus je na:
- modelima (`Artist`, `Album`, `Discography`, `AlbumWithArtist`)
- DAO klasama (`ArtistDao`, `AlbumDao`)
- servisnom sloju (`DiscographyService`)
- ručnom mapiranju rezultata iz baze u Java objekte

Posebno je obrađeno i povezivanje između izvođača i albuma:
- jedan artist može imati više albuma
- album sadrži `artist_id`
- diskografija se gradi ručno preko više JDBC upita ili jednog JOIN upita

## Tehnologije

- Java
- MySQL
- JDBC
- IntelliJ IDEA / Eclipse / bilo koji Java IDE

## Struktura projekta

```text
src/
├── main/
│   └── java/
│       ├── my/
│       │   ├── Main.java
│       │   ├── dao/
│       │   │   ├── AlbumDao.java
│       │   │   ├── ArtistDao.java
│       │   │   ├── DaoHelpers.java
│       │   │   └── RowMapper.java
│       │   ├── model/
│       │   │   ├── Album.java
│       │   │   ├── Artist.java
│       │   │   ├── AlbumWithArtist.java
│       │   │   ├── Discography.java
│       │   ├── service/
│       │   │   └── DiscographyService.java
│       │   └── util/
│       │       └── DatabaseUtil.java
│   └── resources/
│       └── database.sql
```

## Preduslovi

Za pokretanje projekta potrebno je:
- Javu 25 ili kompatibilnu verziju
- MySQL Server
- MySQL JDBC driver
- IDE (po izboru, npr. IntelliJ IDEA)

## Funkcionalnosti

- CRUD operacije za izvođače i albume.
- Prikaz svih izvođača, izvođača po ID-u, solo izvođača i izvođača formiranih posle zadate godine.
- Prikaz diskografije izvođača po ID-u. Podaci o izvođaču i albumima povezuju se ručno pomoću odvojenih JDBC upita.
- Prikaz albuma određene izdavačke kuće zajedno sa pripadajućim izvođačima pomoću SQL `JOIN` upita.
- Rezultati se mapiraju u Java objekte; aplikacija ne koristi ORM.

## Baza podataka

SQL skripta za kreiranje baze i tabela nalazi se u `src/main/resources/database.sql`.
Pokrenite je pre pokretanja aplikacije. U `DatabaseUtil.java` podesite lokalne podatke za konekciju; nemojte commit-ovati stvarnu lozinku.

## Podešavanje baze podataka

U datoteci `DatabaseUtil.java` definišem konekcioni string:

```java
private static final String DB_NAME = "java-data-access-jpa-perzistencija";
private static final String URL =
        "jdbc:mysql://localhost:3306/" + DB_NAME + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String USER = "...";
private static final String PASSWORD = "...";
```

### Primer kreiranja baze

```sql
CREATE DATABASE java_data_access_jpa_perzistencija;
USE java_data_access_jpa_perzistencija;
```

### Primer tabela

```sql
CREATE TABLE artist (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(100),
    formation_year INT,
    dissolution_year INT,
    official_site VARCHAR(255)
);

CREATE TABLE album (
    id INT PRIMARY KEY AUTO_INCREMENT,
    artist_id INT,
    title VARCHAR(255) NOT NULL,
    release_year INT,
    publisher VARCHAR(255),
    FOREIGN KEY (artist_id) REFERENCES artist(id)
);
```

## Pokretanje projekta

1. Uveri se da je MySQL server pokrenut.
2. Kreiraj bazu i tabele prema gornjim SQL komandom.
3. U `DatabaseUtil.java` postavi korisničko ime, lozinku i naziv baze.
4. Pokreni `Main.java`.

## Primer korišćenja

### Prikaz svih izvođača

```java
ArtistDao artistDao = new ArtistDao();
List<Artist> artists = artistDao.getAllArtists();
for (Artist artist : artists) {
    System.out.println(artist);
}
```

### Prikaz albuma po ID-u izvođača

```java
AlbumDao albumDao = new AlbumDao();
List<Album> albums = albumDao.getAlbumsByArtistId(3);
for (Album album : albums) {
    System.out.println(album);
}
```

### Prikaz diskografije po ID-u izvođača

```java
DiscographyService discographyService = new DiscographyService();
Discography discography = discographyService.getDiscographyByArtistId(1);
System.out.println(discography);
```

### Prikaz albuma određene izdavačke kuće zajedno sa izvođačima

```java
List<AlbumWithArtist> result = discographyService.getAlbumWithArtist("EMI");
for (AlbumWithArtist item : result) {
    System.out.println(item);
}
```

## Napomene

- Ovaj projekat je edukativnog karaktera i služi za učenje JDBC pristupa.
- `JOIN` se koristi kada želimo da odmah dobijemo album i njegovog izvođača u jednom rezultatu.
- Za diskografiju jednog izvođača koristi se ručno povezivanje `Artist + List<Album>`.
- Ovaj projekat ne koristi Hibernate, JPA, Spring ili bilo koji ORM alat.

## Licenca

Ovaj projekat je namenjen za učenje i razvoj.

## Primer izlaza

Ispod je primer izlaza aplikacije za operacije čitanja. Unos, izmena i brisanje nisu uključeni u ovaj primer, jer menjaju podatke u bazi.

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
