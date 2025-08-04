
public class Lecturer extends Teacher 
{
    private String department;
    private int yearsOfExperience;
    private int gradedScore;
    private boolean hasGraded;

    //Constructor
    public Lecturer(int teacherId, String teacherName, String address, String workingType,
                    String employmentStatus, String department, int yearsOfExperience) 
    {
        super(teacherId, teacherName, address, workingType, employmentStatus);
        this.department = department;
        this.yearsOfExperience = yearsOfExperience;
        this.gradedScore = 0;
        this.hasGraded = false;
    }

    //getter methods
    public String getDepartment()
    {
        return this.department;
    }

    public int getYearsOfExperience() 
    {
        return this.yearsOfExperience;
    }

    public int getGradedScore() 
    {
        return this.gradedScore;
    }

    // setter method for gradedScore
    public void setGradedScore(int gradedScore) 
    {
        this.gradedScore = gradedScore;
    }

    // Method to grade assignments
    public void gradeAssignment(int gradedScore,String department,int yearsOfExperience)
    {
        if ( yearsOfExperience >= 5 && department.equals(this.department))
        {
            if (gradedScore >= 70)
            {
                this.gradedScore = gradedScore;
                System.out.println("Assignment graded as A");
            } 
            else if (gradedScore >= 60) 
            {
                this.gradedScore = gradedScore;
                System.out.println("Assignment graded as B");
            } 
            else if (gradedScore >= 50)
            {
                this.gradedScore = gradedScore;
                System.out.println("Assignment graded as C");
            }
            else if (gradedScore >= 40) 
            {
                this.gradedScore = gradedScore;
                System.out.println("Assignment graded as D");
            } 
            else
            {
                this.gradedScore = gradedScore;
                System.out.println("Assignment graded as E");
            }
            hasGraded = true;
        } 
        else 
        {
            System.out.println("Lecturer can't grade assignments.");
        }
    }

    
    //Display method
    public void display() 
    {
        super.display();// call display method from superclass Teacher
        System.out.println("Department is " +this. department);
        System.out.println("Years of Experience is" + this.yearsOfExperience);
        if(hasGraded)
        {
        System.out.println("GradedScoreis"+this.gradedScore);
    }
    else
    {
        System.out.println("Assignment not graded");
        
    }
            
     }
    }

