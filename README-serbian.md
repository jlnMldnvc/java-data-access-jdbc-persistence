# Izvođači i albumi: Java JDBC projekat

Konzolna aplikacija koja upravlja muzičkim izvođačima i njihovim albumima u MySQL bazi. Koristi čist JDBC (bez ORM alata), DAO sloj, mali servisni sloj i `RowMapper` koji pretvara redove iz baze u Java objekte.

English version: [README.md](README.md)

## Sadržaj

- [Opis projekta](#opis-projekta)
- [Poreklo](#poreklo)
- [Funkcionalnosti](#funkcionalnosti)
- [Tehnologije](#tehnologije)
- [Struktura projekta](#struktura-projekta)
- [Preduslovi](#preduslovi)
- [Podešavanje baze podataka](#podešavanje-baze-podataka)
- [Pokretanje projekta](#pokretanje-projekta)
- [Konzolni meni](#konzolni-meni)
- [Primeri korišćenja](#primeri-korišćenja)
- [Primer izlaza](#primer-izlaza)
- [Napomene](#napomene)
- [Licenca](#licenca)

## Opis projekta

Program čita i menja dve tabele, `artist` i `album`. Album pripada jednom izvođaču (`album.artist_id`), a jedan izvođač može imati više albuma.

Glavne klase:

- Modeli: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO klase: `ArtistDao`, `AlbumDao`, sa zajedničkim kodom u `DaoHelpers`
- `RowMapper<T>`: funkcionalni interfejs koji jedan red iz `ResultSet`-a mapira u objekat tipa `T`
- Servis: `DiscographyService`
- Konzolne klase: `Main` (meni), `ArtistCRUD` i `AlbumCRUD` (po jedna metoda za svaku opciju menija), `InputHelpers` (čita i proverava unos korisnika)
- Konzolne klase: `ArtistCRUD` i `AlbumCRUD` (akcije iz menija) i `InputHelpers` (čita i proverava unos korisnika)
- Pomoćna klasa: `DatabaseUtil` (pravi JDBC konekciju)

## Poreklo

Ovo je moja sopstvena implementacija vežbe za JDBC (izvođači i albumi, CRUD, diskografija, upit po izdavaču). Zahtevi potiču iz te vežbe. Kod, struktura i ovaj README su moj rad.

Ranije, jednostavnije verzije koda namerno su ostavljene pod komentarom (na primer prve verzije upita bez `RowMapper`-a). Tako se vidi kako je rešenje raslo korak po korak.

## Funkcionalnosti

- Dodavanje, prikaz, izmena i brisanje izvođača
- Prikaz svih izvođača ili jednog izvođača po ID-u
- Filtriranje izvođača po tipu (`solo` ili `band`) ili po godini formiranja (formirani posle zadate godine)
- Prikaz svih albuma ili albuma jednog izvođača
- Prikaz diskografije izvođača. Izvođač i albumi se čitaju odvojenim JDBC upitima i spajaju u Javi
- Prikaz svih albuma jedne izdavačke kuće zajedno sa izvođačima, jednim SQL `JOIN` upitom
- Redovi se mapiraju u Java objekte (`Artist`, `Album`). Aplikacija nikada ne ispisuje `ResultSet` direktno

`AlbumDao` ima i metode za unos, izmenu i brisanje albuma, ali ih konzolni meni ne koristi (meni samo čita albume).

## Tehnologije

- Java 25
- MySQL
- JDBC (MySQL Connector/J)
- Maven
- IntelliJ IDEA (ili drugi Java IDE)

`Main.java` koristi uvoz modula `import module java.base;`, što zahteva Javu 25.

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

## Preduslovi

- JDK 25
- MySQL Server
- Maven (dolazi uz IntelliJ IDEA)
- MySQL Connector/J (dodat kao zavisnost u `pom.xml`)

## Podešavanje baze podataka

Skripta `src/main/resources/database.sql` kreira bazu `java-data-access-jpa-perzistencija` i obe tabele i ubacuje nekoliko test redova (5 izvođača, 5 albuma). Skripta briše i ponovo pravi tabele, pa njeno pokretanje vraća podatke na početno stanje.

| Tabela | Kolone |
|---|---|
| `artist` | `id`, `name`, `type` (`solo` ili `band`), `formation_year`, `dissolution_year` (može biti prazno), `official_site` (može biti prazno) |
| `album` | `id`, `artist_id` (strani ključ ka `artist`), `title`, `release_year`, `publisher` |

Kada obrišeš izvođača, brišu se i njegovi albumi (`ON DELETE CASCADE`).

Podešavanja konekcije nalaze se u `DatabaseUtil.java`:

```java
private static final String DB_NAME = "java-data-access-jpa-perzistencija";
private static final String URL =
        "jdbc:mysql://localhost:3306/" + DB_NAME
                + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String USER = "...";      // tvoj lokalni MySQL korisnik
private static final String PASSWORD = "...";  // tvoja lokalna MySQL lozinka
```

Ime baze mora biti isto u skripti i u `DatabaseUtil.java`. Ne objavljuj stvarnu lozinku u repozitorijumu.

## Pokretanje projekta

1. Pokreni MySQL server.
2. Izvrši `src/main/resources/database.sql`.
3. U `DatabaseUtil.java` podesi `USER` i `PASSWORD`.
4. Pokreni `Main.java` iz IDE-a.

## Konzolni meni

| Opcija | Akcija |
|---|---|
| 1 | Dodaj novog izvođača (traži ime, tip, godine i zvanični sajt) |
| 2 | Prikaži sve izvođače |
| 3 | Prikaži izvođača po ID-u |
| 4 | Obriši izvođača (brišu se i njegovi albumi) |
| 5 | Izmeni izvođača |
| 6 | Prikaži sve albume |
| 7 | Filtriraj izvođače po tipu |
| 8 | Filtriraj izvođače po godini formiranja |
| 9 | Prikaži albume jednog izvođača |
| 10 | Prikaži diskografiju izvođača |
| 11 | Prikaži albume izdavačke kuće zajedno sa izvođačima |
| 12 | Izlaz |

Program traži ID, tip, godinu ili izdavača kada mu zatreba. Pri izmeni izvođača ostavi vrednost praznom da zadržiš staru. Za godinu raspada i sajt unesi `null` da obrišeš vrednost.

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
DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
Discography discography = discographyService.getDiscographyByArtistId(1);

System.out.println(discography);
```

### Prikaz albuma izdavačke kuće zajedno sa izvođačima

```java
List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher("EMI");

for (AlbumWithArtist result : results) {
    System.out.println(result);
}
```

## Primer izlaza

Izlaz ispod koristi test podatke iz `database.sql`. Operacije koje menjaju podatke (dodavanje, izmena, brisanje) nisu prikazane.

Filtriranje izvođača po tipu (`solo`):

```text
Artists where type is 'solo':
Artist { id = 2, name = 'Adele', type = 'solo', formationYear = 2006, dissolutionYear = null, officialSite = 'https://www.adele.com' }
Artist { id = 4, name = 'Sia', type = 'solo', formationYear = 1999, dissolutionYear = null, officialSite = 'https://www.sia.net' }
```

Diskografija izvođača sa ID-jem 1:

```text
Discography {
    artist = Artist { id = 1, name = 'Pink Floyd', type = 'band', formationYear = 1965, dissolutionYear = 2014, officialSite = 'https://www.pinkfloyd.com' }
    albums =
        [Album { id = 1, artistId = 1, title = 'The Dark Side of the Moon', releaseYear = 1973, publisher = 'Harvest' }]
}
```

Albumi izdavačke kuće `EMI` zajedno sa izvođačima:

```text
AlbumWithArtist  {
    artist = Artist { id = 5, name = 'Queen', type = 'band', formationYear = 1970, dissolutionYear = 2018, officialSite = 'https://www.queenonline.com' }
    album =
        Album { id = 5, artistId = 5, title = 'A Night at the Opera', releaseYear = 1975, publisher = 'EMI' }
}
```

## Napomene

- Ovo je edukativni projekat za učenje JDBC-a. Ne koristi Hibernate, JPA ni bilo koji drugi ORM.
- Diskografija se gradi sa dva upita (`getArtistById` i `getAlbumsByArtistId`) i spaja u Javi. Upit po izdavačkoj kući koristi jedan `JOIN`.
- SQL parametri se uvek prosleđuju preko `PreparedStatement`-a, nikada se ne nadovezuju na tekst upita.
- Unos korisnika se čita i proverava u `InputHelpers`. Ako unos nije ispravan, program ponovo traži unos.
- Svaki poziv DAO klase otvara sopstvenu konekciju ka bazi. To drži kod jednostavnim, ali nije namenjeno pravoj aplikaciji.
- Unos, izmena i brisanje bacaju `RuntimeException` kada poziv baze ne uspe. Meni u `Main` ga hvata i ispisuje kratku poruku, pa program nastavlja da radi. Upiti za čitanje ispisuju grešku u konzoli i vraćaju praznu listu. Prava aplikacija bi sve greške obrađivala na isti način.

## Licenca

Ovo je lični projekat za učenje. Sva prava zadržana.
