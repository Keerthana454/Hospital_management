import java.util.*;
import java.time.LocalDate;

public class Demo {
    static class Patient {
        int id;
        String name;
        int age;
        String gender;
        Patient(int id, String name, int age, String gender) {
            this.id=id;
            this.name=name;
            this.age=age;
            this.gender=gender;
        }
        public String toString() {
            return String.format("[%d] %s, %d, %s",id,name,age,gender);
        }
    }
    static class Doctor {
        int id;
        String name;
        String specialization;
        Doctor(int id, String name, String specialization) {
            this.id=id;
            this.name=name;
            this.specialization=specialization;
        }
        public String toString() {
            return String.format("[%d] Dr. %s - %s",id,name,specialization);
        }
    }
    static class Appointment {
        int id;
        int patientId;
        int doctorId;
        LocalDate date;
        Appointment(int id, int patientId, int doctorId, LocalDate date) {
            this.id=id;
            this.patientId=patientId;
            this.doctorId=doctorId;
            this.date=date;
        }
        public String toString() {
            return String.format("[%d] Patient : %d Doctor : %d on %s", id,patientId,doctorId,date);
        }
    }

    //Data store
    static List<Patient> patients = new ArrayList<>();
    static List<Doctor> doctors = new ArrayList<>();
    static List<Appointment> appointments = new ArrayList<>();
    static int nextPatientId = 1, nextDoctorId = 1, nextAppointmentId = 1;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Welcome to Hospital Management");
        lookMenu();
    }
    static void lookMenu() {
        while (true) {
            System.out.println("\n==========Menu========");
            System.out.println("1. Add Patient --- ");
            System.out.println("2. List Patient --- ");
            System.out.println("3. Delete Patient --- ");
            System.out.println("4. Add doctor --- ");
            System.out.println("5. List doctors --- ");
            System.out.println("7. Book Appointment --- ");
            System.out.println("8. List Appointment --- ");
            System.out.println("9. Cancel Appointment --- ");
            System.out.println("0. Exit ");
            System.out.println("Choose : ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                    addPatient();
                        
                        break;
                    case "2":
                    listPatients();
                        break;
                    case "3":
                    deletePatient();
                        break;
                    case "4":
                    addDoctor();
                        break;
                    case "5":
                    listDoctors();
                        break;
                    case "6":
                    deleteDoctor();
                        break;
                    case "7":
                    bookAppointment();
                        break;
                    case "8":
                    listAppointments();
                        break;
                    case "9":
                    cancelAppointment();
                        break;
                    case "0":
                    System.out.println("Goodbye!");
                    return;
                
                
                    default:
                    System.out.println("Invalid choice.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            
        }
    }

    //Patient
    static void addPatient() {
        System.out.println("Name : ");
        String name = sc.nextLine().trim();
        System.out.print("Age: "); int age = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Gender: "); String gender = sc.nextLine().trim();
        Patient p = new Patient(nextPatientId++, name, age, gender);
        patients.add(p);
        System.out.println("Added: " + p);
    }

    static void listPatients() {
        if (patients.isEmpty()) System.out.println("No patients.");
        else patients.forEach(System.out::println);
    }

    static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        boolean removed = patients.removeIf(p -> p.id == id);
        System.out.println(removed ? "Patient deleted." : "Patient not found.");
    }

    static void addDoctor() {
        System.out.print("Name: "); String name = sc.nextLine().trim();
        System.out.print("Specialization: "); String spec = sc.nextLine().trim();
        Doctor d = new Doctor(nextDoctorId++, name, spec);
        doctors.add(d);
        System.out.println("Added: " + d);
    }

    static void listDoctors(){
        if (doctors.isEmpty()) System.out.println("No doctors.");
        else doctors.forEach(System.out::println);
    }

    static void deleteDoctor() {
        System.out.print("Enter Doctor ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        boolean removed = doctors.removeIf(d -> d.id == id);
        System.out.println(removed ? "Doctor deleted." : "Doctor not found.");
    }

    //appointments
    static void bookAppointment(){
        if (patients.isEmpty() || doctors.isEmpty()) {
            System.out.println("Need at least one patient and one doctor to book.");
            return;
        }
        listPatients();
        System.out.print("Patient ID: "); int pid = Integer.parseInt(sc.nextLine().trim());
        if (patients.stream().noneMatch(p -> p.id == pid)) { System.out.println("Invalid patient id."); return; }

        listDoctors();
        System.out.print("Doctor ID: "); int did = Integer.parseInt(sc.nextLine().trim());
        if (doctors.stream().noneMatch(d -> d.id == did)) { System.out.println("Invalid doctor id."); return; }

        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine().trim());
        Appointment a = new Appointment(nextAppointmentId++, pid, did, date);
        appointments.add(a);
        System.out.println("Booked: " + a);
    }

    static void listAppointments(){
        if (appointments.isEmpty()) {
            System.out.println("No appointments.");
            return;
        }
        for (Appointment a : appointments) {
            System.out.println(a);
            String pname = patients.stream().filter(p->p.id==a.patientId).map(p->p.name).findFirst().orElse("N/A");
            String dname = doctors.stream().filter(d->d.id==a.doctorId).map(d->d.name).findFirst().orElse("N/A");
            System.out.println("   Patient: " + pname + ", Doctor: " + dname);
        }
    }
    static void cancelAppointment() {
        System.out.print("Appointment ID to cancel: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        boolean removed = appointments.removeIf(a -> a.id == id);
        System.out.println(removed ? "Appointment cancelled." : "Appointment not found.");
    }
}
