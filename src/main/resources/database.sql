CREATE DATABASE IF NOT EXISTS `java-data-access-jpa-perzistencija`;

USE `java-data-access-jpa-perzistencija`;

DROP TABLE IF EXISTS album;
DROP TABLE IF EXISTS artist;

CREATE TABLE IF NOT EXISTS artist (
                                      id INT NOT NULL AUTO_INCREMENT,
                                      name VARCHAR(255) NOT NULL,
    type VARCHAR(10) NOT NULL,
    formation_year INT NOT NULL,
    dissolution_year INT NULL,
    official_site VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CHECK (type IN ('solo' , 'band'))
    );

INSERT INTO artist (name, type, formation_year, dissolution_year, official_site)
VALUES
    ('Pink Floyd', 'band', 1965, 2014, 'https://www.pinkfloyd.com'),
    ('Adele', 'solo', 2006, NULL, 'https://www.adele.com'),
    ('The Beatles', 'band', 1960, 1970, 'https://www.thebeatles.com'),
    ('Sia', 'solo', 1999, NULL, 'https://www.sia.net'),
    ('Queen', 'band', 1970, 2018, 'https://www.queenonline.com');

CREATE TABLE IF NOT EXISTS album (
                                     id INT NOT NULL AUTO_INCREMENT,
                                     artist_id INT NOT NULL,
                                     title VARCHAR(255) NOT NULL,
    release_year INT NOT NULL,
    publisher VARCHAR(255) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_album_artist FOREIGN KEY (artist_id)
    REFERENCES artist (id)
    ON DELETE CASCADE
    );

INSERT INTO album (artist_id, title, release_year, publisher)
VALUES
    (1, 'The Dark Side of the Moon', 1973, 'Harvest'),
    (2, '21', 2011, 'XL Recordings'),
    (3, 'Abbey Road', 1969, 'Apple Records'),
    (4, 'This Is Acting', 2016, 'Atlantic Records'),
    (5, 'A Night at the Opera', 1975, 'EMI');