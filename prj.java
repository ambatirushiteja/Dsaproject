package java1;
import java.util.*;
class PatientNode {
    int id;
    String name;
    String disease;
    String visitHistory;
    PatientNode next;
}
class QueueNode {
    int patientId;
    String patientName;
    QueueNode next;
}
public class  DSAPROJECT{
    Scanner sc = new Scanner(System.in);
    PatientNode head = null;
    Stack<String> history = new Stack<>();
    int[] doctorId = new int[10];
    String[] doctorName = new String[10];
    String[] department = new String[10];
    int doctorCount = 0;
    int[] appointmentPatient = new int[20];
    int[] appointmentDoctor = new int[20];
    int appointmentCount = 0;
    String[] medicines = {"Aspirin","Dolo","Paracetamol","VitaminC","ORS","Azithromycine"};
    QueueNode front = null;
    QueueNode rear = null;
    public DSAPROJECT() {
            sortMedicines();
            PatientNode p1 = new PatientNode();
            p1.id = 101;
            p1.name = "Rahul";
            p1.disease = "Fever";
            p1.visitHistory = "Visited previously";

            PatientNode p2 = new PatientNode();
            p2.id = 102;
            p2.name = "Anita";
            p2.disease = "Cold";
            p2.visitHistory = "Visited previously";

            PatientNode p3 = new PatientNode();
            p3.id = 103;
            p3.name = "Ramesh";
            p3.disease = "Headache";
            p3.visitHistory = "Visited previously";

            PatientNode p4 = new PatientNode();
            p4.id = 104;
            p4.name = "Sita";
            p4.disease = "Cough";
            p4.visitHistory = "First Visit";

            PatientNode p5 = new PatientNode();
            p5.id = 105;
            p5.name = "Arjun";
            p5.disease = "Back Pain";
            p5.visitHistory = "Visited previously";

            PatientNode p6 = new PatientNode();
            p6.id = 106;
            p6.name = "Kiran";
            p6.disease = "Fever";
            p6.visitHistory = "First Visit";

            PatientNode p7 = new PatientNode();
            p7.id = 107;
            p7.name = "Priya";
            p7.disease = "Stomach Pain";
            p7.visitHistory = "Visited previously";

            PatientNode p8 = new PatientNode();
            p8.id = 108;
            p8.name = "Vikram";
            p8.disease = "Migraine";
            p8.visitHistory = "First Visit";
            head = p1;
            p1.next = p2;
            p2.next = p3;
            p3.next = p4;
            p4.next = p5;
            p5.next = p6;
            p6.next = p7;
            p7.next = p8;
            p8.next = null;
            
            doctorId[0] = 201;
            doctorName[0] = "Dr Sharma";
            department[0] = "Cardiology";

            doctorId[1] = 202;
            doctorName[1] = "Dr Mehta";
            department[1] = "Neurology";

            doctorId[2] = 203;
            doctorName[2] = "Dr Rao";
            department[2] = "General Medicine";

            doctorId[3] = 204;
            doctorName[3] = "Dr Patel";
            department[3] = "Orthopedics";

            doctorId[4] = 205;
            doctorName[4] = "Dr Singh";
            department[4] = "Dermatology";

            doctorId[5] = 206;
            doctorName[5] = "Dr Reddy";
            department[5] = "ENT";

            doctorId[6] = 207;
            doctorName[6] = "Dr Khan";
            department[6] = "Pediatrics";

            doctorId[7] = 208;
            doctorName[7] = "Dr Nair";
            department[7] = "Gynecology";

            doctorCount = 8;
        }
    public void sortMedicines() {

        for (int i = 1; i < medicines.length; i++) {

            String key = medicines[i];
            int j = i - 1;

            while (j >= 0 && medicines[j].compareTo(key) > 0) {
                medicines[j + 1] = medicines[j];
                j--;
            }

            medicines[j + 1] = key;
        }
    }
    public void addPatient() {

        PatientNode newNode = new PatientNode();

        System.out.print("Enter Patient ID: ");
        newNode.id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        newNode.name = sc.nextLine();

        System.out.print("Enter Disease / Problem: ");
        newNode.disease = sc.nextLine();

        newNode.visitHistory = "No visits yet";
        newNode.next = null;

        if (head == null)
            head = newNode;
        else {

            PatientNode temp = head;

            while (temp.next != null)
                temp = temp.next;

            temp.next = newNode;
        }

        history.push("Added patient " + newNode.name);

        System.out.println("Patient Added Successfully");
    }
    public void viewPatients() {

        if (head == null) {
            System.out.println("No Patients Found");
            return;
        }

        PatientNode temp = head;

        while (temp != null) {

            System.out.println("ID: " + temp.id +
                    " Name: " + temp.name +
                    " Disease: " + temp.disease);

            temp = temp.next;
        }
    }
    public void searchPatient() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        PatientNode temp = head;

