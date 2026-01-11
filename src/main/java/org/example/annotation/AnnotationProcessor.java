package org.example.annotation;

import java.lang.reflect.Method;

public class AnnotationProcessor {

    public static void processAnnotations(Class<?> clazz){
        if(clazz.isAnnotationPresent(MyService.class)){
            MyService annotation = clazz.getAnnotation(MyService.class);

            IO.println("find service : "+annotation.value());
            IO.println("description : "+annotation.description());
        }

        for (Method method : clazz.getDeclaredMethods()){
            if(method.isAnnotationPresent(PreDestroy.class)){
                IO.println("PreConstruct method is running...: "+method.getName());
            } else if(method.isAnnotationPresent(PostConstruct.class)){
                IO.println("PostConstruct method is running...: "+method.getName());
            }
        }
    }
}
