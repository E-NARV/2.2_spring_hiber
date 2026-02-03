package hiber.dao;

import hiber.model.Car;
import hiber.model.User;

import java.util.List;

public interface UserDao {
   void add(User user);
   List<User> listUsers();

   //Добавляем поле, чтобы получить User по Car
   User getUserByCar(String model, int series);
}
