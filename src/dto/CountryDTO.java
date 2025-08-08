package dto;

/**
 *
 * @author Nguyen Van
 */
public class CountryDTO {

    private String code;
    private String name;
    private double area;
    private String terrain;

    public CountryDTO() {
    }

    public CountryDTO(String code, String name, double area, String terrain) {
        this.code = code;
        this.name = name;
        this.area = area;
        this.terrain = terrain;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getArea() {
        return area;
    }

    public String getTerrain() {
        return terrain;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void setTerrain(String terrain) {
        this.terrain = terrain;
    }

}
