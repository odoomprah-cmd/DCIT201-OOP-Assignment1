public class Intern extends Employee {

    public Intern(String name, int staffId) {
        super(name, staffId,1200); // interns get stipend.
    }
    @Override
    public String getRole() {
        return "Intern";
    }
    
}
