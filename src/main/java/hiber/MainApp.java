package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class MainApp {

   public static void main(String[] args) {

      AnnotationConfigApplicationContext context =
              new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      User user1 = new User("Алексей", "Смирнов", "alex.smirnov@example.com");
      user1.setCar(new Car("BMW", 5));

      User user2 = new User("Дмитрий", "Козлов", "dmitry.kozlov@example.com");
      user2.setCar(new Car("Audi", 4));

      User user3 = new User("Анна", "Волкова", "anna.volkova@example.com");
      user3.setCar(new Car("Mercedes", 3));

      User user4 = new User("Сергей", "Морозов", "sergey.morozov@example.com");
      user4.setCar(new Car("Toyota", 2));

      userService.add(user1);
      userService.add(user2);
      userService.add(user3);
      userService.add(user4);

      List<User> users = userService.listUsers();

      for (User user : users) {
         System.out.println("Id = " + user.getId());
         System.out.println("First Name = " + user.getFirstName());
         System.out.println("Last Name = " + user.getLastName());
         System.out.println("Email = " + user.getEmail());

         if (user.getCar() != null) {
            System.out.println("Car model = " + user.getCar().getModel());
            System.out.println("Car series = " + user.getCar().getSeries());
         }

         System.out.println();
      }

      // Проверяем поиск пользователя по модели и серии автомобиля
      User foundUser = userService.getUserByCarModelAndSeries("BMW", 5);

      System.out.println("===== SEARCH RESULT =====");

      if (foundUser != null) {
         System.out.println("Found user: " + foundUser.getFirstName()
                 + " " + foundUser.getLastName());
         System.out.println("Email: " + foundUser.getEmail());
      } else {
         System.out.println("User not found");
      }

      context.close();
   }
}