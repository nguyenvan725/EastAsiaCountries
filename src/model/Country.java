/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nguyen Van
 */
public class Country extends EastAsiaCountries implements Comparable<Country> {

    private String terrain;

    public Country() {
    }

    public Country(String code, String name, double area, String terrain) {
        super(code, name, area);
        this.terrain = terrain;
    }

    public String getTerrain() {
        return terrain;
    }

    public void setTerrain(String terrain) {
        this.terrain = terrain;
    }

    public String display() {
        return String.format("%-10s %-10s %-10.1f %-10s\n", this.code, this.name, this.area, this.terrain);
    }

    @Override
    public int compareTo(Country o) {
        return this.name.compareTo(o.getName());
    }

}
