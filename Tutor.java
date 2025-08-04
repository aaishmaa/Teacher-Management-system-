public class Tutor extends Teacher
{
    private double salary;
    private String specialization;
    private String academicQualifications;
    private int PerformanceIndex;
    private boolean isCertified;

    //Constructor
    public Tutor(int teacherId, String teacherName, String address, String workingType,String employmentStatus, int workingHours, double salary, String specialization,
                 String academicQualifications, int PerformanceIndex)
    {
        super(teacherId, teacherName, address, workingType, employmentStatus);
        this.salary = salary;
        this.specialization = specialization;
        this.academicQualifications = academicQualifications;
        this.PerformanceIndex = PerformanceIndex;
        this.isCertified = false;
        this.setWorkingHours(workingHours);
    }

    // getter methods
    public double getSalary()
    {
        return this.salary;
    }

    public String getSpecialization()
    {
        return this.specialization;
    }

    public String getAcademicQualifications()
    {
        return this.academicQualifications;
    }

    public int getPerformanceIndex()
    {
        return this.PerformanceIndex;
    }

    public boolean isCertified()
    {
        return this.isCertified;
    }

    //setter method for Salary
    public void setSalary(double newSalary, int newPerformanceIndex)
{
   
    if(newPerformanceIndex>5 && getWorkingHours()>20)
    {
        double appraisalPercentage;
            if(newPerformanceIndex>=5 && newPerformanceIndex<=7)
            {
            appraisalPercentage=0.05;
            }
        else if(newPerformanceIndex>=8 && newPerformanceIndex<=9)
        {
            appraisalPercentage=0.10;
        }
        else
        {
            appraisalPercentage=0.20;
        }

        newSalary= salary+(appraisalPercentage*salary);
        this.salary=newSalary;
        this.isCertified=true;
        System.out.println("New salary of the Tutor is: " + this.salary);
    }
    else
    {
        System.out.println("Tutor cannot be certified. The salary cannot be approval.");
    }
}
    // Method to remove tutor
    public void removeTutor()
    {
        if (isCertified==false)
        {
            this.salary = 0;
            this.specialization = "";
            this.academicQualifications = "";
            this.PerformanceIndex = 0;
            this.isCertified = false;
        } else {
            System.out.println("Tutor cannot be removed. Certification already obtained.");
        }
    }

    // Display method
   
    public void display()
    {
        if (isCertified==false)
        {
            super.display();
        } else {
            super.display();
            System.out.println("Salary is " + this.salary);
            System.out.println("Specialization is" + this.specialization);
            System.out.println("Academic Qualifications is " + this.academicQualifications);
            System.out.println("Performance Index is " + this.PerformanceIndex);
        }
    }
}