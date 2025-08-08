
import controller.ContryController;
import dto.CountryDTO;
import java.util.Scanner;
import util.Validation;


/**
 *
 * @author Nguyen Van
 */
public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        CountryDTO dto = new CountryDTO();
        ContryController controller = new ContryController();
        while (true) {
            try {
                System.out.println("Enter choice: ");
                int choice = Validation.checkInputInt(sc.nextLine().trim(), 1, 4);
                switch (choice) {
                    case 1:
                        System.out.println("--------Add country--------");
                        while (true) {
                            try {
                                System.out.println("Code: ");
                                dto.setCode(Validation.checkInputString(sc.nextLine().trim()));
                                break;
                            } catch (Exception e) {
                                System.out.println("error");
                            }
                        }

                        while (true) {
                            try {
                                System.out.println("Name: ");
                                dto.setName(Validation.checkInputString(sc.nextLine().trim()));
                                break;
                            } catch (Exception e) {
                                System.out.println("error");
                            }
                        }

                        while (true) {
                            try {
                                System.out.println("Area: ");
                                dto.setArea(Validation.checkArea(sc.nextLine().trim()));
                                break;
                            } catch (Exception e) {
                                System.out.println("error");
                            }
                        }

                        while (true) {
                            try {
                                System.out.println("Terrain: ");
                                dto.setTerrain(Validation.checkInputString(sc.nextLine().trim()));
                                break;
                            } catch (Exception e) {
                                System.out.println("error");
                            }
                        }
                        controller.setInputData(dto);
                        controller.addCountry();
                        break;
                    case 2:
                        System.out.println("--------Display country--------");
                        controller.setInputData(dto);
                        controller.displayInformation();
                        break;
                    case 3:
                        System.out.println("--------Search Country--------");
                        while (true) {
                            try {
                                System.out.println("Name: ");
                                dto.setName(Validation.checkInputString(sc.nextLine().trim()));
                                break;
                            } catch (Exception e) {
                                System.out.println("error");
                            }
                        }
                        controller.setInputData(dto);
                        controller.searchByName();
                        break;
                    case 4:
                        System.out.println("--------Sorted country--------");
                        controller.setInputData(dto);
                        controller.sortName();
                        break;

                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
