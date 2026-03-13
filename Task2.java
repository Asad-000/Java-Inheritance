class Course {
    protected String courseCode;
    protected String courseName;
    protected int courseCredits;

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public void setCourseCredits(int courseCredits) {
        this.courseCredits = courseCredits;
    }

    public String getCourseCode() {
        return courseCode;
    }
    public String getCourseName() {
        return courseName;
    }
    public int getCourseCredits() {
        return courseCredits;
    }
}

class UndergraduateCourse extends Course {
    protected String departmentName;
    protected int level;

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    public void setLevel(int level) {
        this.level = level;
    }
}

class Register extends UndergraduateCourse {
    private Course course;
    private int numStudents;
    private int maxStudents;
    private boolean isClosed;

    public void setCourse(Course course) {
        this.course = course;
        this.courseCode = course.getCourseCode();
        this.courseName = course.getCourseName();
        this.courseCredits = course.getCourseCredits();
    }
    public void setNumStudents(int numStudents) {
        this.numStudents = numStudents;
    }
    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }
    public void setIsClosed(boolean isClosed) {
        this.isClosed = isClosed;
    }
    public int getNumStudents() {
        return numStudents;
    }
    public int getMaxStudents() {
        return maxStudents;
    }
    public boolean getIsClosed() {
        return isClosed;
    }

    public void registerStudent() {
        if (isClosed) {
            System.out.println("Cannot register student. Course registration is closed.");
        } else if (numStudents < maxStudents) {
            numStudents++;
            System.out.println("Student registered successfully. Total students: " + numStudents);
            if (numStudents == maxStudents) {
                isClosed = true;
                System.out.println("Course is now closed for registration.");
            }
        } else {
            isClosed = true;
            System.out.println("Cannot register student. Course is full.");
        }
    }

    public void display() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Credits: " + courseCredits + " hours");
        System.out.println("Department Name: " + departmentName);
        System.out.println("Level: " + level + " (freshman)");
        System.out.println("Number of Students Registered: " + getNumStudents());
        System.out.println("Maximum Students Allowed: " + getMaxStudents());
        System.out.println("Is Registration Closed: " + getIsClosed());
    }
}

class Task2 {
    public static void main(String[] args) {

        Course c = new Course();
        c.setCourseCode("01123");
        c.setCourseName("Object Oriented Programming");
        c.setCourseCredits(3);

        UndergraduateCourse u = new UndergraduateCourse();
        u.setDepartmentName("BS Software Engineering");
        u.setLevel(1);

        Register r = new Register();
        r.setCourse(c);
        r.departmentName = u.departmentName;
        r.level = u.level;

        r.setNumStudents(0);
        r.setMaxStudents(3);
        r.setIsClosed(false);

        r.registerStudent();
        r.registerStudent();
        r.registerStudent();
        r.registerStudent();

        System.out.println();
        r.display();
    }
}