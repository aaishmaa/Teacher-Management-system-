import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.JComboBox;

//Constructor to initialize GUI components
public class TeacherGUI 
  {
    private JFrame  frame;
    private JPanel panelP1, panelP2, panelP3, panelP4, panelP5;
    private JLabel JLabelL, TeacherIDL1, TeacherNameL2, AddressL3,WorkingTypeL4, EmploymentStatusL5, GradedScoreL9, YearsOfExperienceL8,Department,TID,TNAME,Address,WorkingType,EmploymentStatusL,WorkingHoursL6,SalaryL10, SpecializationL11, AcademicQualificationsL12, PerformanceIndexL13,TeacherIdp4, newSalary, newPerformanceIndex,TeacherIdp5,gradedScorep5, DepartmentL7,YearsOfEX;
    private JTextField TeacherIDT1, TeacherNameT2,AddressT3,GradedScoreT9,YearsOfExperienceT8,DepartmenT,TID1,TNAME2,Address1,WorkingHoursT6,SalaryT10,SpecializationT11,AcademicQualificationT12, PerformanceIndexT13,Teacheridp4,newSalaryT14, newPerformanceIndexT15,Teacheridp5,gradedScoreP5,DepartmentT7,YearsOfExpe;
    private JButton LecturerB,Tutor, AddLectureB1,AddGradeAssignmentB2, AddTutorB3, SetSalaryB4, RemoveTutorB5, DisplayB6, ClearB7;
    private JComboBox<String> jcb, EmploymentStatus,jOb,EmploymentStatus1,jk ,WorkingTy, JM,WorkingType1;
    
    //Arraylist for holding Tutor and Lecturer objects
    ArrayList<Teacher> newList = new ArrayList<Teacher>();
    public TeacherGUI()
  {
      
        //Add the colors using their color codes
        Color lightGrey = new Color(221, 221, 221);
        Color lighterGrey = new Color(238, 238, 238);
        
        //Frame
        frame = new JFrame();
        frame.setSize(1050,900);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(lighterGrey);
        
        //Panel for Selection Menu
        panelP1 = new JPanel();
        panelP1.setBounds(20,0,1000,100);
        panelP1.setLayout(null);
        panelP1.setBackground(lightGrey);
        panelP1.setVisible(true);
        frame.add(panelP1);
        
        //Heading
        JLabelL = new JLabel("Teacher Class Manangement");
        JLabelL.setBounds(340,5,300,30);
        JLabelL.setFont(new Font("Arial", Font.BOLD, 16));
        panelP1.add(JLabelL);
        
        //Selection Menu
        JLabelL = new JLabel("Select:");
        JLabelL.setBounds(200,50,100,30);
        panelP1.add(JLabelL);
        
        //Tutor select button
        Tutor = new JButton("Tutor");
        Tutor.setBounds(550,50,100,30);
        panelP1.add(Tutor);
        Tutor.setBackground(Color.white);
        Tutor.addActionListener(new ActionListener()
        {
            //Add Functionality
            public void actionPerformed(ActionEvent e)
            {
                panelP3.setVisible(true);
                panelP2.setVisible(false);
                panelP4.setVisible(true);
                panelP5.setVisible(false);
            }
        });
        
        //Lecturer select button
        LecturerB= new JButton("Lecturer");
        LecturerB.setBounds(300, 50,100,30);
        panelP1.add(LecturerB);
        LecturerB.setBackground(Color.white);
        LecturerB.addActionListener(new ActionListener()
        {
            //Add Functionality
            public void actionPerformed(ActionEvent e)
            {
                panelP2.setVisible(true);
                panelP3.setVisible(false);
                panelP4.setVisible(false);
                panelP5.setVisible(true);
                
            }
        });


        //Lecturer Panel
        panelP2 = new JPanel();
        panelP2.setBounds(20,120,1000,310);
        panelP2.setBackground(lightGrey);
        panelP2.setLayout(null);
        panelP2.setVisible(true);
        frame.add(panelP2);
        
        //Teacher Id Label
        TeacherIDL1 = new JLabel("Teacher ID:");
        TeacherIDL1.setBounds(20,40,100,20);
        panelP2.add(TeacherIDL1);
        
        //Teacher Id Field
        TeacherIDT1 = new JTextField();
        TeacherIDT1.setBounds(100,40,100,20);
        panelP2.add(TeacherIDT1);
        
        //Teacher Name Label
        TeacherNameL2 = new JLabel("Teacher Name:");
        TeacherNameL2.setBounds(550,40,100,20);
        panelP2.add(TeacherNameL2);
        
        //Teacher Name Field
        TeacherNameT2 = new JTextField();
        TeacherNameT2.setBounds(650,40,100,20);
        panelP2.add(TeacherNameT2);
        
        //Address Label
        AddressL3 = new JLabel("Address:");
        AddressL3.setBounds(20,80,100,20);
        panelP2.add(AddressL3);
        
        //Address Field
        AddressT3 = new JTextField();
        AddressT3.setBounds(100,80,100,20);
        panelP2.add(AddressT3);
        
        //Working Type Label
        WorkingTypeL4 = new JLabel("Working Type:");
        WorkingTypeL4.setBounds(550,80,100,20);
        panelP2.add(WorkingTypeL4);
        
        //String for ComboBox and ComboBox
        String WorkingTy[]={"Employed","Unemployed"};
        jk= new JComboBox<>(WorkingTy);
        jk.setBounds(650,80,100,20);
        panelP2.add(jk);
        jk.setBackground(Color.white);
        
        //Employment Label
        EmploymentStatusL5 = new JLabel("Employment status:");
        EmploymentStatusL5.setBounds(20,120,180,20);
        panelP2.add(EmploymentStatusL5);
        
        //String for ComboBox and ComboBox
        String EmploymentStatus[]={"Full-Time","Part-Time"};
        jcb= new JComboBox<>(EmploymentStatus);
        jcb.setBounds(150,120,100,20);
        panelP2.add(jcb);
        jcb.setBackground(Color.white);
        
        //Graded Score Label
        GradedScoreL9 = new JLabel("Graded Score:");
        GradedScoreL9.setBounds(550,120,100,20);
        panelP2.add(GradedScoreL9);
        
        //Graded Score Field
        GradedScoreT9 = new JTextField();
        GradedScoreT9.setBounds(650,120,100,20);
        panelP2.add(GradedScoreT9);
        
        //Years of Experience Label
        YearsOfExperienceL8 = new JLabel("Years Of Experience:");
        YearsOfExperienceL8.setBounds(20,160,250,20);
        panelP2.add(YearsOfExperienceL8);
        
        //Years of Experience Field
        YearsOfExperienceT8 = new JTextField();
        YearsOfExperienceT8.setBounds(150,160,160,20);
        panelP2.add(YearsOfExperienceT8);
        
        //Department Label
        Department= new JLabel("Department:");
        Department.setBounds(20,200,250,20);
        panelP2.add(Department);
        
        //Department Field
        DepartmenT = new JTextField();
        DepartmenT.setBounds(150,200,160,20);
        panelP2.add(DepartmenT);

        //Button to Add Lecturer
        AddLectureB1= new JButton("Add Lecturer");
        AddLectureB1.setBounds(580,160,180,30);
        panelP2.add(AddLectureB1);
        AddLectureB1.setBackground(Color.white);
        
        
        //Add Functionality
        AddLectureB1.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        try {
            //searching for empty fields
            if (TeacherIDT1.getText()=="" || TeacherNameT2.getText()=="" || AddressT3.getText()=="" ||
                YearsOfExperienceT8.getText()=="" || GradedScoreT9.getText()=="" || DepartmenT.getText()=="") {
                JOptionPane.showMessageDialog(panelP2, "There are empty fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //Take input from Fields
            int teacherId = Integer.parseInt(TeacherIDT1.getText());
            String teacherName = TeacherNameT2.getText();
            String address = AddressT3.getText();
            String workingType = (String) jk.getSelectedItem();
            String employmentStatus = (String) jcb.getSelectedItem();
            int yearsOfExperience = Integer.parseInt(YearsOfExperienceT8.getText());
            String department = DepartmenT.getText();
            int gradedScore = Integer.parseInt(GradedScoreT9.getText());
            
            //Create Lecturer object
            Lecturer L1 = new Lecturer(teacherId, teacherName, address, workingType, employmentStatus, department, yearsOfExperience);
            L1.setGradedScore(gradedScore);
            
            //Add object to ArrayList
            newList.add(L1);

            JOptionPane.showMessageDialog(panelP2, "Lecturer added", "Success", JOptionPane.INFORMATION_MESSAGE);
        } 
        //catching number format exception
        catch (NumberFormatException e1) {
            JOptionPane.showMessageDialog(panelP2, "Enter correct values", "Input Error", JOptionPane.ERROR_MESSAGE);
        }

    }
});

    
        //Tutor Panel    
        panelP3 = new JPanel();
        panelP3.setBounds(20,120,1000,310);
        panelP3.setBackground(lightGrey);
        panelP3.setLayout(null);
        panelP3.setVisible(false);
        frame.add(panelP3); 
        
        //Teacher Id Label
        TID = new JLabel("Teacher ID:");
        TID.setBounds(20,40,100,20);
        panelP3.add(TID);
        
        //Teacher Id Field
        JTextField TID1 = new JTextField();
        TID1.setBounds(100,40,100,20);
        panelP3.add(TID1);
        
        //Teacher Name Label
        TNAME = new JLabel("Teacher Name:");
        TNAME.setBounds(550,40,100,20);
        panelP3.add(TNAME);
        
        
        //Teacher Name Field
        JTextField TNAME2 = new JTextField();
        TNAME2.setBounds(650,40,100,20);
        panelP3.add(TNAME2);
        
        //Address Label
        Address = new JLabel("Address:");
        Address.setBounds(20,80,100,20);
        panelP3.add(Address);
        
        //Address Field
        Address1 = new JTextField();
        Address1.setBounds(100,80,100,20);
        panelP3.add(Address1);
        
        //Working Type Label
        WorkingType = new JLabel("Working Type:");
        WorkingType.setBounds(550,80,100,20);
        panelP3.add(WorkingType);
        
        //String for ComboBox and ComboBox
        String WorkingType1[]={"Full-Time","Part-Time"};
        JM= new JComboBox<>(WorkingType1);
        JM.setBounds(650,80,100,20);
        panelP3.add(JM);
        
        //Employment Status Label
        EmploymentStatusL = new JLabel("Employment status:");
        EmploymentStatusL.setBounds(20,120,180,20);
        panelP3.add(EmploymentStatusL);
        
        //String for ComboBox and ComboBox
        String EmploymentStatus1[]={"Employed","Unemployed"};
        jOb= new JComboBox<>(EmploymentStatus1);
        jOb.setBounds(150,120,100,20);
        panelP3.add(jOb);
        
        //Working Hours Label
        WorkingHoursL6 = new JLabel("Working Hour:");
        WorkingHoursL6.setBounds(550,120,100,20);
        panelP3.add(WorkingHoursL6);
        
        //Working Hours Field
        WorkingHoursT6 = new JTextField();
        WorkingHoursT6.setBounds(650,120,100,20);
        panelP3.add(WorkingHoursT6);
        
        //Salary Label
        SalaryL10 = new JLabel("Salary:");
        SalaryL10.setBounds(20,160,250,20);
        panelP3.add(SalaryL10);
        
        //Salary Field
        SalaryT10 = new JTextField();
        SalaryT10.setBounds(150,160,160,20);
        panelP3.add(SalaryT10);
        
        //Specialization Label
        SpecializationL11 = new JLabel("Specialization:");
        SpecializationL11.setBounds(550,160,100,20);
        panelP3.add(SpecializationL11);
        
        //Specialization Field
        SpecializationT11 = new JTextField();
        SpecializationT11.setBounds(650,160,100,20);
        panelP3.add(SpecializationT11);
        
        //Academic Qualifications Label
        AcademicQualificationsL12 = new JLabel("Academic Qualifications:");
        AcademicQualificationsL12.setBounds(20,200,160,20);
        panelP3.add(AcademicQualificationsL12);
        
        //Academic Qualifications Field
        AcademicQualificationT12 = new JTextField();
        AcademicQualificationT12.setBounds(170,200,180,20);
        panelP3.add(AcademicQualificationT12);
        
        //Performance Index Label
        PerformanceIndexL13 = new JLabel("Performance Index:");
        PerformanceIndexL13 .setBounds(550,200,200,20);
        panelP3.add(PerformanceIndexL13 );
        
        //Performance Index Field
        PerformanceIndexT13=new JTextField();
        PerformanceIndexT13.setBounds(670,200,100,20);
        panelP3.add(PerformanceIndexT13);
        
        //Button to Add Tutor
        AddTutorB3= new JButton("Add Tutor");
        AddTutorB3.setBounds(550,250,180,30);
        panelP3.add(AddTutorB3);
        AddTutorB3.setBackground(Color.white);
        
        
        //Add Functionality
        AddTutorB3.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                try {
                    //searching for empty fields
                    if (TID1.getText()=="" || TNAME2.getText()=="" || Address1.getText()=="" ||
                    WorkingHoursT6.getText()=="" || SalaryT10.getText()=="" ||
                    SpecializationT11.getText()=="" || AcademicQualificationT12.getText()=="" ||
                    PerformanceIndexT13.getText()=="") 
                    {
                        JOptionPane.showMessageDialog(panelP3, "There are empty fields!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    //Take input from Fields
                    int teacherId = Integer.parseInt(TID1.getText());
                    String teacherName = TNAME2.getText();
                    String address = Address1.getText();
                    String workingType =  (String) JM.getSelectedItem();
                    String employmentStatus = (String) jOb.getSelectedItem();
                    int workingHours = Integer.parseInt(WorkingHoursT6.getText());
                    double salary = Double.parseDouble(SalaryT10.getText());
                    String specialization = SpecializationT11.getText();
                    String academicQualifications = AcademicQualificationT12.getText();
                    int PerformanceIndex = Integer.parseInt(PerformanceIndexT13.getText());
                    
                    //Create Tutor Object
                    Tutor T1 = new Tutor(teacherId,teacherName, address,workingType,employmentStatus, workingHours,salary,specialization,academicQualifications,PerformanceIndex);
                    
                    //Add Object to ArrayList
                    newList.add(T1);
                    
                    JOptionPane.showMessageDialog(panelP3,"Tutor added ","Sucess",JOptionPane.INFORMATION_MESSAGE);
                } 
                //catching number format exception
                catch (NumberFormatException e2) {
                    JOptionPane.showMessageDialog(panelP3,"Enter correct values","Input Error",JOptionPane.ERROR_MESSAGE);
                }
                    
                
            }
        });
        
         //Panel for SetSalary
         panelP4 = new JPanel();
         panelP4.setBounds(20,455,1000,150);
         panelP4.setBackground(lightGrey);
         panelP4.setLayout(null);
         frame.add(panelP4); 
        
        //Teacher Id Label
        TeacherIdp4 = new JLabel("Teacher ID:");
        TeacherIdp4.setBounds(20,10,100,20);
        panelP4.add(TeacherIdp4);
        
        //Teacher Id Field
        Teacheridp4=new JTextField();
        Teacheridp4.setBounds(150,10,100,20);
        panelP4.add(Teacheridp4);
        
        //New Salary Label
        newSalary = new JLabel("new salary:");
        newSalary.setBounds(550,10,100,20);
        panelP4.add(newSalary);
        
        //New Salary Field
        newSalaryT14 = new JTextField();
        newSalaryT14.setBounds(650,10,100,20);
        panelP4.add(newSalaryT14);
        
        //New Performance Index Label
        newPerformanceIndex = new JLabel("new performance Index:");
        newPerformanceIndex.setBounds(20,50,150,20);
        panelP4.add(newPerformanceIndex);
        
        //New Performance Index Field
        newPerformanceIndexT15 = new JTextField();
        newPerformanceIndexT15.setBounds(170,50,150,20);
        panelP4.add(newPerformanceIndexT15);
        
        //Button to Set Salary
        SetSalaryB4 = new JButton("Set the salary of Tutor ");
        SetSalaryB4.setBounds(550, 50,180,30);
        panelP4.add(SetSalaryB4);
        SetSalaryB4.setBackground(Color.white);
        SetSalaryB4.addActionListener(new ActionListener() {
            
            //Add Functionality
            public void actionPerformed(ActionEvent e) {
            try {
            //searching for empty fields
            if (Teacheridp4.getText()=="" || newSalaryT14.getText()=="" || newPerformanceIndexT15.getText()=="") {
                JOptionPane.showMessageDialog(frame, "There are empty fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //Take input from Fields
            int teacherId = Integer.parseInt(Teacheridp4.getText());
            double newSalary = Double.parseDouble(newSalaryT14.getText());
            int newPerformanceIndex = Integer.parseInt(newPerformanceIndexT15.getText());

            //Set T1 to null
            Tutor T1 = null;
            //For each loop 
            for (Teacher obj : newList) {
                //Condition to match Teacher Id
                if (obj instanceof Tutor && obj.getTeacherId() == teacherId) {
                    T1 = (Tutor) obj;
                    break;
                }
            }
            //Condition check if Tutor object exists
            if (T1 != null) {
                //Condition check if salary can be set
                if (newPerformanceIndex > 5 || T1.getWorkingHours() > 20) {
                    T1.setSalary(newSalary, newPerformanceIndex);
                    JOptionPane.showMessageDialog(frame, "The salary of the tutor is set successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Tutor has not been certified, cannot set salary", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Cannot find the Tutor with the given TeacherId", "Error", JOptionPane.ERROR_MESSAGE);
            }
            //catching number format exception
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Enter correct fields", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

    //Button to Remove Tutor    
    RemoveTutorB5 = new JButton("Remove the tutor");
    RemoveTutorB5.setBounds(550, 90,180,30);
    panelP4.add(RemoveTutorB5);
    RemoveTutorB5.setBackground(Color.white);
    RemoveTutorB5.addActionListener(new ActionListener() {
        
        //Add Functionality
        public void actionPerformed(ActionEvent e) {
        try {
            //searching for empty fields
            if (Teacheridp4.getText()=="" || WorkingHoursT6.getText()=="" || PerformanceIndexT13.getText()=="") {
                JOptionPane.showMessageDialog(frame, "There are empty fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //Take input from Fields
            int teacherId = Integer.parseInt(Teacheridp4.getText());
            int workingHours = Integer.parseInt(WorkingHoursT6.getText());
            int PerformanceIndex = Integer.parseInt(PerformanceIndexT13.getText());

            //Set T1 to null
            Tutor T1 = null;
            for (Teacher obj : newList) {
                if (obj instanceof Tutor && obj.getTeacherId() == teacherId) {
                    T1 = (Tutor) obj;
                    break;
                }
            }
            //Condition check if Tutor object exists
            if (T1 != null) {
                //Condition check if Tutor should be removed
                if (workingHours < 20 || PerformanceIndex < 5) {
                    T1.removeTutor();
                    JOptionPane.showMessageDialog(frame, "The Tutor is not certified, hence removed successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "The Tutor is certified, hence cannot be removed", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Cannot find Tutor with the given TeacherId", "Error", JOptionPane.ERROR_MESSAGE);
            }
            //catching number format exception
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Enter correct values", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

        //Button to Display attributes of Lecturer and Tutor
        DisplayB6 = new JButton("Display");
        DisplayB6.setBounds(20,608,180,30);
        frame.add(DisplayB6);
        DisplayB6.setBackground(Color.white);
        DisplayB6.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                try{
                //For each loop to display the attributes for Lecturer
                for (Teacher display : newList) 
                {
                    //Condition check if Lecturer object exists
                    if (display instanceof Lecturer) 
                    {
                        //Display the attributes
                        System.out.println("Displaying the details of Lecturer:");
                        System.out.println("The Teacher Name is: " + display.getTeacherName());
                        System.out.println("The Address is: " + display.getAddress());
                        System.out.println("The Department is: " + ((Lecturer) display).getDepartment());
                        System.out.println("The Years of Experience is: " + ((Lecturer) display).getYearsOfExperience());
                        System.out.println("The Graded Score is: " + ((Lecturer) display).getGradedScore());
                        System.out.println();
                    }
                    //If the object is not of Lecturer class it is of Tutor class
            else if (display instanceof Tutor) 
            {
                //Display the attributes
                System.out.println("Displaying the details of Tutor:");
                System.out.println("The Teacher Name is: " + display.getTeacherName());
                System.out.println("The Address is: " + display.getAddress());
                System.out.println("The Specialization is: " + ((Tutor) display).getSpecialization());
                System.out.println("The Academic Qualifications is: " + ((Tutor) display).getAcademicQualifications());
                System.out.println("The Performance Index is: " + ((Tutor) display).getPerformanceIndex());
                System.out.println("The Salary is: " + ((Tutor) display).getSalary());
                System.out.println();
            }
        }
    } catch (NullPointerException npe) {
    JOptionPane.showMessageDialog(frame, "NullPointerException occurred","Error", JOptionPane.ERROR_MESSAGE);
    }
}
});
        
        //Button to Clear Fields
        ClearB7 = new JButton("Clear");
        ClearB7.setBounds(840,608,180,30);
        frame.add(ClearB7);
        ClearB7.setBackground(Color.white);
        ClearB7.addActionListener(new ActionListener()
        
         {
                //Add Functionality
                public void actionPerformed(ActionEvent e)
                {
                    //Confirmation Dialog
                    JOptionPane.showMessageDialog(ClearB7,"Clear all fields?","Clear",JOptionPane.WARNING_MESSAGE);
                    //Clear the Fields
                    TeacherIDT1.setText("");
                    TeacherNameT2.setText("");
                    TID1.setText("");
                    TNAME2.setText("");
                    Teacheridp4.setText("");
                    Teacheridp5.setText("");
                    gradedScoreP5.setText("");
                    AddressT3.setText("");
                    Address1.setText("");
                    WorkingHoursT6.setText("");
                    DepartmentT7.setText("");
                    DepartmenT.setText("");
                    YearsOfExperienceT8.setText("");
                    GradedScoreT9.setText("");
                    SalaryT10 .setText("");
                    SpecializationT11.setText("");
                    AcademicQualificationT12.setText("");
                    PerformanceIndexT13.setText("");
                    newSalaryT14.setText("");
                    newPerformanceIndexT15.setText("");
                    YearsOfExpe.setText("");
                   
                }
            });
            
         //Panel for GradeAssignment
         panelP5 = new JPanel();
         panelP5.setBounds(20,455,1000,150);
         panelP5.setBackground(lightGrey);
         panelP5.setLayout(null);
         panelP5.setVisible(true);
         frame.add(panelP5); 
         
        //Teacher Id Label
        TeacherIdp5 = new JLabel("Teacher ID:");
        TeacherIdp5.setBounds(20,10,100,20);
        panelP5.add(TeacherIdp5);
        
        //Teacher Id Field
        Teacheridp5=new JTextField();
        Teacheridp5.setBounds(150,10,100,20);
        panelP5.add(Teacheridp5);
        
        //Graded Score Label
        gradedScorep5 = new JLabel("Graded Score:");
        gradedScorep5.setBounds(550,10,100,20);
        panelP5.add(gradedScorep5);
        
        //Graded Score Field
        gradedScoreP5 = new JTextField();
        gradedScoreP5.setBounds(650,10,100,20);
        panelP5.add(gradedScoreP5);
        
        //Department Label
        DepartmentL7 = new JLabel("Department:");
        DepartmentL7.setBounds(20,50,150,20);
        panelP5.add(DepartmentL7);
        
        //Department Field
        DepartmentT7 = new JTextField();
        DepartmentT7.setBounds(170,50,150,20);
        panelP5.add(DepartmentT7);
        
        //Years of Experience Label
        YearsOfEX = new JLabel("Years Of Experience:");
        YearsOfEX.setBounds(550,50,150,20);
        panelP5.add(YearsOfEX);
        
        //Years of Experience Field
        YearsOfExpe = new JTextField();
        YearsOfExpe.setBounds(690,50,100,20);
        panelP5.add(YearsOfExpe);
        
        //Button to Grade Assignment
        AddGradeAssignmentB2  = new JButton("Grade the Assignments");
        AddGradeAssignmentB2.setBounds(550, 90,180,30);
        panelP5.add(AddGradeAssignmentB2);
        AddGradeAssignmentB2.setBackground(Color.white);
        AddGradeAssignmentB2.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        try {
            //Searching for empty fields
            if (TeacherIdp5.getText()=="" || gradedScoreP5.getText()=="" || DepartmentT7.getText()=="" || YearsOfExpe.getText()=="") {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //Take input from Fields
            int teacherId = Integer.parseInt(TeacherIdp5.getText());
            int gradedScore = Integer.parseInt(gradedScoreP5.getText());
            String department = DepartmentT7.getText();
            int yearsOfExperience = Integer.parseInt(YearsOfExpe.getText());

            //Set L1 to null
            Lecturer L1 = null;
            //For each loop 
            for (Teacher check : newList) {
                if (check instanceof Lecturer && check.getTeacherId() == teacherId) {
                    L1 = (Lecturer) check;
                    break;
                }
            }
            //Condition check if Lecturer object exists
            if (L1 != null) {
                L1.gradeAssignment(gradedScore, department, yearsOfExperience);
                JOptionPane.showMessageDialog(frame, "Graded Assignment Successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                System.out.println("The teacher id is : " + teacherId + "\n" + "The gradedScore is : " + gradedScore + "\n" + "The department is : " + department + "\n" + "The years of experience is : " + yearsOfExperience);
            } else {
                JOptionPane.showMessageDialog(frame, "There is no teacherId", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
            //catching number format exception
        } catch (NumberFormatException e2) {
            JOptionPane.showMessageDialog(panelP3, "Enter correct values", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});
        //Set the panels and frame to be visible
        panelP2.setVisible(true);
        panelP3.setVisible(false);
        panelP4.setVisible(false);
       frame.setVisible(true);
       
    }
     
//Main Method
public static void main(String[]args) {
        new TeacherGUI();
        }
}