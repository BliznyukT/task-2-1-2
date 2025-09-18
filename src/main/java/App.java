import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean.getMessage());
        HelloWorld anotherHWBean = (HelloWorld) applicationContext.getBean("helloworld");

        Cat cat = (Cat) applicationContext.getBean("cat");
        Cat anotherCatBean = (Cat) applicationContext.getBean("cat");

        System.out.println("Сравнение бинов со scope singleton -> " + (bean == anotherHWBean));
        System.out.println("Сравнение бинов со scope prototype -> " + (cat == anotherCatBean));
    }
}