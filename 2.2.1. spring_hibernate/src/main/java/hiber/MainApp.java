package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      //Создаем список User с Car
      List<User> users = new ArrayList<>();
      users.add(new User("User1", "Lastname1", "user1@mail.ru", new Car("Toyota", 1)));
      users.add(new User("User2", "Lastname2", "user2@mail.ru", new Car("Exeed", 2)));
      users.add(new User("User3", "Lastname3", "user3@mail.ru", new Car("Subaru", 8)));
      users.add(new User("User4", "Lastname4", "user4@mail.ru", new Car("Zeekr", 7)));

      //Сохраняем User вместе с Car
      for (User user : users) {
         userService.add(user);
      }

      //Выводим всех User и их Car
      List<User> result = userService.listUsers();
      for (User user : result) {
         System.out.println("Id = " + user.getId());
         System.out.println("First Name = " + user.getFirstName());
         System.out.println("Last Name = " + user.getLastName());
         System.out.println("Email = " + user.getEmail());

         Car car = user.getCar();
         if (car != null) {
            System.out.println("Car model: " + car.getModel());
            System.out.println("Car series: " + car.getSeries());
            System.out.println("");
         } else {
            System.out.println("Car is null");
         }
      }

      //Вывод на экран User с Car
      User userCar = userService.getUserByCar("Zeekr", 7);
      if (userCar != null) {
         System.out.println("User с Zeekr: " + userCar.getFirstName() + " " + userCar.getLastName());
      } else {
         System.out.println("User с Zeekr не найден");
      }

      context.close();
   }
}