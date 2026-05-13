import java.util.ArrayList;
import java.util.Scanner;

class StaffMember {

    private int staffCode;
    private String fullName;
    private double monthlyPay;
    private String workDomain;

    public StaffMember(int staffCode, String fullName, double monthlyPay, String workDomain) {
        this.staffCode = staffCode;
        this.fullName = fullName;
        this.monthlyPay = monthlyPay;
        this.workDomain = workDomain;
    }

    public int getStaffCode() {
        return staffCode;
    }

    public String getFullName() {
        return fullName;
    }

    public double getMonthlyPay() {
        return monthlyPay;
    }

    public String getWorkDomain() {
        return workDomain;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setMonthlyPay(double monthlyPay) {
        this.monthlyPay = monthlyPay;
    }

    public void setWorkDomain(String workDomain) {
        this.workDomain = workDomain;
    }

    public void showProfile() {
        System.out.println("\nEmployee Information");
        System.out.println("----------------------");
        System.out.println("Employee ID : " + staffCode);
        System.out.println("Name        : " + fullName);
        System.out.println("Salary      : " + monthlyPay);
        System.out.println("Department  : " + workDomain);
    }
}

class TeamLead extends StaffMember {

    private int handledProjects;

    public TeamLead(int staffCode, String fullName, double monthlyPay, String workDomain, int handledProjects) {
        super(staffCode, fullName, monthlyPay, workDomain);
        this.handledProjects = handledProjects;
    }

    @Override
    public void showProfile() {
        super.showProfile();
        System.out.println("Projects    : " + handledProjects);
    }
}

class StaffControl {

    ArrayList<StaffMember> workerVault = new ArrayList<>();

    public void addWorker(StaffMember newWorker) {
        workerVault.add(newWorker);
        System.out.println("\nEmployee Added Successfully");
    }

    public void displayWorkers() {

        if (workerVault.isEmpty()) {
            System.out.println("\nNo Employee Records Available");
            return;
        }

        for (StaffMember singleWorker : workerVault) {
            singleWorker.showProfile();
        }
    }

    public StaffMember findWorker(int targetId) {

        for (StaffMember singleWorker : workerVault) {

            if (singleWorker.getStaffCode() == targetId) {
                return singleWorker;
            }
        }

        return null;
    }

    public void modifyWorker(int targetId, String changedName, double changedSalary, String changedDepartment) {

        StaffMember foundWorker = findWorker(targetId);

        if (foundWorker != null) {

            foundWorker.setFullName(changedName);
            foundWorker.setMonthlyPay(changedSalary);
            foundWorker.setWorkDomain(changedDepartment);

            System.out.println("\nEmployee Updated Successfully");

        } else {
            System.out.println("\nEmployee Not Found");
        }
    }

    public void removeWorker(int targetId) {

        StaffMember foundWorker = findWorker(targetId);

        if (foundWorker != null) {

            workerVault.remove(foundWorker);
            System.out.println("\nEmployee Deleted Successfully");

        } else {
            System.out.println("\nEmployee Not Found");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner inputBox = new Scanner(System.in);

        StaffControl officeDesk = new StaffControl();

        int menuChoice;

        do {

            System.out.println("\n========= Employee Management System =========");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Add Team Lead");
            System.out.println("0. Exit");
            System.out.print("Enter Choice : ");

            menuChoice = inputBox.nextInt();

            switch (menuChoice) {

                case 1:

                    System.out.print("\nEnter Employee ID : ");
                    int codeInput = inputBox.nextInt();
                    inputBox.nextLine();

                    System.out.print("Enter Name : ");
                    String nameInput = inputBox.nextLine();

                    System.out.print("Enter Salary : ");
                    double payInput = inputBox.nextDouble();
                    inputBox.nextLine();

                    System.out.print("Enter Department : ");
                    String deptInput = inputBox.nextLine();

                    StaffMember freshWorker = new StaffMember(codeInput, nameInput, payInput, deptInput);

                    officeDesk.addWorker(freshWorker);

                    break;

                case 2:

                    officeDesk.displayWorkers();

                    break;

                case 3:

                    System.out.print("\nEnter Employee ID : ");
                    int searchingId = inputBox.nextInt();

                    StaffMember searchedWorker = officeDesk.findWorker(searchingId);

                    if (searchedWorker != null) {
                        searchedWorker.showProfile();
                    } else {
                        System.out.println("\nEmployee Not Found");
                    }

                    break;

                case 4:

                    System.out.print("\nEnter Employee ID : ");
                    int editId = inputBox.nextInt();
                    inputBox.nextLine();

                    System.out.print("Enter New Name : ");
                    String renewedName = inputBox.nextLine();

                    System.out.print("Enter New Salary : ");
                    double renewedSalary = inputBox.nextDouble();
                    inputBox.nextLine();

                    System.out.print("Enter New Department : ");
                    String renewedDepartment = inputBox.nextLine();

                    officeDesk.modifyWorker(editId, renewedName, renewedSalary, renewedDepartment);

                    break;

                case 5:

                    System.out.print("\nEnter Employee ID : ");
                    int removeId = inputBox.nextInt();

                    officeDesk.removeWorker(removeId);

                    break;

                case 6:

                    System.out.print("\nEnter Team Lead ID : ");
                    int leadId = inputBox.nextInt();
                    inputBox.nextLine();

                    System.out.print("Enter Name : ");
                    String leadName = inputBox.nextLine();

                    System.out.print("Enter Salary : ");
                    double leadSalary = inputBox.nextDouble();
                    inputBox.nextLine();

                    System.out.print("Enter Department : ");
                    String leadDepartment = inputBox.nextLine();

                    System.out.print("Enter Number of Projects : ");
                    int projectCount = inputBox.nextInt();

                    TeamLead leadMember = new TeamLead(
                            leadId,
                            leadName,
                            leadSalary,
                            leadDepartment,
                            projectCount
                    );

                    officeDesk.addWorker(leadMember);

                    break;

                case 0:

                    System.out.println("\nProgram Closed");

                    break;

                default:

                    System.out.println("\nInvalid Choice");
            }

        } while (menuChoice != 0);

        inputBox.close();
    }
}