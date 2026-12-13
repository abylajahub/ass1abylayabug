public class Main{
    public static void main(String[] args){
        Student s1 = new Student("Abylay Abugaliyev" ,1 , "BDA");
        Student s2 = new Student("Alikhan Alpysbaev" ,2 , "SE");
        Student s3 = new Student("Baibatchaev Madi" ,3 , "CS");
        Student s4 = new Student("Alikhankizy Aruzhan" ,4 , "IT");
        Student s5 = new Student("Gazhap Togzhan" ,5 , "CS");

        Student[] students = { s1 , s2 , s3 , s4 ,s5};

        s1.updateGPA(3.6);
        s1.addCredits(40);
        s2.updateGPA(3.2);
        s2.addCredits(25);
        s3.updateGPA(3.0);
        s3.addCredits(30);
        s4.updateGPA(3.8);
        s4.addCredits(45);
        s5.updateGPA(2.8);
        s5.addCredits(35);

        for(Student s : students){
            if (s != null){
                System.out.println(s + " | Honors : " + s.isHonors());
            }
        }
        Course course = new Course("OOP" , "Aidynkyzy Aidana" , 5);
        for(int i = 0 ; i < students.length ; i++){
            course.addStudent(students[i] , i);
        }
        System.out.println(course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());

        System.out.println("Best gpa student: " + getTopStudent(students));
        System.out.println("Honors student amount: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));

    }
    public static Student getTopStudent(Student[] arr){
        if(arr == null){
            return null;
        }
        Student top = null;
        for(Student s : arr){
            if(s != null && (top == null || top.getGpa() < s.getGpa())){
                top = s;
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr){
    if(arr == null){
        return 0;
    }
    int count = 0;
    for(Student s : arr){
        if(s != null && s.isHonors()){
            count++;
        }
    }
      return count;
    }
    public static int totalCredits(Student[] arr){
        if(arr == null){
            return 0;
        }
        int total = 0;
        for(Student s : arr){
            if(s != null){
                total += s.getCredits();
            }
        }
        return total;
    }
}