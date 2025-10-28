package Lesson11;
import java.util.List;
 class Report {
     private String title;
     public Report(String title) {
         this.title = title;
     }
     @Override
     public String toString() {
         return "Report [title:" + title + "]";
     }
}
