package designPattern;

import java.util.ArrayList;
import java.util.List;

/*
 * 8. Composite Pattern
 *
 * Treat single objects and groups of objects the same way, forming a tree.
 *  1. Create Employee interface with showDetails().
 *  2. Create Developer and Manager classes.
 *  3. Manager contains list of Employee.
 *  4. Implement add/remove methods.
 *  5. Print complete hierarchy.
 */
public class CompositePattern {

    // Common type for single employees and managers with teams
    interface Employee {
        // indentation shows the level in the hierarchy
        void showDetails(String indentation);
    }

    // Leaf: nobody reports to a developer
    static class Developer implements Employee {
        private final String developerName;
        private final String techStack;

        Developer(String developerName, String techStack) {
            this.developerName = developerName;
            this.techStack = techStack;
        }

        @Override
        public void showDetails(String indentation) {
            System.out.println(indentation + "- Developer: " + developerName + " (" + techStack + ")");
        }
    }

    // Composite: a manager contains other employees, including managers
    static class Manager implements Employee {
        private final String managerName;
        private final List<Employee> teamMembers = new ArrayList<>();

        Manager(String managerName) {
            this.managerName = managerName;
        }

        void addEmployee(Employee teamMember) {
            teamMembers.add(teamMember);
        }

        void removeEmployee(Employee teamMember) {
            teamMembers.remove(teamMember);
        }

        // Prints this manager, then each team member one level deeper
        @Override
        public void showDetails(String indentation) {
            System.out.println(indentation + "+ Manager: " + managerName + " (team size: " + teamMembers.size() + ")");
            for (Employee teamMember : teamMembers) {
                teamMember.showDetails(indentation + "    ");
            }
        }
    }

    public static void main(String[] args) {
        Developer backendDeveloper = new Developer("Arun", "Java");
        Developer frontendDeveloper = new Developer("Bala", "React");
        Developer mobileDeveloper = new Developer("Charan", "Kotlin");

        Manager teamLead = new Manager("Divya");
        teamLead.addEmployee(backendDeveloper);
        teamLead.addEmployee(frontendDeveloper);

        Manager engineeringHead = new Manager("Esha");
        engineeringHead.addEmployee(teamLead);
        engineeringHead.addEmployee(mobileDeveloper);

        System.out.println("Full hierarchy:");
        engineeringHead.showDetails("");

        // Removing an employee updates the tree
        teamLead.removeEmployee(frontendDeveloper);
        System.out.println("\nAfter Bala leaves the team:");
        engineeringHead.showDetails("");
    }
}