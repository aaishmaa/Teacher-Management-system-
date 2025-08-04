  public class Teacher 
 {
    private int teacherId;
    private String teacherName;
    private String address;
    private String workingType;
    private String employmentStatus;
    private int workingHours;

    //Constructor
    public Teacher(int teacherId, String teacherName, String address, String workingType, String employmentStatus) 
    {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.address = address;
        this.workingType = workingType;
        this.employmentStatus = employmentStatus;
    }
    public Teacher()
    {
    }

    //getter methods
    public int getTeacherId() 
    {
        return this.teacherId;
    }

    public String getTeacherName() 
    {
        return this.teacherName;
    }

    public String getAddress() 
    {
        return this.address;
    }

    public String getWorkingType()
    {
        return this.workingType;
    }

    public String getEmploymentStatus()
    {
        return this.employmentStatus;
    }

    public int getWorkingHours() 
    {
        return this.workingHours;
    }

     // setter method for workingHours
    
    public void setWorkingHours(int workingHours)
    {
        this.workingHours = workingHours;
    }

    // Display method
    public void display() 
    {
        System.out.println("Teacher ID is" + this. teacherId);
        System.out.println("Teacher Name is " + this.teacherName);
        System.out.println("Address is " + this.address);
        System.out.println("Working Type is " + this.workingType);
        System.out.println("Employment Status is " + this.employmentStatus);

        if(workingHours!=0){ 
            System.out.println("Working Hours:"+workingHours);
        }
        else
        {
         System.out.println("Working Hours:Not assigned");   
        }
    
            
        
    }
    
}