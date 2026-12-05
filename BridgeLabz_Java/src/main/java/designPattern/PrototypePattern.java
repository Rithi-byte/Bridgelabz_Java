package designPattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * 5. Prototype Pattern
 *
 * Create new objects by copying an existing object instead of building from scratch.
 *  1. Create Employee class implementing Cloneable.
 *  2. Override clone() method.
 *  3. Create original Employee object.
 *  4. Clone the object using clone().
 *  5. Verify cloned object has same data.
 */
public class PrototypePattern {

    // Employee that can copy itself
    static class Employee implements Cloneable {
        private int employeeId;
        private String employeeName;
        private List<String> skills;

        Employee(int employeeId, String employeeName, List<String> skills) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.skills = skills;
        }

        // Deep copy: the skills list is copied too, so the clone is independent
        @Override
        public Employee clone() {
            try {
                Employee clonedEmployee = (Employee) super.clone();
                clonedEmployee.skills = new ArrayList<>(this.skills);
                return clonedEmployee;
            } catch (CloneNotSupportedException cloneError) {
                // Cannot happen because this class implements Cloneable
                throw new AssertionError(cloneError);
            }
        }

        // Checks whether two employees hold the same data
        boolean hasSameDataAs(Employee otherEmployee) {
            return employeeId == otherEmployee.employeeId
                    && employeeName.equals(otherEmployee.employeeName)
                    && skills.equals(otherEmployee.skills);
        }

        @Override
        public String toString() {
            return "Employee{id=" + employeeId + ", name='" + employeeName + "', skills=" + skills + "}";
        }
    }

    public static void main(String[] args) {
        Employee originalEmployee = new Employee(101, "Divya", new ArrayList<>(Arrays.asList("Java", "SQL")));
        Employee clonedEmployee = originalEmployee.clone();

        System.out.println("Original: " + originalEmployee);
        System.out.println("Clone:    " + clonedEmployee);
        System.out.println("Same data?   " + originalEmployee.hasSameDataAs(clonedEmployee));
        System.out.println("Same object? " + (originalEmployee == clonedEmployee));

        // Changing the clone must not affect the original
        clonedEmployee.employeeId = 102;
        clonedEmployee.employeeName = "Esha";
        clonedEmployee.skills.add("Spring");

        System.out.println("\nAfter changing the clone:");
        System.out.println("Original: " + originalEmployee);
        System.out.println("Clone:    " + clonedEmployee);
    }
}