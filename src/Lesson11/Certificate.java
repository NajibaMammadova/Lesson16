package Lesson11;

 class Certificate {
     private String studentName;
     private String course;
     public Certificate(String studentName, String course) {
         this.studentName = studentName;
         this.course = course;
     }
     @Override
     public String toString() {
         return "Certificate [studentName:" + studentName + ", course:" + course + "]";
     }
}
