# Izvođači i albumi: Java JDBC projekat

Konzolna aplikacija koja upravlja muzičkim izvođačima i njihovim albumima u MySQL bazi. Koristi JDBC bez ORM alata, DAO sloj, mali servisni sloj i `RowMapper` koji redove iz baze pretvara u Java objekte.

English version: [README.md](README.md)

## Sadržaj

- [Opis projekta](#opis-projekta)
- [Funkcionalnosti](#funkcionalnosti)
- [Tehnologije](#tehnologije)
- [Struktura projekta](#struktura-projekta)
- [Preduslovi](#preduslovi)
- [Podešavanje baze podataka](#podešavanje-baze-podataka)
- [Podaci za prijavu](#podaci-za-prijavu)
- [Pokretanje projekta](#pokretanje-projekta)
- [Konzolni meni](#konzolni-meni)
- [Primeri korišćenja](#primeri-korišćenja)
- [Primer izlaza](#primer-izlaza)
- [Napomene](#napomene)
- [Licenca](#licenca)

## Opis projekta

Aplikacija koristi dve tabele:

- `artist`
- `album`

Album pripada jednom izvođaču preko `album.artist_id`, a jedan izvođač može imati više albuma.

Glavne komponente:

- Modeli: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO klase: `ArtistDao`, `AlbumDao`
- Zajednički JDBC kod: `DaoHelpers`, `RowMapper`
- Servis: `DiscographyService`
- Konzolne klase: `ArtistMenuActions`, `AlbumMenuActions`, `InputHelpers`
- Ulazna tačka: `Main`
- Pomoćna klasa: `DatabaseUtil`

## Funkcionalnosti

- Dodavanje, prikaz, izmena i brisanje izvođača
- Prikaz svih izvođača ili jednog izvođača po ID-u
- Filtriranje izvođača po tipu ili godini formiranja
- Prikaz svih albuma ili albuma jednog izvođača
- Upravljanje albumima izabranog izvođača kroz poseban podmeni
- Dodavanje novog albuma izabranom izvođaču
- Izmena postojećeg albuma izabranog izvođača
- Brisanje postojećeg albuma izabranog izvođača
- Prikaz diskografije izvođača pomoću odvojenih JDBC upita
- Prikaz albuma jedne izdavačke kuće zajedno sa izvođačem pomoću SQL `JOIN` upita

## Tehnologije

- Java 25
- MySQL
- JDBC/MySQL Connector/J
- Maven
- IntelliJ IDEA ili drugi Java IDE

## Struktura projekta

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

## Preduslovi

- JDK 25
- MySQL Server
- Maven
- MySQL Connector/J definisan u `pom.xml`

## Podešavanje baze podataka

Pokreni fajl `src/main/resources/database.sql` pre pokretanja aplikacije.

Skripta:

- kreira bazu `java-data-access-jpa-perzistencija`
- ponovo kreira tabele `artist` i `album`
- ubacuje pet test izvođača
- ubacuje pet test albuma
- dodaje `ON DELETE CASCADE`, pa brisanje izvođača briše i njegove albume

Skripta briše postojeće tabele i podatke i ponovo ih kreira.

### Tabela `artist`

| Kolona | Tip | Pravilo |
|---|---|---|
| `id` | `INT` | Primarni ključ i auto-increment |
| `name` | `VARCHAR(255)` | Obavezno |
| `type` | `VARCHAR(10)` | `solo` ili `band` |
| `formation_year` | `INT` | Obavezno |
| `dissolution_year` | `INT` | Može biti `NULL` |
| `official_site` | `VARCHAR(255)` | Može biti `NULL` |

### Tabela `album`

| Kolona | Tip | Pravilo |
|---|---|---|
| `id` | `INT` | Primarni ključ i auto-increment |
| `artist_id` | `INT` | Strani ključ ka `artist.id` |
| `title` | `VARCHAR(255)` | Obavezno |
| `release_year` | `INT` | Obavezno |
| `publisher` | `VARCHAR(255)` | Obavezno |

## Podaci za prijavu

Podaci za konekciju čitaju se ovim redosledom:

1. environment varijabla `DB_USER`
2. vrednost `DB_USER` iz `src/main/resources/db.properties`
3. podrazumevano korisničko ime `root`

Lozinka se čita ovim redosledom:

1. environment varijabla `DB_PASSWORD`
2. vrednost `DB_PASSWORD` iz `src/main/resources/db.properties`
3. prazan string

Primer `db.properties`:

```properties
DB_USER=root
DB_PASSWORD=
```

Nemoj postavljati stvarnu lozinku u javni repozitorijum. U produkcionom projektu treba koristiti tajni menadžer ili environment varijable.

U IntelliJ IDEA, environment varijable se mogu podesiti preko:

```text
Run → Edit Configurations → Environment variables
```

Primer:

```text
DB_USER=root;DB_PASSWORD=my-password
```

## Pokretanje projekta

1. Pokreni MySQL server.
2. Izvrši `src/main/resources/database.sql`.
3. Podesi podatke u environment varijablama ili u `db.properties`.
4. Pokreni `my.Main` iz IntelliJ IDEA-e.

## Konzolni meni

| Opcija | Akcija |
|---|---|
| 1 | Dodaj izvođača |
| 2 | Prikaži sve izvođače |
| 3 | Prikaži izvođača po ID-u |
| 4 | Obriši izvođača |
| 5 | Izmeni izvođača |
| 7 | Filtriraj izvođače po tipu |
| 8 | Filtriraj izvođače po godini formiranja |
| 9 | Upravljaj albumima izabranog izvođača |
| 10 | Prikaži diskografiju izvođača |
| 11 | Prikaži albume izdavačke kuće |
| 12 | Izlaz |

Opcija 9 otvara podmeni:

| Opcija podmenija | Akcija |
|---|---|
| 1 | Prikaži albume izabranog izvođača |
| 2 | Dodaj album izabranom izvođaču |
| 3 | Izmeni album izabranog izvođača |
| 4 | Obriši album izabranog izvođača |
| 5 | Nazad u glavni meni |

## Primeri korišćenja

### Prikaz svih izvođača

```java
ArtistDao artistDao = new ArtistDao();
List<Artist> artists = artistDao.getAllArtists();

for (Artist artist : artists) {
    System.out.println(artist);
}
```

### Prikaz albuma jednog izvođača

```java
AlbumDao albumDao = new AlbumDao();
List<Album> albums = albumDao.getAlbumsByArtistId(3);

for (Album album : albums) {
    System.out.println(album);
}
```

### Prikaz diskografije izvođača

```java
DiscographyService service =
        new DiscographyService(artistDao, albumDao);

Discography discography =
        service.getDiscographyByArtistId(1);

System.out.println(discography);
```

### Prikaz albuma izdavačke kuće zajedno sa izvođačima

```java
List<AlbumWithArtist> results =
        albumDao.getAlbumsWithArtistsByPublisher("EMI");

for (AlbumWithArtist result : results) {
    System.out.println(result);
}
```

## Primer izlaza

Prikaz izvođača tipa `solo`:

```text
Artist { id = 2, name = 'Adele', type = 'solo', formationYear = 2006, dissolutionYear = null, officialSite = 'https://www.adele.com' }
Artist { id = 4, name = 'Sia', type = 'solo', formationYear = 1999, dissolutionYear = null, officialSite = 'https://www.sia.net' }
```

Diskografija izvođača:

```text
Discography {
    artist = Artist { id = 1, name = 'Pink Floyd', type = 'band', formationYear = 1965, dissolutionYear = 2014, officialSite = '1983? no, officialSite = 'https://www.pinkfloyd.com' }
    albums =
        Album { id = 1, artistId = 1, title = 'The Dark Side of the Moon', releaseYear = 1973, publisher = 'Harvest' }
}
```

Izdavačka kuća `EMI`:

```text
AlbumWithArtist  {
    artist = Artist { id = 5, name = 'Queen', type = 'band', formationYear = 1970, dissolutionYear = 2018, officialSite = 'https://www.queenonline.com' }
    album =
        Album { id = 5, artistId = 5, title = 'A Night at the Opera', releaseYear = 1975, publisher = 'EMI' }
}
```

## Napomene

- Ovo je edukativni JDBC projekat i ne koristi Hibernate ni JPA.
- SQL parametri se prosleđuju kroz `PreparedStatement`.
- `DaoHelpers.executeQuery` mapira svaki red iz `ResultSet`-a pomoću `RowMapper`-a.
- Diskografija se gradi iz dva DAO upita i spaja u Javi.
- Izmena i brisanje albuma proveravaju da izabrani album pripada izabranom izvođaču.
- Izuzeci iz DAO sloja se pretvaraju u `RuntimeException` i obrađuju u konzolnom meniju.
- Stvarne lozinke ne treba postavljati u fajl ili repozitorijum.

## Licenca

Lični projekat za učenje. Sva prava zadržana.