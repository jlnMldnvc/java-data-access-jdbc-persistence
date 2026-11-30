package model;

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
        return "Artist { id = %d, name = '%s', type = '%s', formationYear = %d, dissolutionYear = %s, officialSite = %s }"
                .formatted(id, name, type, formationYear,
                        dissolutionYear == null ? "active" : dissolutionYear,
                        officialSite == null ? "null" : "'" + officialSite + "'");
    }
}