package designPattern;

/*
 * 13. Chain of Responsibility Pattern
 *
 * Pass a request along a chain of handlers until one of them handles it.
 * Leave approval: Team Lead (up to 2 days) -> Manager (up to 5) -> HR (up to 15).
 *  1. Create abstract Handler class.
 *  2. Add next handler reference.
 *  3. Create TeamLead, Manager, HR classes.
 *  4. Pass request through chain.
 */
public class ChainOfResponsibilityPattern {

    // The request that travels along the chain
    static class LeaveRequest {
        private final String employeeName;
        private final int leaveDays;

        LeaveRequest(String employeeName, int leaveDays) {
            this.employeeName = employeeName;
            this.leaveDays = leaveDays;
        }
    }

    // Base handler: approves the request itself or passes it on
    static abstract class Handler {
        private Handler nextHandler;

        // Returns the next handler so the chain can be built in one line
        Handler setNextHandler(Handler nextHandler) {
            this.nextHandler = nextHandler;
            return nextHandler;
        }

        void handleRequest(LeaveRequest leaveRequest) {
            if (canApprove(leaveRequest)) {
                System.out.println(getRoleName() + " approved " + leaveRequest.leaveDays
                        + " day(s) of leave for " + leaveRequest.employeeName);
            } else if (nextHandler != null) {
                // Pass it up the chain
                nextHandler.handleRequest(leaveRequest);
            } else {
                System.out.println("Leave of " + leaveRequest.leaveDays + " day(s) for "
                        + leaveRequest.employeeName + " was REJECTED: no one can approve it");
            }
        }

        abstract boolean canApprove(LeaveRequest leaveRequest);

        abstract String getRoleName();
    }

    // Approves up to 2 days
    static class TeamLead extends Handler {
        @Override
        boolean canApprove(LeaveRequest leaveRequest) {
            return leaveRequest.leaveDays <= 2;
        }

        @Override
        String getRoleName() {
            return "Team Lead";
        }
    }

    // Approves up to 5 days
    static class Manager extends Handler {
        @Override
        boolean canApprove(LeaveRequest leaveRequest) {
            return leaveRequest.leaveDays <= 5;
        }

        @Override
        String getRoleName() {
            return "Manager";
        }
    }

    // Approves up to 15 days
    static class HR extends Handler {
        @Override
        boolean canApprove(LeaveRequest leaveRequest) {
            return leaveRequest.leaveDays <= 15;
        }

        @Override
        String getRoleName() {
            return "HR";
        }
    }

    public static void main(String[] args) {
        // Build the chain: TeamLead -> Manager -> HR
        Handler teamLead = new TeamLead();
        teamLead.setNextHandler(new Manager()).setNextHandler(new HR());

        // Every request starts at the bottom of the chain
        teamLead.handleRequest(new LeaveRequest("Arun", 1));
        teamLead.handleRequest(new LeaveRequest("Bala", 4));
        teamLead.handleRequest(new LeaveRequest("Charan", 10));
        teamLead.handleRequest(new LeaveRequest("Divya", 30));
    }
}