package hiber.dao;

import hiber.model.Car;
import hiber.model.User;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class UserDaoImp implements UserDao {

   @Autowired
   private SessionFactory sessionFactory;

   @Override
   public void add(User user) {
      sessionFactory.getCurrentSession().save(user);
   }

   @Override
   @SuppressWarnings("unchecked")
   public List<User> listUsers() {
      TypedQuery<User> query=sessionFactory.getCurrentSession().createQuery("from User");
      return query.getResultList();
   }

   //Добавляем HQL-метод поиска User по Car
   @Override
   public User getUserByCar(String model, int series) {
      TypedQuery<User> query = sessionFactory.getCurrentSession().createQuery(
              "select u from User u join u.car c " +
                      "where c.model = :model and c.series = :series",
              User.class);

      query.setParameter("model", model);
      query.setParameter("series", series);

      //Чтобы не поймать исключение, если User нет
      List<User> result = query.getResultList(); //Вернёт 0 или больше записей, если совпадает
      return result.isEmpty() ? null : result.get(0); // Если всё ок, берем 1-ого
   }
}