        while (temp != null) {

            if (temp.id == id) {

                System.out.println("Patient Found");
                System.out.println("ID: " + temp.id);
                System.out.println("Name: " + temp.name);
                System.out.println("Disease: " + temp.disease);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Patient Not Found");
    }
    public void addVisitHistory() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        PatientNode temp = head;

        while (temp != null) {

            if (temp.id == id) {

                System.out.print("Enter Visit Details: ");
                temp.visitHistory = sc.nextLine();

                history.push("Updated visit history");

                System.out.println("Visit History Updated");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Patient Not Found");
    }

    public void viewVisitHistory() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        PatientNode temp = head;

        while (temp != null) {

            if (temp.id == id) {

                System.out.println("Visit History: " + temp.visitHistory);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Patient Not Found");
    }
    public void addDoctor() {

        if(doctorCount == doctorId.length){
            System.out.println("Doctor list full");
            return;
        }

        System.out.print("Enter Doctor ID: ");
        doctorId[doctorCount] = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        doctorName[doctorCount] = sc.nextLine();

        System.out.print("Enter Department: ");
        department[doctorCount] = sc.nextLine();

        history.push("Added doctor " + doctorName[doctorCount]);

        doctorCount++;

        System.out.println("Doctor Added");
    }

    public void viewDoctors() {

        if (doctorCount == 0) {
            System.out.println("No Doctors Found");
            return;
        }

        for (int i = 0; i < doctorCount; i++) {

            System.out.println("ID: " + doctorId[i] +
                    " Name: " + doctorName[i] +
                    " Dept: " + department[i]);
        }
    }
    public void searchDoctor() {

        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();

        for(int i = 0; i < doctorCount; i++) {

            if(doctorId[i] == id) {

                System.out.println("Doctor Found");
                System.out.println("ID: " + doctorId[i]);
                System.out.println("Name: " + doctorName[i]);
                System.out.println("Department: " + department[i]);
                return;
            }
        }

        System.out.println("Doctor Not Found");
    }
    public void bookAppointment() {

        if(appointmentCount == appointmentPatient.length){
            System.out.println("Appointment list full");
            return;
        }

        System.out.print("Enter Patient ID: ");
        appointmentPatient[appointmentCount] = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        appointmentDoctor[appointmentCount] = sc.nextInt();

        appointmentCount++;

        history.push("Booked Appointment");

        System.out.println("Appointment Booked");
    }

    public void viewAppointments() {

        if (appointmentCount == 0) {
            System.out.println("No Appointments");
            return;
        }

        for (int i = 0; i < appointmentCount; i++) {

            System.out.println("Patient ID: " +
                    appointmentPatient[i] +
                    " Doctor ID: " +
                    appointmentDoctor[i]);
        }
    }
    public void searchMedicine(){

        sc.nextLine();

        System.out.print("Enter Medicine Name: ");
        String key = sc.nextLine();

        int low=0;
        int high=medicines.length-1;

        while(low<=high){

            int mid=(low+high)/2;

            int result=medicines[mid].compareToIgnoreCase(key);

            if(result==0){
                System.out.println("Medicine Available: "+medicines[mid]);
                return;
            }
            else if(result<0)
                low=mid+1;
            else
                high=mid-1;
        }

        System.out.println("Medicine Out of stock");
    }
    public void addPatientToQueue(){

        QueueNode newNode=new QueueNode();

        System.out.print("Enter Patient ID: ");
        newNode.patientId=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        newNode.patientName=sc.nextLine();

        newNode.next=null;

        if(rear==null)
            front=rear=newNode;

        else{

            rear.next=newNode;
            rear=newNode;
        }

        System.out.println("Patient added to queue");
    }

    public void servePatient(){

        if(front==null){

            System.out.println("Queue Empty");
            return;
        }

        System.out.println("Serving Patient: "+front.patientName);

        front=front.next;

        if(front==null)
            rear=null;
    }

    public void viewQueue(){

        if(front==null){

            System.out.println("Queue Empty");
            return;
        }

        QueueNode temp=front;

        while(temp!=null){

            System.out.println(temp.patientId+" - "+temp.patientName);

            temp=temp.next;
        }
    }
    public void undoOperation(){

        if(history.isEmpty())
            System.out.println("Nothing to Undo");

        else
            System.out.println("Undo: "+history.pop());
    }

    public void viewHistory(){

        System.out.println(history);
    }

    public static void main(String[] args) {

        DSAPROJECT obj = new DSAPROJECT();

        int choice;

        do{

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");

            System.out.println("1 Add Patient");
            System.out.println("2 View Patients");
            System.out.println("3 Search Patient");
            System.out.println("4 Add Visit History");
            System.out.println("5 View Visit History");
            System.out.println("6 Add Doctor");
            System.out.println("7 View Doctors");
            System.out.println("8 Search Doctor");
            System.out.println("9 Book Appointment");
            System.out.println("10 View Appointments");
            System.out.println("11 Search Medicine");
            System.out.println("12 Add Patient to Queue");
            System.out.println("13 Serve Patient");
            System.out.println("14 View Queue");
            System.out.println("15 Undo Operation");
            System.out.println("16 View History");
            System.out.println("17 Exit");

            System.out.print("Enter Choice: ");
            choice=obj.sc.nextInt();

            switch(choice){

                case 1: obj.addPatient(); break;
                case 2: obj.viewPatients(); break;
                case 3: obj.searchPatient(); break;
                case 4: obj.addVisitHistory(); break;
                case 5: obj.viewVisitHistory(); break;
                case 6: obj.addDoctor(); break;
                case 7: obj.viewDoctors(); break;
                case 8: obj.searchDoctor(); break;
                case 9: obj.bookAppointment(); break;
                case 10: obj.viewAppointments(); break;
                case 11: obj.searchMedicine(); break;
                case 12: obj.addPatientToQueue(); break;
                case 13: obj.servePatient(); break;
                case 14: obj.viewQueue(); break;
                case 15: obj.undoOperation(); break;
                case 16: obj.viewHistory(); break;
                case 17: System.out.println("Thank You"); break;
                default: System.out.println("Invalid Choice");
            }

        }while(choice!=17);
    }
}
