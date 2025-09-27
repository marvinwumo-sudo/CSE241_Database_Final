
import java.sql.*;
import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class main {
    static char prompt(BufferedReader in) {
        // The valid actions:
        String actions = "12345";

        // We repeat until a valid single-character option is selected
        while (true) {
            System.out.print("[" + actions + "] :> ");
            String action;
            try {
                action = in.readLine();
            } catch (IOException e) {
                e.printStackTrace();
                continue;
            }
            if (action.length() != 1){
                System.out.println("Invalid Option");
                continue;

            }
                
            if (actions.contains(action)) {
                return action.charAt(0);
            }
            System.out.println("Invalid Option");
        }
    }
    static char pm_prompt(BufferedReader in) {
        // The valid actions:
        String actions = "1234567";

        // We repeat until a valid single-character option is selected
        while (true) {
            System.out.print("[" + actions + "] :> ");
            String action;
            try {
                action = in.readLine();
            } catch (IOException e) {
                e.printStackTrace();
                continue;
            }
            if (action.length() != 1){
                System.out.println("Invalid Option");
                continue;

            }
                
            if (actions.contains(action)) {
                return action.charAt(0);
            }
            System.out.println("Invalid Option");
        }
    }
    static char t_prompt(BufferedReader in) {
        // The valid actions:
        String actions = "1234";

        // We repeat until a valid single-character option is selected
        while (true) {
            System.out.print("[" + actions + "] :> ");
            String action;
            try {
                action = in.readLine();
            } catch (IOException e) {
                e.printStackTrace();
                continue;
            }
            if (action.length() != 1){
                System.out.println("Invalid Option");
                continue;

            }
                
            if (actions.contains(action)) {
                return action.charAt(0);
            }
            System.out.println("Invalid Option");
        }
    }
    static char cm_prompt(BufferedReader in) {
        // The valid actions:
        String actions = "123";

        // We repeat until a valid single-character option is selected
        while (true) {
            System.out.print("[" + actions + "] :> ");
            String action;
            try {
                action = in.readLine();
            } catch (IOException e) {
                e.printStackTrace();
                continue;
            }
            if (action.length() != 1){
                System.out.println("Invalid Option");
                continue;

            }
                
            if (actions.contains(action)) {
                return action.charAt(0);
            }
            System.out.println("Invalid Option");
        }
    }
    static char fm_prompt(BufferedReader in) {
        // The valid actions:
        String actions = "123";

        // We repeat until a valid single-character option is selected
        while (true) {
            System.out.print("[" + actions + "] :> ");
            String action;
            try {
                action = in.readLine();
            } catch (IOException e) {
                e.printStackTrace();
                continue;
            }
            if (action.length() != 1){
                System.out.println("Invalid Option");
                continue;

            }
                
            if (actions.contains(action)) {
                return action.charAt(0);
            }
            System.out.println("Invalid Option");
        }
    }

    static char pay_prompt(BufferedReader in) {
        // The valid actions:
        String actions = "123";

        // We repeat until a valid single-character option is selected
        while (true) {
            System.out.print("[" + actions + "] :> ");
            String action;
            try {
                action = in.readLine();
            } catch (IOException e) {
                e.printStackTrace();
                continue;
            }
            if (action.length() != 1){
                System.out.println("Invalid Option");
                continue;

            }
                
            if (actions.contains(action)) {
                return action.charAt(0);
            }
            System.out.println("Invalid Option");
        }
    }

    private static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public static void main_menu() {
        System.out.println("Welcome to Eastside Uncommons!!!");
        System.out.println("Indicate the type of users you are:");
        System.out.println("  [1] Property Manager");
        System.out.println("  [2] Tenant");
        System.out.println("  [3] Company Manager");
        System.out.println("  [4] Financial Manager");
        System.out.println("  [5] Exit");
        
    }
    public static void pm_menu() {
        System.out.println("Successfully log in as Property Manager");
        System.out.println("Indicate what you want to do:");
        System.out.println("  [1] Record visit data");
        System.out.println("  [2] Record lease data");
        System.out.println("  [3] Add person to a lease");
        System.out.println("  [4] Add pet to a tenant");
        System.out.println("  [5] Set end date of a lease");
        System.out.println("  [6] Set status for all apartment;Remove ended tenants,pets,has_amenity");
        System.out.println("  [7] Go back");
        
    }
    public static void t_menu() {
        System.out.println("Successfully log in as Tenant");
        System.out.println("Indicate what you want to do:");
        System.out.println("  [1] Check payment status");
        System.out.println("  [2] Make rental payment");
        System.out.println("  [3] Update personal contact infomation");
        System.out.println("  [4] Go back");
        
        
    }
    public static void cm_menu() {
        System.out.println("Successfully log in as Company Manager");
        System.out.println("Indicate what you want to do:");
        System.out.println("  [1] Add a new property");
        System.out.println("  [2] Add a new apartment for property");
        System.out.println("  [3] Go back");
        
        
        
    }
    public static void fm_menu() {
        System.out.println("Successfully log in as Financial Manager");
        System.out.println("Indicate what you want to do:");
        System.out.println("  [1] Generate report for a property");
        System.out.println("  [2] Generate report for the entire enterprise");
        System.out.println("  [3] Go back");
        
        
        
    }

    public static void pay_menu() {
        
        System.out.println("Which method do you want to use to make the payment:");
        System.out.println("  [1] Credit Card");
        System.out.println("  [2] Debit Card");
        System.out.println("  [3] Crypto Currency");
        
        
        
    }
    private static int validateIntInput(Scanner scanner, int minValue, int maxValue) {
        int input;
        do {
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next(); // consume the invalid input
            }
            input = scanner.nextInt();
            if (input < minValue || input > maxValue) {
                System.out.println("Invalid input. Please enter an integer between " + minValue + " and " + maxValue + ".");
            }
        } while (input < minValue || input > maxValue);
        return input;
    }

    
    private static double validateDoubleInput(Scanner scanner, double minValue, double maxValue) {
        double input;
        String inputString;
        do {
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // consume the invalid input
            }
            inputString = String.format("%.2f", scanner.nextDouble()); // format to 2 decimal places
            input = Double.parseDouble(inputString);
            if (input < minValue || input > maxValue) {
                System.out.println("Invalid input. Please enter a number between " + minValue + " and " + maxValue + ".");
            }
        } while (input < minValue || input > maxValue);
        return input;
    }
    


    static final String DB_URL = "jdbc:oracle:thin:@edgar1.cse.lehigh.edu:1521:cse241";
    public static void main(String args[]){
        Connection conn = null;
        Scanner in1 = new Scanner(System.in);
        do{
            try{
                System.out.print("Enter Oracle user id: ");
                String user = in1.nextLine();
                System.out.print("Enter Oracle user password:");
                String pass = in1.nextLine();
                conn = DriverManager.getConnection(DB_URL, user, pass); 
            }
            catch(SQLException se){
                se.printStackTrace();
                System.out.println("Connect error. Re-enter login data:");

            }
        }while(conn == null);
        System.out.println();

        
        try{
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            // Get the user's request, and do it
            //
            // NB: for better testability, each action should be a separate
            // function call
            main_menu();
            char action = prompt(in);
            System.out.println();
           if (action == '1') {
                while(true){
                    pm_menu();
                    char action1 = pm_prompt(in);
                    if(action1 == '7'){
                        break;
                    }else if(action1 == '1'){
                        System.out.println();
                        PreparedStatement mRecordVisit;
                        //PreparedStatement mReturnID;
                        String pt_name;
                        String con_info;
                        System.out.println("Enter the name of prosepctive tenant:");
                        pt_name = in1.nextLine();
                        System.out.println("Enter the contact info of prosepctive tenant:");
                        con_info = in1.nextLine();

                        mRecordVisit = conn.prepareStatement("insert into prospective_tenant (pro_name, contact_info) values(?,?)");
                        mRecordVisit.setString(1, pt_name);
                        mRecordVisit.setString(2, con_info);
                        int rowsAffected = mRecordVisit.executeUpdate();
                        if (rowsAffected > 0) {
                            Statement stmt = conn.createStatement();
                            ResultSet rs = stmt.executeQuery("SELECT pro_tenant_id_seq.CURRVAL FROM DUAL");
                            if (rs.next()) {
                                int generatedId = rs.getInt(1);
                                System.out.println("Insert new prospective tenant successfully. Your prospective tenant ID: " + generatedId);
                            } else {
                                System.out.println("Insert new prospective tenant successfully, but couldn't retrieve the generated ID.");
                            }
                        } else {
                            System.out.println("Insertion of new prospective tenant failed");
                        }
                        System.out.println();



                    }else if(action1 == '2'){
                        System.out.println();
                        PreparedStatement mRecordLease;
                        PreparedStatement mCheckApt;
                        PreparedStatement mShowAmen;
                        PreparedStatement mShowApartment;
                        PreparedStatement mCheckAmen;
                        PreparedStatement mUpdateApartmentStatus;
                        PreparedStatement mUpdateHasAmenity;
                        //PreparedStatement mReturnID;
                        int apt_id;
                        double charge = 0;
                        System.out.println();

                        mShowApartment = conn.prepareStatement("select * from apartment where status = 0");
                        ResultSet rs5 = mShowApartment.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the apartment that are available to rent:");
                        System.out.printf("%-40s%-20s%-20s%-20s%-20s%-20s%-20s\n", "Apartment Name", "Apartment ID", "Monthly Rent","Security Deposit", "Apartment Size","Num of Bedroom","Num of Bathroom");
                        System.out.println("---------------------------------------------------------");

                        while (rs5.next()) {
                            String aptName = rs5.getString("apt_name");
                            int aptId = rs5.getInt("apt_id");
                            double monthlyRent = rs5.getDouble("monthly_rent");
                            double securityDeposit = rs5.getDouble("security_deposit");
                            double aptSize = rs5.getDouble("a_size");
                            int numBed = rs5.getInt("num_bedroom");
                            int numBath = rs5.getInt("num_bathroom");


                            System.out.printf("%-40s%-20s%-20s%-20s%-20s%-20s%-20s\n", aptName, aptId, monthlyRent,securityDeposit,aptSize,numBed,numBath);
                        }
                        System.out.println();

                        while (true) {
                            try {
                                System.out.println("Enter the id of the apartment you want to create a lease for:");
                                apt_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckApt = conn.prepareStatement("SELECT * FROM apartment WHERE apt_id = ?");
                                mCheckApt.setInt(1, apt_id);
                        
                                ResultSet rs = mCheckApt.executeQuery();
                        
                                if (rs.next()) {
                                    int status = rs.getInt("status");
                                    if (status == 1) {
                                        System.out.println("The apartment is not available for rent");
                                    } else {
                                        charge += rs.getDouble("monthly_rent");
                                        charge += rs.getDouble("security_deposit");


                                        break;
                                    }
                                } else {
                                    System.out.println("Apartment not found in the database. Please enter a valid apt_id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid numeric apt_id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        mShowAmen = conn.prepareStatement("select * from amenity where amen_type = 'private'");
                        ResultSet rs = mShowAmen.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the private amenity you can rent:");
                        System.out.printf("%-30s%-15s%-15s\n", "Amenity Name", "Amenity ID", "Monthly Charge");
                        System.out.println("---------------------------------------------------------");

                        while (rs.next()) {
                            String amenName = rs.getString("amen_name");
                            int amenId = rs.getInt("amen_id");
                            double monthlyCharge = rs.getDouble("monthly_charge");

                            System.out.printf("%-30s%-15s%-15s\n", amenName, amenId, monthlyCharge);
                        }
                        int amen_id = 0;

                        while (true) {
                            try {
                                System.out.println("Enter the amenity ID of the private amenity you want to rent (Enter 0 for not add amenity now):");
                                amen_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character

                                if(amen_id == 0){
                                    break;
                                }
                        
                                mCheckAmen = conn.prepareStatement("SELECT monthly_charge FROM amenity WHERE amen_id = ? AND amen_type ='private'");
                                mCheckAmen.setInt(1, amen_id);
                        
                                ResultSet rs1 = mCheckAmen.executeQuery();
                        
                                if (rs1.next()) {
                                    charge += rs1.getDouble("monthly_charge");
                                    System.out.println("Private Amenity successfully added to lease");
                                    break;
                                } else {
                                    System.out.println("Private Amenity not found in the database. Please enter a valid amenity id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid numeric amenity id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }

                        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

                        Date userInputDate = null;
                
                        while (true) {
                            try {
                                System.out.println("Enter the lease start date (yyyy-MM-dd,ex:2023-01-15):");
                                String userInput = in1.nextLine();
                                userInputDate = dateFormat.parse(userInput);

                                // Additional check for invalid dates
                                String formattedUserInput = dateFormat.format(userInputDate);
                                if (!userInput.equals(formattedUserInput)) {
                                    System.out.println("Invalid date format. Please enter a valid date in the format yyyy-MM-dd.");
                                    continue;  // Restart the loop
                                }

                                // Check if the entered date is later than today
                                Date currentDate = new Date();
                                if (userInputDate.before(currentDate)) {
                                    System.out.println("Invalid date. Lease start date must be later than today.");
                                    continue;  // Restart the loop
                                }

                                
                                
                                break; // Break the loop if parsing is successful
                            } catch (ParseException e) {
                                System.out.println("Invalid date format. Please enter a valid date in the format yyyy-MM-dd.");
                            }
                        }

                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(userInputDate);
                        calendar.add(Calendar.MONTH, 6);
                        Date newDate = calendar.getTime();
                        System.out.println("The lease is 6 months, so the lease end day for your lease is: " + dateFormat.format(newDate));
                        java.sql.Date sqlUserInputDate = new java.sql.Date(userInputDate.getTime());
                        java.sql.Date sqlNewDate = new java.sql.Date(newDate.getTime());
                        

                        
                        mRecordLease = conn.prepareStatement("INSERT INTO lease (charge, lease_start_date, lease_end_date, apt_id) VALUES (?, TO_DATE(?, 'YYYY-MM-DD'), TO_DATE(?, 'YYYY-MM-DD'), ?)");
                        mRecordLease.setDouble(1, charge);
                        mRecordLease.setString(2, sqlUserInputDate.toString()); // Use java.sql.Date here
                        mRecordLease.setString(3, sqlNewDate.toString()); // Use java.sql.Date for newDate as well
                        mRecordLease.setInt(4, apt_id);

                        int rowsAffected = mRecordLease.executeUpdate();
                        if (rowsAffected > 0) {
                            Statement stmt = conn.createStatement();
                            ResultSet rs3 = stmt.executeQuery("SELECT lease_id_seq.CURRVAL FROM DUAL");
                            if (rs3.next()) {
                                int generatedId = rs3.getInt(1);
                                System.out.println("Insert new lease successfully. Your lease ID: " + generatedId);
                                mUpdateApartmentStatus = conn.prepareStatement("UPDATE apartment SET status = 1 WHERE apt_id = ?");
                                mUpdateApartmentStatus.setInt(1, apt_id);
                                mUpdateApartmentStatus.executeUpdate();
                                if(amen_id!=0){
                                    mUpdateHasAmenity = conn.prepareStatement("INSERT into has_amenity (a_id, b_id) VALUES (?, ?)");
                                    mUpdateHasAmenity.setInt(1, amen_id);
                                    mUpdateHasAmenity.setInt(2, apt_id);
                                    mUpdateHasAmenity.executeUpdate();
                                }
                                
                            } else {
                                System.out.println("Insert new lease successfully, but couldn't retrieve the generated ID.");
                            }
                        } else {
                            System.out.println("Insertion of new lease failed");
                        }
                        System.out.println();


                    }else if(action1 == '9'){
                        System.out.println();
                        PreparedStatement mCheckLease;
                        PreparedStatement mSetAptAva;
                        PreparedStatement mRemoveTenant;
                        PreparedStatement mRemoveHasAmen;
                        PreparedStatement mRemoveLease;
                        PreparedStatement mRemovePet;
                        PreparedStatement mCheckTenant;
                        int lease_id;
                        int apt_id;
                        int tenant_id;
                        
                        while (true) {
                            try {
                                System.out.println("Enter the id of the lease that you want to record move-out:");
                                lease_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckLease = conn.prepareStatement("SELECT * FROM lease WHERE lease_id = ?");
                                mCheckLease.setInt(1, lease_id);
                        
                                ResultSet rs = mCheckLease.executeQuery();
                        
                                if (rs.next()) {
                                    apt_id = rs.getInt("apt_id");
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Lease not found in the database. Please enter a valid lease_id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid numeric lease_id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }

                        mCheckTenant = conn.prepareStatement("SELECT * FROM tenant WHERE lease_id = ?");
                        mCheckTenant.setInt(1, lease_id);
                        
                        ResultSet rs = mCheckTenant.executeQuery();
                        
                        while (rs.next()) {
                            tenant_id = rs.getInt("tenant_id");
                            mRemovePet = conn.prepareStatement("delete from pet where tenant_id = ?");
                            mRemovePet.setInt(1,tenant_id);
                            mRemovePet.executeUpdate();
                                    
                            
                                    
                        } 
                        
                        System.out.println("All pets related to the lease have been removed");

                        mRemoveTenant = conn.prepareStatement("delete from tenant where lease_id = ?");
                        mRemoveTenant.setInt(1, lease_id);
                        mRemoveTenant.executeUpdate();
                        System.out.println("All tenants related to the lease is successfully removed");

                        mRemoveHasAmen = conn.prepareStatement("delete from has_amenity where b_id = ?");
                        mRemoveHasAmen.setInt(1,apt_id);
                        mRemoveHasAmen.executeUpdate();
                        System.out.println("All has_amenity related to the lease have been removed");

                        

                        mSetAptAva = conn.prepareStatement("UPDATE apartment SET status = 0 WHERE apt_id = ?");
                        mSetAptAva.setInt(1, apt_id);
                        mSetAptAva.executeUpdate();
                        System.out.printf("Apartment with apt_id %s become available now%n", apt_id);

                        

                        

                        mRemoveLease = conn.prepareStatement("delete from lease where lease_id = ?");
                        mRemoveLease.setInt(1, lease_id);
                        mRemoveLease.executeUpdate();
                        System.out.printf("Lease with id %s is successfully removed\n",lease_id);
                        System.out.println();



                        
                        




                    }else if(action1 == '3'){
                        System.out.println();
                        PreparedStatement mCheckProTen;
                        PreparedStatement mCheckTen;
                        PreparedStatement mCheckLease;
                        PreparedStatement mInsertTen;
                        PreparedStatement mShowProTen;
                        PreparedStatement mShowLease;
                        PreparedStatement mRecordTenant;
                        int pro_id;
                        String pro_name;

                        System.out.println();

                        mShowProTen = conn.prepareStatement("select * from prospective_tenant");
                        ResultSet rs5 = mShowProTen.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the prospective tenants:");
                        System.out.printf("%-30s%-30s\n", "Prospective Tenant ID", "Prospective Tenant Name");
                        System.out.println("---------------------------------------------------------");

                        while (rs5.next()) {
                            String proName = rs5.getString("pro_name");
                            int proId = rs5.getInt("pro_tenant_id");
                            


                            System.out.printf("%-30s%-30s\n", proId,proName);
                        }
                        System.out.println();
                        while (true) {
                            try {
                                System.out.println("Enter the prospective tenant id of the person:");
                                pro_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckProTen = conn.prepareStatement("SELECT * FROM prospective_tenant WHERE pro_tenant_id = ?");
                                mCheckProTen.setInt(1, pro_id);
                        
                                ResultSet rs = mCheckProTen.executeQuery();
                        
                                if (rs.next()) {
                                    

                                    mCheckTen = conn.prepareStatement("SELECT * FROM tenant WHERE pro_tenant_id = ?");
                                    mCheckTen.setInt(1,pro_id);
                                    ResultSet rs1 = mCheckTen.executeQuery();
                                    if (rs1.next()) {
                                        System.out.println("The prospective tenant already have one exisiting lease. One tenant can only have one lease during the lease time");
                                        System.out.println();
                                        continue;
                                        
                                    }
                                    pro_name = rs.getString("pro_name");
                                    
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Prospective tenant id not found in the database. Please enter a valid prospective tenant id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid prospective tenant id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }

                        int lease_id;
                        System.out.println();

                        mShowLease = conn.prepareStatement("select * from lease");
                        ResultSet rs6 = mShowLease.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the leases:");
                        System.out.printf("%-30s%-30s%-30s%-30s%-30s\n", "Lease ID", "Charge","Lease Start Date","Lease End Date","Apt ID");
                        System.out.println("---------------------------------------------------------");

                        while (rs6.next()) {
                            
                            int leaseId = rs6.getInt("lease_id");
                            double charge = rs6.getDouble("charge");
                            Date start = rs6.getDate("lease_start_date");
                            Date end = rs6.getDate("lease_end_date");
                            int aptId = rs6.getInt("apt_id");



                            


                            System.out.printf("%-30s%-30s%-30s%-30s%-30s\n", leaseId,charge,start,end,aptId);
                        }
                        System.out.println();

                        while (true) {
                            try {
                                System.out.println("Enter the id of the lease that you want to add person in:");
                                lease_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckLease = conn.prepareStatement("SELECT * FROM lease WHERE lease_id = ?");
                                mCheckLease.setInt(1, lease_id);
                        
                                ResultSet rs = mCheckLease.executeQuery();
                        
                                if (rs.next()) {
                                  //  apt_id = rs.getInt("apt_id");
                                    Date leaseEndDate = rs.getDate("lease_end_date");

                                    // Check if lease_end_date is later than today
                                    Date currentDate = new Date();
                                    if (leaseEndDate.before(currentDate)) {
                                        System.out.println("Invalid Lease ID.You can only add person to a lease which's end date is later than today.");
                                        continue;  // Restart the loop
                                    }
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Lease not found in the database. Please enter a valid lease_id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid numeric lease_id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        System.out.println();

                        mRecordTenant = conn.prepareStatement("INSERT INTO tenant (ten_name, pro_tenant_id, lease_id) VALUES (?, ?, ?)");
                        mRecordTenant.setString(1, pro_name);
                        mRecordTenant.setInt(2, pro_id);
                        mRecordTenant.setInt(3, lease_id);

                        int rowsAffected = mRecordTenant.executeUpdate();
                        if (rowsAffected > 0) {
                            Statement stmt = conn.createStatement();
                            ResultSet rs3 = stmt.executeQuery("SELECT tenant_id_seq.CURRVAL FROM DUAL");
                            if (rs3.next()) {
                                int generatedId = rs3.getInt(1);
                                System.out.println("Insert new person to lease " + lease_id + " successfully. Your teannt ID: " + generatedId);
                                
                                
                            } else {
                                System.out.println("Insert new person to lease " + lease_id + " successfully, but couldn't retrieve the generated ID.");
                            }
                        } else {
                            System.out.println("Insertion of new person to lease " + lease_id + " failed");
                        }
                        System.out.println();




                        

                    }else if(action1 == '4'){
                        PreparedStatement mShowTen;
                        PreparedStatement mCheckTen;
                        PreparedStatement mRecordPet;
                        int ten_id;

                        System.out.println();

                        mShowTen = conn.prepareStatement("select * from tenant");
                        ResultSet rs5 = mShowTen.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the tenants:");
                        System.out.printf("%-30s%-30s\n", "Tenant ID", "Tenant Name");
                        System.out.println("---------------------------------------------------------");

                        while (rs5.next()) {
                            int tenId = rs5.getInt("tenant_id");
                            String tenName = rs5.getString("ten_name");
                            
                            


                            System.out.printf("%-30s%-30s\n", tenId,tenName);
                        }
                        System.out.println();

                        while (true) {
                            try {
                                System.out.println("Enter the tenant id of the person you want add the pet to:");
                                ten_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckTen = conn.prepareStatement("SELECT * FROM tenant WHERE tenant_id = ?");
                                mCheckTen.setInt(1, ten_id);
                        
                                ResultSet rs = mCheckTen.executeQuery();
                        
                                if (rs.next()) {
                                    break;
                                    
                                } else {
                                    System.out.println("Tenant id not found in the database. Please enter a valid tenant id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid tenant id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }

                        System.out.println("Enter the type of the pet you want to add:");
                        String p_type = in1.nextLine();

                        mRecordPet = conn.prepareStatement("insert into pet (p_type, tenant_id) values(?,?)");
                        mRecordPet.setString(1, p_type);
                        mRecordPet.setInt(2,ten_id);
                        int rowsAffected = mRecordPet.executeUpdate();
                        if (rowsAffected > 0) {
                            Statement stmt = conn.createStatement();
                            ResultSet rs1 = stmt.executeQuery("SELECT pet_id_seq.CURRVAL FROM DUAL");
                            if (rs1.next()) {
                                int generatedId = rs1.getInt(1);
                                System.out.println("Insert new pet for tenant " + ten_id +" successfully. Your pet ID: " + generatedId);
                            } else {
                                System.out.println("Insert new pet for tenant " + ten_id +" successfully, but couldn't retrieve the generated ID.");
                            }
                        } else {
                            System.out.println("Insertion of new pet failed");
                        }
                        System.out.println();



                    }else if(action1 == '5'){
                        PreparedStatement mShowLease;
                        PreparedStatement mCheckLease;
                        PreparedStatement mUpdateLeaseEndDate;
                        int lease_id;
                        System.out.println();

                        mShowLease = conn.prepareStatement("select * from lease");
                        ResultSet rs6 = mShowLease.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the leases:");
                        System.out.printf("%-30s%-30s%-30s%-30s%-30s\n", "Lease ID", "Charge","Lease Start Date","Lease End Date","Apt ID");
                        System.out.println("---------------------------------------------------------");

                        while (rs6.next()) {
                            
                            int leaseId = rs6.getInt("lease_id");
                            double charge = rs6.getDouble("charge");
                            Date start = rs6.getDate("lease_start_date");
                            Date end = rs6.getDate("lease_end_date");
                            int aptId = rs6.getInt("apt_id");



                            


                            System.out.printf("%-30s%-30s%-30s%-30s%-30s\n", leaseId,charge,start,end,aptId);
                        }
                        System.out.println();
                        Date leaseEndDate;

                        while (true) {
                            try {
                                System.out.println("Enter the id of the lease that you want to extend lease end date for 6 months:");
                                lease_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckLease = conn.prepareStatement("SELECT * FROM lease WHERE lease_id = ?");
                                mCheckLease.setInt(1, lease_id);
                        
                                ResultSet rs = mCheckLease.executeQuery();
                        
                                if (rs.next()) {
                                    leaseEndDate = rs.getDate("lease_end_date");

                                    // Check if lease_end_date is later than today
                                    Date currentDate = new Date();
                                    if (leaseEndDate.before(currentDate)) {
                                        System.out.println("Invalid Lease ID.You can only modify the end date of the lease which is later than today.");
                                        continue;  // Restart the loop
                                    }
                                    
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Lease not found in the database. Please enter a valid lease_id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid numeric lease_id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        System.out.println();
                        Date currentDate = new Date();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(leaseEndDate);
                        calendar.add(Calendar.MONTH, 6);
                        Date newDate = calendar.getTime();
                        

                        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

                        
                
                       

                        java.sql.Date sqlNewDate = new java.sql.Date(newDate.getTime());
                        String formattedDate = dateFormat.format(newDate);

                        mUpdateLeaseEndDate = conn.prepareStatement("Update lease set lease_end_date = TO_DATE(?, 'YYYY-MM-DD') where lease_id = ?");
                       
                        mUpdateLeaseEndDate.setString(1, sqlNewDate.toString()); // Use java.sql.Date here
                        mUpdateLeaseEndDate.setInt(2,lease_id);
                        mUpdateLeaseEndDate.executeQuery();

                        System.out.println("Successfully edit the lease end date for lease " + lease_id + " from " + leaseEndDate + " to " + formattedDate);
                        System.out.println();
                        


                    }else if(action1 == '6'){
                        PreparedStatement mShowLease;
                        PreparedStatement mSetAptAva;
                        PreparedStatement mCheckTenant;
                        PreparedStatement mRemoveTenant;
                        PreparedStatement mRemoveHasAmen;
                        PreparedStatement mRemovePet;
                        int lease_id;
                        int tenant_id;
                        System.out.println();

                        mShowLease = conn.prepareStatement("select * from lease");
                        ResultSet rs6 = mShowLease.executeQuery();
                        System.out.println();
                        
                        

                        while (rs6.next()) {
                            
                            int aptId = rs6.getInt("apt_id");
                            Date leaseEndDate = rs6.getDate("lease_end_date");
                            lease_id = rs6.getInt("lease_id");

                            Date currentDate = new Date();

                            
                            System.out.println("aptId: " + aptId + ", leaseEndDate: " + leaseEndDate + ", currentDate: " + currentDate);

                                if (leaseEndDate.before(currentDate)) {
                                    mSetAptAva = conn.prepareStatement("UPDATE apartment SET status = 0 WHERE apt_id = ?");
                                    mSetAptAva.setInt(1, aptId);
                                    mSetAptAva.executeUpdate();

                                    mCheckTenant = conn.prepareStatement("SELECT * FROM tenant WHERE lease_id = ?");
                                    mCheckTenant.setInt(1, lease_id);
                                    
                                    ResultSet rs = mCheckTenant.executeQuery();
                                    
                                    while (rs.next()) {
                                        tenant_id = rs.getInt("tenant_id");
                                        mRemovePet = conn.prepareStatement("delete from pet where tenant_id = ?");
                                        mRemovePet.setInt(1,tenant_id);
                                        mRemovePet.executeUpdate();
                                                
                                        
                                                
                                    } 
                                    
                                    

                                    mRemoveTenant = conn.prepareStatement("delete from tenant where lease_id = ?");
                                    mRemoveTenant.setInt(1, lease_id);
                                    mRemoveTenant.executeUpdate();
                                    

                                    mRemoveHasAmen = conn.prepareStatement("delete from has_amenity where b_id = ?");
                                    mRemoveHasAmen.setInt(1,aptId);
                                    mRemoveHasAmen.executeUpdate();
                                    

                                    
                                    
                                    

                                }



                            


                            
                        }
                        System.out.println("All the apartments which have a lease that lease end date is before today have been set to available  ");
                        System.out.println("All pets related to the lease that lease end date is before today have been removed");
                        System.out.println("All tenants related to the lease that lease end date is before today are successfully removed");
                        System.out.println("All has_amenity related to the lease that lease end date is before today have been removed");

                        System.out.println();
                        


                    }

                }
                

                
            } else if (action == '2') {
                 while(true){
                    t_menu();
                    char action2 = t_prompt(in);
                    if(action2 == '4'){
                        break;
                    }else if(action2 == '1'){
                        PreparedStatement mCheckLease;
                        PreparedStatement mShowLease;
                        int lease_id;
                        double charge;
                        int num_pay;
                        Date lease_start;
                        Date lease_end;
                        System.out.println();

                        mShowLease = conn.prepareStatement("select * from lease");
                        ResultSet rs6 = mShowLease.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the leases:");
                        System.out.printf("%-30s%-30s\n", "Lease ID", "Apt ID");
                        System.out.println("---------------------------------------------------------");

                        while (rs6.next()) {
                            
                            int leaseId = rs6.getInt("lease_id");
                            
                            int aptId = rs6.getInt("apt_id");



                            


                            System.out.printf("%-30s%-30s\n", leaseId,aptId);
                        }
                        System.out.println();

                        while (true) {
                            try {
                                System.out.println("Enter the id of the lease that you want to check the payment status:");
                                lease_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckLease = conn.prepareStatement("SELECT * FROM lease WHERE lease_id = ?");
                                mCheckLease.setInt(1, lease_id);
                        
                                ResultSet rs = mCheckLease.executeQuery();
                        
                                if (rs.next()) {
                                    charge = rs.getDouble("charge");
                                    num_pay = rs.getInt("num_pay");    
                                    lease_start = rs.getDate("lease_start_date");
                                    lease_end = rs.getDate("lease_end_date");
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Lease not found in the database. Please enter a valid lease_id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid numeric lease_id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        System.out.println();
                        Date currentDate = new Date();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(lease_start);
                        calendar.add(Calendar.MONTH, num_pay);
                        Date payDate = calendar.getTime();
                        calendar.add(Calendar.MONTH, 1);
                        Date dueDate = calendar.getTime();

                        Calendar calendar1 = Calendar.getInstance();
                        calendar1.setTime(lease_end);
                        Date leaseEnd = calendar1.getTime();
                        
                        if(leaseEnd.equals(payDate)){
                            
                            System.out.println("Your lease is completed. No Amount Due for your lease. ");

                        }else if(currentDate.before(payDate)){
                            System.out.println("Amount Due for lease " + lease_id +" is : 0");

                        }else if(currentDate.before(dueDate)){
                            System.out.println("Amount Due for lease " + lease_id +" is :  " + charge);
                            System.out.println("The rent is not over due");

                        }else{
                            System.out.println("Amount Due for lease " + lease_id +" is :  " + charge);
                            System.out.println("The rent is over due");

                        }
                        System.out.println();
                        
                    }else if(action2 == '2'){
                        PreparedStatement mCheckLease;
                        PreparedStatement mShowLease;
                        PreparedStatement mRecordPay;
                        PreparedStatement mUpdateNumPay;
                        int lease_id;
                        double charge;
                        int num_pay;
                        Date lease_start;
                        Date lease_end;
                        System.out.println();

                        mShowLease = conn.prepareStatement("select * from lease");
                        ResultSet rs6 = mShowLease.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the leases:");
                        System.out.printf("%-30s%-30s\n", "Lease ID", "Apt ID");
                        System.out.println("---------------------------------------------------------");

                        while (rs6.next()) {
                            
                            int leaseId = rs6.getInt("lease_id");
                            
                            int aptId = rs6.getInt("apt_id");



                            


                            System.out.printf("%-30s%-30s\n", leaseId,aptId);
                        }
                        System.out.println();

                        while (true) {
                            try {
                                System.out.println("Enter the id of the lease that you want to make payment for:");
                                lease_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckLease = conn.prepareStatement("SELECT * FROM lease WHERE lease_id = ?");
                                mCheckLease.setInt(1, lease_id);
                        
                                ResultSet rs = mCheckLease.executeQuery();
                        
                                if (rs.next()) {
                                    charge = rs.getDouble("charge");
                                    num_pay = rs.getInt("num_pay");    
                                    lease_start = rs.getDate("lease_start_date");
                                    lease_end = rs.getDate("lease_end_date");
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Lease not found in the database. Please enter a valid lease_id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid numeric lease_id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        System.out.println();
                        Date currentDate = new Date();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(lease_start);
                        calendar.add(Calendar.MONTH, num_pay);
                        Date payDate = calendar.getTime();
                        calendar.add(Calendar.MONTH, 1);
                        Date dueDate = calendar.getTime();

                        Calendar calendar1 = Calendar.getInstance();
                        calendar1.setTime(lease_end);
                        Date leaseEnd = calendar1.getTime();

                        Boolean needPay = true;
                        
                        if(leaseEnd.equals(payDate)){
                            
                            System.out.println("Your lease is completed. No Amount Due for your lease. You don't need to pay now.");
                            needPay = false;

                        }else if(currentDate.before(payDate)){
                            System.out.println("Amount Due for lease " + lease_id +" is : 0. You don't need to pay now.");
                            needPay = false;

                        }else if(currentDate.before(dueDate)){
                            System.out.println("Amount Due for lease " + lease_id +" is :  " + charge);
                            System.out.println("The rent is not over due");

                        }else{
                            System.out.println("Amount Due for lease " + lease_id +" is :  " + charge);
                            System.out.println("The rent is over due");

                        }
                        System.out.println();
                        while (needPay) {
                            String pay = "";

                            pay_menu();
                            char action9 = pay_prompt(in);
                            if(action9 == '1'){
                                pay = "credit card";
                                while (true) {
                                    System.out.println("Enter your credit card number:");
                                    String input = in1.nextLine();

                                    // Validate if the input is a pure number
                                    if (isNumeric(input)) {
                                        break;
                                    } else {
                                        System.out.println("Invalid input. Please enter a valid credit card number.");
                                    }
                                    
                                }
                                
                            
                            }else if(action9 == '2'){
                                pay = "debit card";
                                while (true) {
                                    System.out.println("Enter your debit card number:");
                                    String input = in1.nextLine();

                                    // Validate if the input is a pure number
                                    if (isNumeric(input)) {
                                        break;
                                    } else {
                                        System.out.println("Invalid input. Please enter a valid debit card number.");
                                    }
                                    
                                }
                            
                            }else if(action9 == '3'){
                                pay = "cryptocurrency";
                                while (true) {
                                    System.out.println("Enter your cryptocurrency card number:");
                                    String input = in1.nextLine();

                                    // Validate if the input is a pure number
                                    if (isNumeric(input)) {
                                        break;
                                    } else {
                                        System.out.println("Invalid input. Please enter a valid cryptocurrency card number.");
                                    }
                                    
                                }
                            
                            }
                            Date currentDate1 = new Date();
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTime(currentDate1);
                            
                            Date newCurrentDate = calendar2.getTime();
                            
                            
                            java.sql.Date sqlNewCurrentDate = new java.sql.Date(newCurrentDate.getTime());


                            mRecordPay = conn.prepareStatement("insert into payment (pay_date,pay_amount,pay_method,lease_id) values (TO_DATE(?, 'YYYY-MM-DD'),?,?,?)");
                            mRecordPay.setString(1, sqlNewCurrentDate.toString());
                            mRecordPay.setDouble(2,charge);
                            mRecordPay.setString(3,pay);
                            mRecordPay.setInt(4, lease_id);
                            int rowsAffected = mRecordPay.executeUpdate();
                            if (rowsAffected > 0) {
                                Statement stmt = conn.createStatement();
                                ResultSet rs1 = stmt.executeQuery("SELECT pay_id_seq.CURRVAL FROM DUAL");
                                if (rs1.next()) {
                                    int generatedId = rs1.getInt(1);
                                    num_pay++;
                                    mUpdateNumPay = conn.prepareStatement("update lease set num_pay = ? where lease_id = ?");
                                    mUpdateNumPay.setInt(1,num_pay);
                                    mUpdateNumPay.setInt(2, lease_id);
                                    mUpdateNumPay.executeUpdate();
                                    System.out.println("Payment process successfully for lease " + lease_id +". Your payment ID: " + generatedId);
                                    System.out.println();
                                    break;
                                } else {
                                    System.out.println("Payment process successfully for lease " + lease_id +", but couldn't retrieve the generated ID.");
                                    System.out.println();
                                    break;
                                }
                            } else {
                                System.out.println("Payment process failed");
                                System.out.println();
                                break;
                            }
                            
                            
                        }

                        
                        


                    }else if(action2 == '3'){
                        PreparedStatement mShowProTen;
                        PreparedStatement mCheckProTen;
                        PreparedStatement mUpdateInfo;
                        int pro_id;
                        String contact_info;
                        System.out.println();

                        mShowProTen = conn.prepareStatement("select * from prospective_tenant");
                        ResultSet rs5 = mShowProTen.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the prospective tenants:");
                        System.out.printf("%-30s%-30s\n", "Prospective Tenant ID", "Prospective Tenant Name");
                        System.out.println("---------------------------------------------------------");

                        while (rs5.next()) {
                            String proName = rs5.getString("pro_name");
                            int proId = rs5.getInt("pro_tenant_id");
                            


                            System.out.printf("%-30s%-30s\n", proId,proName);
                        }
                        System.out.println();
                        while (true) {
                            try {
                                System.out.println("Enter the prospective tenant id of the person you want to edit the contact info:");
                                pro_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckProTen = conn.prepareStatement("SELECT * FROM prospective_tenant WHERE pro_tenant_id = ?");
                                mCheckProTen.setInt(1, pro_id);
                        
                                ResultSet rs = mCheckProTen.executeQuery();
                        
                                if (rs.next()) {
                                    
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Prospective tenant id not found in the database. Please enter a valid prospective tenant id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid prospective tenant id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        System.out.println("Enter your new contact infomation:");
                        contact_info = in1.nextLine();
                        System.out.println();

                        mUpdateInfo = conn.prepareStatement("update prospective_tenant set contact_info = ? where pro_tenant_id =?");
                        mUpdateInfo.setString(1, contact_info);
                        mUpdateInfo.setInt(2,pro_id);
                        mUpdateInfo.executeQuery();
                        System.out.println("Information for prospective tenant " + pro_id + "updated successfully");
                        System.out.println();





                    }

                }
            } else if (action == '3') {
                 while(true){
                    cm_menu();
                    char action3 = cm_prompt(in);
                    if(action3 == '3'){
                        break;
                    }else if(action3 == '1'){
                        PreparedStatement mUpdateProperty;
                        String pro_name;
                        String address;
                        System.out.println("Enter the property name:");
                        pro_name = in1.nextLine();
                        System.out.println("Enter the address of the property:");
                        address = in1.nextLine();

                        mUpdateProperty = conn.prepareStatement("insert into property (prop_name, address) values (?, ?)");
                        mUpdateProperty.setString(1, pro_name);
                        mUpdateProperty.setString(2, address);
                        
                        int rowsAffected = mUpdateProperty.executeUpdate();
                            if (rowsAffected > 0) {
                                Statement stmt = conn.createStatement();
                                ResultSet rs1 = stmt.executeQuery("SELECT prop_id_seq.CURRVAL FROM DUAL");
                                if (rs1.next()) {
                                    int generatedId = rs1.getInt(1);
                                    
                                    
                                    System.out.println("Property created successfully. Your property ID: " + generatedId);
                                    System.out.println();
                                    
                                } else {
                                    System.out.println("Property created successfully, but couldn't retrieve the generated ID.");
                                    System.out.println();
                                    
                                }
                            } else {
                                System.out.println("Property creation failed");
                                System.out.println();
                                
                            }
                        



                    }else if (action3 == '2'){
                        PreparedStatement mUpdateApartment;
                        PreparedStatement mShowPro;
                        PreparedStatement mCheckPro;
                        int pro_id;

                        System.out.println();

                        mShowPro = conn.prepareStatement("select * from property");
                        ResultSet rs5 = mShowPro.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the properties:");
                        System.out.printf("%-30s%-30s%-30s\n", "Property ID", "Property Name","Address");
                        System.out.println("---------------------------------------------------------");

                        while (rs5.next()) {
                            String proName = rs5.getString("prop_name");
                            int proId = rs5.getInt("prop_id");
                            String address = rs5.getString("address");
                            


                            System.out.printf("%-30s%-30s%-30s\n", proId,proName,address);
                        }
                        System.out.println();
                        while (true) {
                            try {
                                System.out.println("Enter the property id of the property you want to add apartment:");
                                pro_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckPro = conn.prepareStatement("SELECT * FROM property WHERE prop_id = ?");
                                mCheckPro.setInt(1, pro_id);
                        
                                ResultSet rs = mCheckPro.executeQuery();
                        
                                if (rs.next()) {
                                    
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Property id not found in the database. Please enter a valid property id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid property id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        System.out.println();
                        String apt_name;
                        double monthly_rent;
                        double security_deposit;
                        double size;
                        int num_bedroom;
                        int num_bathroom;
                        System.out.println("Enter the apartment name:");
                        apt_name = in1.nextLine();

                        // Validate and get monthly rent
                        System.out.println("Enter the monthly rent of the apartment (between 500 and 4000):");
                        monthly_rent = validateDoubleInput(in1, 500, 4000);

                        // Validate and get security deposit
                        System.out.println("Enter the security deposit of the apartment (between 100 and 500):");
                        security_deposit = validateDoubleInput(in1, 100, 500);

                        // Validate and get apartment size
                        System.out.println("Enter the size in square inches of the apartment:");
                        size = validateDoubleInput(in1, Double.MIN_VALUE, Double.MAX_VALUE);

                        // Validate and get number of bedrooms
                        System.out.println("Enter the number of bedrooms of the apartment (between 2 and 6):");
                        num_bedroom = validateIntInput(in1, 2, 6);

                        // Validate and get number of bathrooms
                        System.out.println("Enter the number of bathrooms of the apartment (between 1 and 4):");
                        num_bathroom = validateIntInput(in1, 1, 4);


                        


                        mUpdateApartment = conn.prepareStatement("insert INTO apartment (prop_id, apt_name, monthly_rent, security_deposit, a_size, num_bedroom, num_bathroom, status) VALUES (?, ?,  ?, ?, ?,?, ?, 0)");
                        mUpdateApartment.setInt(1, pro_id);
                        mUpdateApartment.setString(2, apt_name);
                        mUpdateApartment.setDouble(3, monthly_rent);
                        mUpdateApartment.setDouble(4, security_deposit);
                        mUpdateApartment.setDouble(5, size);
                        mUpdateApartment.setInt(6, num_bedroom);
                        mUpdateApartment.setInt(7, num_bathroom);

                        

                        int rowsAffected = mUpdateApartment.executeUpdate();
                            if (rowsAffected > 0) {
                                Statement stmt = conn.createStatement();
                                ResultSet rs1 = stmt.executeQuery("SELECT apt_id_seq.CURRVAL FROM DUAL");
                                if (rs1.next()) {
                                    int generatedId = rs1.getInt(1);
                                    
                                    
                                    System.out.println("Apartment created successfully.  Apartment ID: " + generatedId);
                                    System.out.println();
                                    
                                } else {
                                    System.out.println("Apartment created successfully, but couldn't retrieve the generated ID.");
                                    System.out.println();
                                    
                                }
                            } else {
                                System.out.println("Apartment creation failed");
                                System.out.println();
                                
                            }
                    }

                }
            } else if (action == '4') {
                while(true){
                    fm_menu();
                    char action4 = fm_prompt(in);
                    if(action4 == '3'){
                        break;
                    }else if(action4 == '1'){
                        PreparedStatement mShowPro;
                        PreparedStatement mCheckPro;
                        PreparedStatement mGetNumApt;
                        PreparedStatement mGetRentApt;
                        PreparedStatement mGetNumAvaApt;
                        PreparedStatement mGetNumAmen;
                        PreparedStatement mGetProfit;

                        int pro_id;

                        System.out.println();

                        mShowPro = conn.prepareStatement("select * from property");
                        ResultSet rs5 = mShowPro.executeQuery();
                        System.out.println();
                        
                        System.out.println("Here are all the properties:");
                        System.out.printf("%-30s%-30s%-30s\n", "Property ID", "Property Name","Address");
                        System.out.println("---------------------------------------------------------");

                        while (rs5.next()) {
                            String proName = rs5.getString("prop_name");
                            int proId = rs5.getInt("prop_id");
                            String address = rs5.getString("address");
                            


                            System.out.printf("%-30s%-30s%-30s\n", proId,proName,address);
                        }
                        System.out.println();
                        while (true) {
                            try {
                                System.out.println("Enter the property id of the property you want create the financial report for:");
                                pro_id = in1.nextInt();
                                in1.nextLine();  // Consume the newline character
                        
                                mCheckPro = conn.prepareStatement("SELECT * FROM property WHERE prop_id = ?");
                                mCheckPro.setInt(1, pro_id);
                        
                                ResultSet rs = mCheckPro.executeQuery();
                        
                                if (rs.next()) {
                                    
                                    
                                    break;
                                    
                                } else {
                                    System.out.println("Property id not found in the database. Please enter a valid property id.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a valid property id.");
                                in1.nextLine();  // Consume the invalid input
                            }
                        }
                        System.out.println();
                        System.out.println("Financial Report for property " + pro_id);
                        System.out.println();

                        mGetNumApt = conn.prepareStatement("select count(*) from apartment where prop_id = ?");
                        mGetNumApt.setInt(1, pro_id);

                        ResultSet rs = mGetNumApt.executeQuery();
                        if (rs.next()) {
                            int count = rs.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%54s", "Number of apartments for property " + pro_id + " :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No apartments found for property ID: " + pro_id);
                        }

                        mGetRentApt = conn.prepareStatement("select count(*) from apartment where prop_id = ? and status = 1");
                        mGetRentApt.setInt(1, pro_id);

                        ResultSet rs1 = mGetRentApt.executeQuery();
                        if (rs1.next()) {
                            int count = rs1.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%54s", "Number of rented apartments for property " + pro_id + " :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No rented apartments found for property ID: " + pro_id);
                        }

                        mGetNumAvaApt = conn.prepareStatement("select count(*) from apartment where prop_id = ? and status = 0");
                        mGetNumAvaApt.setInt(1, pro_id);

                        ResultSet rs2 = mGetNumAvaApt.executeQuery();
                        if (rs2.next()) {
                            int count = rs2.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%54s", "Number of available apartments for property " + pro_id + " :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No available apartments found for property ID: " + pro_id);
                        }

                        mGetNumAmen = conn.prepareStatement("select count(*) from amenity where prop_id = ?");
                        mGetNumAmen.setInt(1, pro_id);

                        ResultSet rs3 = mGetNumAmen.executeQuery();
                        if (rs3.next()) {
                            int count = rs3.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%54s", "Number of public amenity for property " + pro_id + " :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No public amenity found for property ID: " + pro_id);
                        }

                        mGetProfit = conn.prepareStatement("select sum(charge*num_pay) from lease where apt_id in (select apt_id from apartment where prop_id = ?)");
                        mGetProfit.setInt(1, pro_id);

                        ResultSet rs4 = mGetProfit.executeQuery();
                        if (rs4.next()) {
                            double profit = rs4.getDouble(1); // Assuming the count is in the first column
                            System.out.printf("%54s", "Total profit that property " + pro_id + " has made so far :    ");
                            System.out.println(profit);
                        } else {
                            System.out.println("No profit for property ID: " + pro_id);
                        }
                        System.out.println();

                        


                    }else if(action4 == '2'){
                        PreparedStatement mGetNumApt;
                        PreparedStatement mGetRentApt;
                        PreparedStatement mGetNumAvaApt;
                        PreparedStatement mGetNumAmen;
                        PreparedStatement mGetProfit;

                        

                        System.out.println();

                       
                        System.out.println();
                        System.out.println("Financial Report for entire enterprise " );
                        System.out.println();

                        mGetNumApt = conn.prepareStatement("select count(*) from apartment");
                        

                        ResultSet rs = mGetNumApt.executeQuery();
                        if (rs.next()) {
                            int count = rs.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%65s", "Number of apartments for entire enterprise :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No apartments found for entire enterprise" );
                        }

                        mGetRentApt = conn.prepareStatement("select count(*) from apartment where status = 1");
                        

                        ResultSet rs1 = mGetRentApt.executeQuery();
                        if (rs1.next()) {
                            int count = rs1.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%65s", "Number of rented apartments for entire enterprise :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No rented apartments found for entire enterprise" );
                        }

                        mGetNumAvaApt = conn.prepareStatement("select count(*) from apartment where status = 0");
                        

                        ResultSet rs2 = mGetNumAvaApt.executeQuery();
                        if (rs2.next()) {
                            int count = rs2.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%65s", "Number of available apartments for entire enterprise :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No available apartments found for entire enterprise");
                        }

                        mGetNumAmen = conn.prepareStatement("select count(*) from amenity");
                        

                        ResultSet rs3 = mGetNumAmen.executeQuery();
                        if (rs3.next()) {
                            int count = rs3.getInt(1); // Assuming the count is in the first column
                            System.out.printf("%65s", "Number of public amenity for entire enterprise :    ");
                            System.out.println(count);
                        } else {
                            System.out.println("No public amenity found for entire enterprise");
                        }

                        mGetProfit = conn.prepareStatement("select sum(charge*num_pay) from lease");
                        

                        ResultSet rs4 = mGetProfit.executeQuery();
                        if (rs4.next()) {
                            double profit = rs4.getDouble(1); // Assuming the count is in the first column
                            System.out.printf("%65s", "Total profit that entire enterprise has made so far :    ");
                            System.out.println(profit);
                        } else {
                            System.out.println("No profit for entire enterprise" );
                        }
                        System.out.println();

                    }

                }
            }else if (action == '5') {
                System.out.println("Thank you for using Eastside Uncommons App!! Have a nice day!!");
                conn.close();
                System.exit(0);
            } 
            System.out.println();
        }
       
            }catch (SQLException e) {
                e.printStackTrace();
            }



        
    }
    public static String capitalizeFirstLetter(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }
    
}
