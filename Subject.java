public class Subject {

    //Encapsulation for data protection
    private String name;
    private int hours;
    private String grade;


    // Constructor to initialize a new Subject object
    public Subject(String name, int hours, String grade) {

        this.name = name;
        this.hours = hours;
        this.grade = grade;

    }

    // Getters for read-only values access to private fields
    public String getName() {

        return name;

    }

    public int getHours() {

        return hours;

    }

    public String getGrade() {

        return grade;

    }


    // Get Points: Convert letter grade to GPA points (4.0 scale)
    public double getPoints() {

        switch (grade) {

            case "A":
                return 4.0;

            case "B":
                return 3.0;

            case "C":
                return 2.0;

            case "D":
                return 1.0;

            case "F":
                return 0.0;

            // Fallback for any unexpected grade value
            default:
                return 0.0;

        }

    }

}