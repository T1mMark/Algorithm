package annotation;

import java.lang.annotation.*;

public class AnnotationEx2 {
    public static void main(String[] args) {
            Fish[] fish = new Fish[3];
            fish[0] = new Pike();
            fish[1] = new CatFish();
            fish[2] = new Salmon();

        System.out.println("Запрет на вылов рыб: ");
        for (Fish f : fish) {
            Class<?> fishClass = f.getClass();
            FishingBan annotation = fishClass.getAnnotation(FishingBan.class);
            if (annotation != null) {
                System.out.print(fishClass.getSimpleName() + ": ");
                for (Month month : annotation.month()){
                    System.out.println(month);
                }
            }
        }
    }
}


class Fish{
    public void toSwim(){}
}

@FishingBan(month = {Month.JANUARY})
class Pike extends Fish{}

@FishingBan(month = {Month.SEPTEMBER})
class CatFish extends Fish{}

@FishingBan(month = {Month.MAY, Month.JUNE})
class Salmon extends Fish{}

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@interface FishingBan{
    Month[] month();
}

enum Month{
    SEPTEMBER,
    NOVEMBER,
    OCTOBER,
    DECEMBER,
    JANUARY,
    FEBRUARY,
    MARCH,
    APRIL,
    MAY,
    JUNE,
    JULY,
    AUGUST
}