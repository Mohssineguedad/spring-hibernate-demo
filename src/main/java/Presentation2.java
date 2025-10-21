import dao.IDao;
import entities.Category;
import entities.Product;
import metier.ProductDaoImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;
import java.util.List;

public class Presentation2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        IDao<Product> productDao = context.getBean("productDaoImpl", IDao.class);

        // Création d'une catégorie
        Category category = new Category();
        category.setName("Electronique");

        // Création d'un produit
        Product product = new Product();
        product.setName("Smartphone");
        product.setPrice(500.0);
        product.setCategory(category);

        // Sauvegarde
        productDao.create(product);

        System.out.println("Produit sauvegardé : " + product.getName());

        // Lecture de tous les produits
        List<Product> products = productDao.findAll();
        System.out.println("Tous les produits :");
        for (Product p : products) {
            System.out.println(p.getId() + " - " + p.getName() + " - " + p.getPrice());
        }
    }
}
