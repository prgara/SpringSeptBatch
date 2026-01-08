package co.pragra.FirstSpringApp;


import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;


@Data
@AllArgsConstructor
public class Student {

   private String name;
   private String course;




}
