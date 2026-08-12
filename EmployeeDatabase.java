import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class EmployeeDatabase {

    private List<Employee> employees;

   
    private static final String[] FIELDS = {
            "Name", "Age", "Department", "Designation", "Reporting To"
    };

    public EmployeeDatabase() {
        employees = new ArrayList<>();
        loadInitialData();
    }

   
    private void loadInitialData() {
        employees.add(new Employee(1, "Sriram", 45, "Management", "CEO", "-"));
        employees.add(new Employee(2, "Mukund", 43, "HR", "HR Manager", "Sriram"));
        employees.add(new Employee(3, "Sebastian", 39, "Finance", "Finance Manager", "Sriram"));
        employees.add(new Employee(4, "Aashritha", 32, "Product Management", "Dev Manager", "Sriram"));
        employees.add(new Employee(5, "Mohammad Rafi", 35, "HR", "HR Lead", "Mukund"));
        employees.add(new Employee(6, "Anjali Kumar", 29, "HR", "HR Associate", "Mohammad Rafi"));
        employees.add(new Employee(7, "Joseph", 40, "Finance", "Finance Associate", "Sebastian"));
        employees.add(new Employee(8, "Ramachandran", 27, "Product Development", "Tech Lead", "Aashritha"));
        employees.add(new Employee(9, "Abhinaya Shankar", 23, "Product Development", "System Developer", "Ramachandran"));
        employees.add(new Employee(10, "Imran Khan", 28, "Product Testing", "QA Lead", "Ramachandran"));
    }

    public void showAllRecords() {
        System.out.println("\n--- All Employee Records ---");
        System.out.printf("%-5s %-20s %-15s %-20s %-15s%n",
                "ID", "Name", "Designation", "Department", "Reporting To");
        for (Employee e : employees) {
            e.printLine();
        }
    }

    public void searchAndUpdate(Scanner sc) {
        List<CriteriaCondition> criteriaList = new ArrayList<>();
        List<Employee> filtered = new ArrayList<>(employees);

        while (true) {
            
            CriteriaCondition condition = buildCriteria(sc);
            criteriaList.add(condition);

            
            filtered = applyCriteria(criteriaList);

            
            printFilteredTable(filtered);

            
            System.out.println("\n1. Add Another Criteria");
            System.out.println("2. Update Record");
            System.out.println("3. Exit to Main Menu");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                continue;
            } 
            else if (choice.equals("2")) {
                updateLoop(sc, filtered);
                
                showAllRecords();
                return;
            } else {
                
                return;
            }
        }
    }

    private void updateLoop(Scanner sc, List<Employee> filtered) {
        if (filtered.isEmpty()) {
            System.out.println("No matching records to update.");
            return;
        }

        while (true) {
            System.out.println("\n1. Update Record");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                System.out.println("Which field do you want to update?");
                for (int i = 0; i < FIELDS.length; i++) {
                    System.out.println((i + 1) + ". " + FIELDS[i]);
                }
                System.out.print("Enter field number: ");
                int fieldChoice = readInt(sc);

                if (fieldChoice < 1 || fieldChoice > FIELDS.length) {
                    System.out.println("Invalid field selection.");
                    continue;
                }

                System.out.print("Enter new value: ");
                String newValue = sc.nextLine().trim();

               
                for (Employee e : filtered) {
                    applyFieldUpdate(e, fieldChoice, newValue);
                }

                System.out.println("Updated records:");
                printFilteredTable(filtered);

            } else {
                
                return;
            }
        }
    }

    private void applyFieldUpdate(Employee e, int fieldChoice, String newValue) {
        switch (fieldChoice) {
            case 1:
                e.setName(newValue);
                break;
            case 2:
                try {
                    e.setAge(Integer.parseInt(newValue));
                } catch (NumberFormatException ex) {
                    System.out.println("Invalid number, age not updated for ID " + e.getId());
                }
                break;
            case 3:
                e.setDepartment(newValue);
                break;
            case 4:
                e.setDesignation(newValue);
                break;
            case 5:
                e.setReportingTo(newValue);
                break;
        }
    }

    
    private CriteriaCondition buildCriteria(Scanner sc) {
        System.out.println("\nSelect a field to search on:");
        for (int i = 0; i < FIELDS.length; i++) {
            System.out.println((i + 1) + ". " + FIELDS[i]);
        }
        System.out.print("Enter field number: ");
        int fieldChoice = readInt(sc);
        while (fieldChoice < 1 || fieldChoice > FIELDS.length) {
            System.out.print("Invalid choice. Enter field number: ");
            fieldChoice = readInt(sc);
        }

        boolean isNumeric = (fieldChoice == 2); // Age is the only numeric field

        String criteriaType;
        String value1 = "";
        String value2 = "";

        if (isNumeric) {
            System.out.println("Select criteria:");
            System.out.println("1. > (Greater Than)");
            System.out.println("2. < (Less Than)");
            System.out.println("3. = (Equals)");
            System.out.println("4. != (Not Equals)");
            System.out.println("5. Between");
            System.out.print("Enter criteria number: ");
            int c = readInt(sc);
            switch (c) {
                case 1: criteriaType = "GT"; break;
                case 2: criteriaType = "LT"; break;
                case 3: criteriaType = "EQ"; break;
                case 4: criteriaType = "NEQ"; break;
                case 5: criteriaType = "BETWEEN"; break;
                default: criteriaType = "EQ";
            }
            if (criteriaType.equals("BETWEEN")) {
                System.out.print("Enter lower value: ");
                value1 = sc.nextLine().trim();
                System.out.print("Enter upper value: ");
                value2 = sc.nextLine().trim();
            } else {
                System.out.print("Enter value: ");
                value1 = sc.nextLine().trim();
            }
        } else {
            System.out.println("Select criteria:");
            System.out.println("1. Equals");
            System.out.println("2. Not Equals");
            System.out.println("3. Starts With");
            System.out.println("4. Ends With");
            System.out.println("5. Contains");
            System.out.println("6. Not Contains");
            System.out.print("Enter criteria number: ");
            int c = readInt(sc);
            switch (c) {
                case 1: criteriaType = "EQ"; break;
                case 2: criteriaType = "NEQ"; break;
                case 3: criteriaType = "STARTS"; break;
                case 4: criteriaType = "ENDS"; break;
                case 5: criteriaType = "CONTAINS"; break;
                case 6: criteriaType = "NOT_CONTAINS"; break;
                default: criteriaType = "EQ";
            }
            System.out.print("Enter value: ");
            value1 = sc.nextLine().trim();
        }

        return new CriteriaCondition(fieldChoice, isNumeric, criteriaType, value1, value2);
    }

    private List<Employee> applyCriteria(List<CriteriaCondition> criteriaList) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            boolean matchesAll = true;
            for (CriteriaCondition cond : criteriaList) {
                if (!cond.matches(e)) {
                    matchesAll = false;
                    break;
                }
            }
            if (matchesAll) {
                result.add(e);
            }
        }
        return result;
    }

    private void printFilteredTable(List<Employee> list) {
        System.out.println("\n--- Search Results (" + list.size() + " record(s)) ---");
        System.out.printf("%-5s %-20s %-5s %-20s %-20s %-15s%n",
                "ID", "Name", "Age", "Department", "Designation", "Reporting To");
        for (Employee e : list) {
            e.printFullLine();
        }
    }

    public void removeEmployee(Scanner sc) {
        System.out.print("\nEnter employee name to remove: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter employee ID to remove: ");
        int id = readInt(sc);

        Employee toRemove = null;
        for (Employee e : employees) {
            if (e.getId() == id && e.getName().equalsIgnoreCase(name)) {
                toRemove = e;
                break;
            }
        }

        if (toRemove == null) {
            System.out.println("No matching employee found with that name and ID.");
            return;
        }

       
        List<Employee> directReports = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getReportingTo() != null && e.getReportingTo().equalsIgnoreCase(toRemove.getName())) {
                directReports.add(e);
            }
        }

        if (!directReports.isEmpty()) {
            System.out.println(toRemove.getName() + " has " + directReports.size() + " direct report(s):");
            for (Employee r : directReports) {
                System.out.println(" - " + r.getName());
            }
            System.out.print("Enter replacement manager name (leave blank to move them to "
                    + toRemove.getName() + "'s manager \"" + toRemove.getReportingTo() + "\"): ");
            String replacement = sc.nextLine().trim();

            String newManager = replacement.isEmpty() ? toRemove.getReportingTo() : replacement;
            for (Employee r : directReports) {
                r.setReportingTo(newManager);
            }
            System.out.println("Direct reports re-mapped to: " + newManager);
        }

        employees.remove(toRemove);
        System.out.println("Employee \"" + toRemove.getName() + "\" (ID " + id + ") removed successfully.");
    }

   
    private int readInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private class CriteriaCondition {
        int fieldChoice;
        boolean isNumeric;
        String criteriaType;
        String value1;
        String value2;

        CriteriaCondition(int fieldChoice, boolean isNumeric, String criteriaType, String value1, String value2) {
            this.fieldChoice = fieldChoice;
            this.isNumeric = isNumeric;
            this.criteriaType = criteriaType;
            this.value1 = value1;
            this.value2 = value2;
        }

        boolean matches(Employee e) {
            if (isNumeric) {
                int fieldValue = e.getAge();
                try {
                    switch (criteriaType) {
                        case "GT": return fieldValue > Integer.parseInt(value1);
                        case "LT": return fieldValue < Integer.parseInt(value1);
                        case "EQ": return fieldValue == Integer.parseInt(value1);
                        case "NEQ": return fieldValue != Integer.parseInt(value1);
                        case "BETWEEN":
                            int lo = Integer.parseInt(value1);
                            int hi = Integer.parseInt(value2);
                            return fieldValue >= lo && fieldValue <= hi;
                        default: return false;
                    }
                } catch (NumberFormatException ex) {
                    return false;
                }
            } else {
                String fieldValue = getStringField(e, fieldChoice);
                if (fieldValue == null) return false;
                switch (criteriaType) {
                    case "EQ": return fieldValue.equalsIgnoreCase(value1);
                    case "NEQ": return !fieldValue.equalsIgnoreCase(value1);
                    case "STARTS": return fieldValue.toLowerCase().startsWith(value1.toLowerCase());
                    case "ENDS": return fieldValue.toLowerCase().endsWith(value1.toLowerCase());
                    case "CONTAINS": return fieldValue.toLowerCase().contains(value1.toLowerCase());
                    case "NOT_CONTAINS": return !fieldValue.toLowerCase().contains(value1.toLowerCase());
                    default: return false;
                }
            }
        }

        private String getStringField(Employee e, int fieldChoice) {
            switch (fieldChoice) {
                case 1: return e.getName();
                case 3: return e.getDepartment();
                case 4: return e.getDesignation();
                case 5: return e.getReportingTo();
                default: return null;
            }
        }
    }
}
