public class Librarian {
    private String nameoflibrarian;
    private int salary;
    private int experienceyears;
    private static int numboflibrarian=0;

    public Librarian() {numboflibrarian++;}
    public Librarian(String nameoflibrarian,int salary,int experienceyears) {
        this.nameoflibrarian=nameoflibrarian;
        setExperienceyears(experienceyears);
        setSalary(salary);
        numboflibrarian++;
    }

    public String getNameoflibrarian() {return nameoflibrarian;}
    public void setNameoflibrarian(String nameoflibrarian) {this.nameoflibrarian = nameoflibrarian;}

    public int getExperienceyears() {return  experienceyears;}
    public void setExperienceyears(int experienceyears) {
        if (experienceyears > 0) {                  // валидация
            this.experienceyears = experienceyears;
        } else {
            System.out.println("Experience cant be negative");
        }
    }

    public int getSalary() {return salary;}
    public void setSalary(int salary) {this.salary = salary;}

    public String levelofexpe() {
        if (experienceyears < 2) {return "Junior";}
        else if (experienceyears < 5) {return "Middle";}
        else {return "Senior";}
    }

    public void raisesalary(int percent) {
        salary=salary+salary*percent/100;
        System.out.println("Librarian "+ nameoflibrarian + "'s salary="+salary);
    }
    public static int getNumboflibrarian() {return numboflibrarian;}
}