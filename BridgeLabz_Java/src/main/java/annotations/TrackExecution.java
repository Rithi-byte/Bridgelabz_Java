package annotations;
/*
 * Question:
 * Give custom annotation code in Java with multi-line and single-line examples,
 * including comments and a way to read them.
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// ------------------------------------------------------------
// 1. Single-Line Custom Annotation
// ------------------------------------------------------------

// Single-line custom annotation with one element named 'value()'
@Retention(RetentionPolicy.RUNTIME) @Target({ElementType.TYPE, ElementType.METHOD}) public @interface Tag { String value(); }

// ------------------------------------------------------------
// 2. Multi-Line Custom Annotation
// ------------------------------------------------------------

/*
 * Multi-line custom annotation that supports multiple configuration fields
 * and sensible default values when callers omit optional attributes.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface TrackExecution {
    // Required element (no default value provided)
    String feature();

    // Optional elements with default values
    String level() default "INFO";
    boolean audit() default false;
}

// ------------------------------------------------------------
// 3. Applying Both Annotations
// ------------------------------------------------------------

// Using single-line @Tag and multi-line @TrackExecution on a class
@Tag("OrderService")
@TrackExecution(feature = "OrderProcessing", level = "DEBUG", audit = true)
class OrderProcessor {

    // Using single-line @Tag on a method
    @Tag("CheckoutStep")
    // Using multi-line @TrackExecution with default 'level' and 'audit'
    @TrackExecution(feature = "PaymentValidation")
    public void checkout() {
        // Single-line comment inside method body
        System.out.println("Processing checkout...");
    }
}

// ------------------------------------------------------------
// 4. Reading Annotations at Runtime Using Reflection
// ------------------------------------------------------------

