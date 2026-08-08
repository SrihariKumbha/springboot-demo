package in.srihari.Spring;

import in.srihari.config.ApplicationConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ApplicationMain {
    public static void main(String[] args) {
//        HelloSpring helloSpring=new HelloSpring();
//        helloSpring.helloSpring();


        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(ApplicationConfig.class);

        HelloSpring helloSpring1 = (HelloSpring) applicationContext.getBean("helloSpring");
        helloSpring1.helloSpring();
    }
}
