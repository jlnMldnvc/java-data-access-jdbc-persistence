# Izvođači i albumi: Java JDBC projekat

Konzolna aplikacija upravlja izvođačima i njihovim albumima u MySQL bazi. Koristi čisti JDBC bez ORM-a, DAO sloj, mali servisni sloj i `RowMapper` za pretvaranje redova iz baze u Java objekte.

English version: [README.md](README.md)

## Sadržaj

- [Opis projekta](#opis-projekta)
- [Funkcionalnosti](#funkcionalnosti)
- [Tehnologije](#tehnologije)
- [Struktura projekta](#struktura-projekta)
- [Preduslovi](#preduslovi)
- [Podešavanje baze](#podešavanje-baze)
- [Podešavanje konekcije](#podešavanje-konekcije)
- [Pokretanje projekta](#pokretanje-projekta)
- [Konzolni meni](#konzolni-meni)
- [Primeri korišćenja](#primeri-korišćenja)
- [Napomene](#napomene)
- [Licenca](#licenca)

## Opis projekta

Aplikacija koristi dve tabele:

- `artist` - izvođači;
- `album` - albumi.

Svaki album ima strani ključ `artist_id`, kojim je povezan sa izvođačem.

Glavne komponente:

- Modeli: `Artist`, `Album`, `Discography`, `AlbumWithArtist`
- DAO klase: `ArtistDao`, `AlbumDao`
- Zajednički JDBC kod: `DaoHelpers`, `RowMapper`
- Servis: `DiscographyService`
- Konzolne akcije: `ArtistMenuActions`, `AlbumMenuActions`, `InputHelpers`
- Ulazna tačka: `Main`
- Pomoćna klasa za konekciju: `DatabaseUtil`

## Funkcionalnosti

- Dodavanje, prikaz, izmena i brisanje izvođača
- Prikaz svih izvođača ili jednog izvođača po ID-u
- Filtriranje izvođača po tipu i godini formiranja
- Upravljanje albumima izabranog izvođača kroz podmeni
- Dodavanje, prikaz, izmena i brisanje albuma
- Sprečavanje izmene ili brisanja albuma drugog izvođača
- Provera da godina izdanja albuma nije ranija od godine formiranja izvođača
- Prikaz diskografije izvođača
- Prikaz albuma jedne izdavačke kuće zajedno sa izvođačima pomoću SQL `JOIN` upita
- Čitanje korisničkog unosa i ponavljanje unosa ako nije ispravan

## Tehnologije

- Java 25
- MySQL
- JDBC i MySQL Connector/J
- Maven
- IntelliJ IDEA ili drugi Java IDE

## Struktura projekta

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

## Preduslovi

- JDK 25
- MySQL Server
- Maven
- MySQL Connector/J definisan u `pom.xml`

## Podešavanje baze

Izvršite skriptu:

```text
src/main/resources/database.sql
```

Skripta kreira bazu:

```text
java-data-access-jpa-perzistencija
```

Zatim briše i ponovo kreira tabele `artist` i `album` i ubacuje test podatke.

Brisanje izvođača automatski briše njegove albume zahvaljujući:

```sql
ON DELETE CASCADE
```

### Tabela `artist`

| Kolona | Tip | Obavezna |
|---|---|---|
| `id` | `INT` | Da |
| `name` | `VARCHAR(255)` | Da |
| `type` | `VARCHAR(10)` | Da |
| `formation_year` | `INT` | Da |
| `dissolution_year` | `INT` | Ne |
| `official_site` | `VARCHAR(255)` | Ne |

### Tabela `album`

| Kolona | Tip | Obavezna |
|---|---|---|
| `id` | `INT` | Da |
| `artist_id` | `INT` | Da |
| `title` | `VARCHAR(255)` | Da |
| `release_year` | `INT` | Da |
| `publisher` | `VARCHAR(255)` | Da |

## Podešavanje konekcije

Podaci za prijavu se čitaju ovim redosledom:

1. Environment varijabla `DB_USER` ili `DB_PASSWORD`
2. Vrednost iz `src/main/resources/db.properties`
3. Podrazumevano korisničko ime `root`

Primer lokalnog `db.properties`:

```properties
DB_USER=vaše-korisničko-ime
DB_PASSWORD=vaša-lozinka
```

Ovaj fajl je ignorisan u `.gitignore`, pa se ne šalje na GitHub:

```gitignore
db.properties
```

U IntelliJ IDEA, environment varijable možete podesiti preko:

```text
Run → Edit Configurations → Environment variables
```

Primer:

```text
DB_USER=root;DB_PASSWORD=vaša-lozinka
```

Nemojte postavljati stvarnu lozinku u repozitorijum.

## Pokretanje projekta

1. Pokrenite MySQL Server.
2. Izvršite `src/main/resources/database.sql`.
3. Podesite `DB_USER` i `DB_PASSWORD` ili kreirajte lokalni `db.properties`.
4. Pokrenite `my.Main` iz IntelliJ IDEA-e.

## Konzolni meni

### Glavni meni

| Opcija | Akcija |
|---|---|
| 1 | Upravljanje izvođačima |
| 2 | Upravljanje albumima |
| 3 | Prikaz diskografije |
| 4 | Izlaz |

### Podmeni izvođača

| Opcija | Akcija |
|---|---|
| 1 | Dodaj izvođača |
| 2 | Prikaži sve izvođače |
| 3 | Prikaži izvođača po ID-u |
| 4 | Izmeni izvođača |
| 5 | Obriši izvođača |
| 6 | Filtriraj izvođače po tipu |
| 7 | Filtriraj izvođače po godini formiranja |
| 8 | Nazad |

### Podmeni albuma

| Opcija | Akcija |
|---|---|
| 1 | Izaberi izvođača i upravljaj njegovim albumima |
| 2 | Prikaži albume izdavačke kuće |
| 3 | Nazad |

Nakon izbora izvođača otvara se CRUD podmeni za njegovе albumе:

| Opcija podmenija | Akcija |
|---|---|
| 1 | Prikaži albume izvođača |
| 2 | Dodaj album |
| 3 | Izmeni album |
| 4 | Obriši album |
| 5 | Nazad |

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

## Napomene

- Ovo je edukativni JDBC projekat i ne koristi Hibernate, JPA ili drugi ORM.
- SQL parametri se prosleđuju kroz `PreparedStatement`, ne konkatenacijom u SQL string.
- `DaoHelpers.executeQuery` mapira svaki red iz `ResultSet`-a pomoću `RowMapper`-a.
- Diskografija se gradi iz dva DAO upita i spaja u Javi.
- Izmena i brisanje albuma proveravaju da album pripada izabranom izvođaču.
- Dodavanje i izmena albuma provjeravaju da je godina izdanja najmanje godina formiranja izvođača.
- Izuzeci iz DAO sloja se pretvaraju u `RuntimeException` i obrađuju u konzolnom meniju.
- Stvarne lozinke ne treba dodavati u repozitorijum.

## Licenca

Lični projekat za učenje. Sva prava zadržana.