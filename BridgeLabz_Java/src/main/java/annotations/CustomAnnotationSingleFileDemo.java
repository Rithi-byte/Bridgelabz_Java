package annotations;

import java.lang.reflect.Method;

public class CustomAnnotationSingleFileDemo {
    public static void main(String[] args) throws NoSuchMethodException {
        Class<OrderProcessor> clazz = OrderProcessor.class;

        // Read class-level single-line annotation
        if (clazz.isAnnotationPresent(Tag.class)) {
            Tag classTag = clazz.getAnnotation(Tag.class);
            System.out.println("Class @Tag: " + classTag.value());
        }

        // Read class-level multi-line annotation
        if (clazz.isAnnotationPresent(TrackExecution.class)) {
            TrackExecution classTrack = clazz.getAnnotation(TrackExecution.class);
            System.out.println(
                    "Class @TrackExecution -> feature=" + classTrack.feature()
                            + ", level=" + classTrack.level()
                            + ", audit=" + classTrack.audit()
            );
        }

        // Read method-level annotations
        Method checkoutMethod = clazz.getMethod("checkout");
        if (checkoutMethod.isAnnotationPresent(Tag.class)) {
            Tag methodTag = checkoutMethod.getAnnotation(Tag.class);
            System.out.println("Method @Tag: " + methodTag.value());
        }

        if (checkoutMethod.isAnnotationPresent(TrackExecution.class)) {
            TrackExecution methodTrack = checkoutMethod.getAnnotation(TrackExecution.class);
            System.out.println(
                    "Method @TrackExecution -> feature=" + methodTrack.feature()
                            + ", level=" + methodTrack.level()
                            + ", audit=" + methodTrack.audit()
            );
        }
    }
}
