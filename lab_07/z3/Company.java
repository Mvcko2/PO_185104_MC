package z3;

public class Company {
    private String name;

    public Company(String name) {
        this.name = name;
    }

    public class Department{
        private String name;

        public Department(String name) {
            this.name = name;
        }

        public void printNames(){
            System.out.println("Company: " + Company.this.name +
                    " Departament: " + this.name);

        }
    }
}
