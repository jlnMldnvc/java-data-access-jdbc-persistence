package my.model;

public class Artist {
    private int id;
    private String name;
    private String type;
    private int formationYear;
    private Integer dissolutionYear;
    private String officialSite;

    public Artist() {
    }

    public Artist(int id, String name, String type, int formationYear, Integer dissolutionYear, String officialSite) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.formationYear = formationYear;
        this.dissolutionYear = dissolutionYear;
        this.officialSite = officialSite;
    }

    public Artist(String name, String type, int formationYear, Integer dissolutionYear, String officialSite) {
        this(0, name, type, formationYear, dissolutionYear, officialSite);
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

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
        return "Artist { " +
                "id = " + id +
                ", name = '" + name + '\'' +
                ", type = '" + type + '\'' +
                ", formationYear = " + formationYear +
                ", dissolutionYear = " + (dissolutionYear == null ? "active" : dissolutionYear) +
                ", officialSite = " + (officialSite == null ? "null" : "'" + officialSite + "'") +
                " }";
    }
}