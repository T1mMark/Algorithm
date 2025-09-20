package annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public class AnnotationEx {
    public static void main(String[] args) {

    }
}

class Worker {

    public void toWork(){
        System.out.println("Hey!");
    }
}

class Developer extends Worker{

    @Override
    public void toWork(){
        System.out.println("Hey Developer!");
    }
}

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.CLASS)
@interface MyAnnotation{

}