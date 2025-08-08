/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nguyen Van
 */
public class EastAsiaCountries {

    protected String code;
    protected String name;
    protected double area;

    public EastAsiaCountries() {
    }

    public EastAsiaCountries(String code, String name, double area) {
        this.code = code;
        this.name = name;
        this.area = area;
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

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setArea(double area) {
        this.area = area;
    }

}
