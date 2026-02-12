class University {

    String name;
    String city;

    University(String name, String city) {
        this.name = name;
        this.city = city;
    }
    class Department {
        String departmentName;
        String headOfDepartment;
        Department(String departmentName, String headOfDepartment) {
            this.departmentName = departmentName;
            this.headOfDepartment = headOfDepartment;
        }
        void showDetails() {
            System.out.println("Welcome to " + name);
            System.out.println("Located in the vibrant city of " + city);
            System.out.println("Home to the " + departmentName + " department");
            System.out.println("Guided by " + headOfDepartment);
            System.out.println("---");
        }
    }

    void welcomeDepartment() {
        Department compSci = new Department("Computer Science", "Dr. Sharma");
        compSci.showDetails();
    }

    public static void main(String[] args) {
        University myUniversity = new University("KIIT University", "Bhubaneswar");
        myUniversity.welcomeDepartment();
    }
}
