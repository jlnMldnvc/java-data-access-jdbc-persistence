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

    public void setId(int id) {
        this.id = id;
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
                ", dissolutionYear = " + dissolutionYear +
                ", officialSite = " + (officialSite == null ? "null" : "'" + officialSite + "'") +
                " }";
    }
}