package Task5;

import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@interface Author {
    String name();
    String email() default "";
}

@Author(name = "John Doe", email = "john.doe@example.com")
public class AnnotationExample {

    @Author(name = "Jane Smith", email = "jane.smith@example.com")
    private String title;

    @Author(name = "Bob Johnson")
    public AnnotationExample() {
        this.title = "Default Title";
    }

    @Author(name = "Alice Brown", email = "alice.brown@example.com")
    public void displayInfo() {
        System.out.println("Title: " + title);
    }

    @Author(name = "Charlie Wilson")
    public String getTitle() {
        return title;
    }

    public static void main(String[] args) {
        System.out.println("=== Author Annotation Information ===\n");

        Class<?> clazz = AnnotationExample.class;

        if (clazz.isAnnotationPresent(Author.class)) {
            Author classAuthor = clazz.getAnnotation(Author.class);
            System.out.println("Class Author:");
            System.out.println("  Name: " + classAuthor.name());
            System.out.println("  Email: " + classAuthor.email());
            System.out.println();
        }

        System.out.println("Field Authors:");
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            if (field.isAnnotationPresent(Author.class)) {
                Author fieldAuthor = field.getAnnotation(Author.class);
                System.out.println("  Field '" + field.getName() + "':");
                System.out.println("    Name: " + fieldAuthor.name());
                System.out.println("    Email: " + fieldAuthor.email());
            }
        }
        System.out.println();

        System.out.println("Constructor Authors:");
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            if (constructor.isAnnotationPresent(Author.class)) {
                Author constructorAuthor = constructor.getAnnotation(Author.class);
                System.out.println("  Constructor:");
                System.out.println("    Name: " + constructorAuthor.name());
                System.out.println("    Email: " + constructorAuthor.email());
            }
        }
        System.out.println();

        System.out.println("Method Authors:");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(Author.class)) {
                Author methodAuthor = method.getAnnotation(Author.class);
                System.out.println("  Method '" + method.getName() + "':");
                System.out.println("    Name: " + methodAuthor.name());
                System.out.println("    Email: " + methodAuthor.email());
            }
        }
    }
}
