package first;


import java.util.Scanner;
import bank.Blood_Bank;
import persons.*;

public class BloodBankDemo {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
			Blood_Bank bank = new Blood_Bank();

			while (true) {
			    System.out.println("\n=== Blood Bank Menu ===");
			    System.out.println("1. Add Donor");
			    System.out.println("2. Add Patient");
			    System.out.println("3. Fulfill Blood Request");
			    System.out.println("4. View Blood Stock");
			    System.out.println("0. Exit");
			    System.out.print("Choice: ");

			    int choice = sc.nextInt();
			    sc.nextLine();

			    try {
			        switch (choice) {

			            case 1:
			                System.out.print("Donor Name: ");
			                String dname = sc.nextLine();

			                System.out.print("Age: ");
			                int dage = sc.nextInt();
			                sc.nextLine();

			                System.out.print("Blood Type: ");
			                String dtype = sc.nextLine();

			                System.out.print("Phone: ");
			                String phone = sc.nextLine();

			                System.out.print("Units Donated: ");
			                int units = sc.nextInt();
			                sc.nextLine();

			                bank.addDonor(new Donor(dname, dage, dtype, phone), units);
			                break;

			            case 2:
			                System.out.print("Patient Name: ");
			                String pname = sc.nextLine();

			                System.out.print("Age: ");
			                int page = sc.nextInt();
			                sc.nextLine();

			                System.out.print("Blood Type Needed: ");
			                String ptype = sc.nextLine();

			                System.out.print("Units Needed: ");
			                int need = sc.nextInt();
			                sc.nextLine();

			                bank.addPatient(new Patient(pname, page, ptype, need));
			                break;

			            case 3:
			                System.out.print("Blood Type: ");
			                String type = sc.nextLine();

			                System.out.print("Units: ");
			                int req = sc.nextInt();
			                sc.nextLine();

			                bank.fulfillRequest(type, req);
			                break;

			            case 4:
			                bank.displayStock();
			                break;

			            case 0:
			                System.out.println("Program terminated.");
			                System.exit(0);

			            default:
			                System.out.println("Invalid choice!");
			        }

			    } catch (Exception e) {
			        System.out.println("Error: " + e.getMessage());
			    }
			}
		}
    }
}


