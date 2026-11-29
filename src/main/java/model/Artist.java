package model;

import java.text.MessageFormat;

public final class Artist {
    private int id;
    private String name;

    //private String type;
    private ArtistType type;

    private int formationYear;
    private Integer dissolutionYear;
    private String officialSite;

    public Artist() {
    }

    private Artist(int id, String name, ArtistType type, int formationYear, Integer dissolutionYear, String officialSite) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.formationYear = formationYear;
        this.dissolutionYear = dissolutionYear;
        this.officialSite = officialSite;
    }

    private Artist(String name, ArtistType type, int formationYear, Integer dissolutionYear, String officialSite) {
        this(0, name, type, formationYear, dissolutionYear, officialSite);
    }

    public static Artist createArtist(int id, String name, ArtistType type, int formationYear, Integer dissolutionYear, String officialSite) {
        return new Artist(id, name, type, formationYear, dissolutionYear, officialSite);
    }

    public static Artist newArtist(String name, ArtistType type, int formationYear, Integer dissolutionYear, String officialSite) {
        return new Artist(name, type, formationYear, dissolutionYear, officialSite);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //
    public ArtistType getType() {
        return type;
    }
    public void setType(ArtistType type) {
        this.type = type;
    }
    //

    public int getFormationYear() {
        return formationYear;
    }

    public void setFormationYear(int formationYear) {
        this.formationYear = formationYear;
    }

    public Integer getDissolutionYear() {
        return dissolutionYear;
    }

    public void setDissolutionYear(Integer dissolutionYear) {
        this.dissolutionYear = dissolutionYear;
    }

    public String getOfficialSite() {
        return officialSite;
    }

    public void setOfficialSite(String officialSite) {
        this.officialSite = officialSite;
    }

    @Override
    public String toString() {
        return MessageFormat.format("Artist '{' id = {0}, name = ''{1}'', type = ''{2}'', formationYear = {3}, dissolutionYear = {4}, officialSite = {5} '}'",
                id, name, type, formationYear, dissolutionYear == null ? "active" : dissolutionYear, officialSite == null ? "null" : "'" + officialSite + "'");
    }
}