package controller;

import dto.CountryDTO;
import exception.SystemException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Country;
import sun.misc.InnocuousThread;
import view.CountryView;

/**
 *
 * @author Nguyen Van
 */
public class ContryController {

    private List<Country> listCountry = new ArrayList<>();
    private CountryView view = new CountryView();
    private CountryDTO inputData = new CountryDTO();

    public ContryController() {
    }

    public void setInputData(CountryDTO inputData) {
        this.inputData = inputData;
    }

    public Country checkID() {
        for (Country country : listCountry) {
            if (country.getCode().equalsIgnoreCase(inputData.getCode())) {
                return country;
            }
        }
        return null;
    }

    public void addCountry() throws SystemException {
        Country country = checkID();
        if (country == null) {
            listCountry.add(new Country(inputData.getCode(), inputData.getName(), inputData.getArea(), inputData.getTerrain()));
        } else {
            throw new SystemException("ID duplicate");
        }
    }

    //display Information all
    public void displayInformation() {
        StringBuilder result = new StringBuilder();
        for (Country country : listCountry) {
            result.append(country.display());

        }
        view.setHeader(String.format("%-10s %-10s %-10s %-10s", "Code", "Name", "Area", "Terrain"));
        view.setBody(result.toString());
        view.display();
    }

    //search by Name
    public void searchByName() {
        StringBuilder result = new StringBuilder();
        for (Country country : listCountry) {
            if (country.getName().contains(inputData.getName())) {
                result.append(country.display());
            }

        }
        view.setHeader(String.format("%-10s %-10s %-10s %-10s", "Code", "Name", "Area", "Terrain"));
        view.setBody(result.toString());
        view.display();
    }

    //display sorted name decerease
    //search by Name
    public void sortName() {
        StringBuilder result = new StringBuilder();
        Collections.sort(listCountry);
        for (Country country : listCountry) {
          
                result.append(country.display());
            

        }
        view.setHeader(String.format("%-10s %-10s %-10s %-10s", "Code", "Name", "Area", "Terrain"));
        view.setBody(result.toString());
        view.display();
    }
}
