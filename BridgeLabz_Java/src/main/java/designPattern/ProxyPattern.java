package designPattern;

/*
 * 12. Proxy Pattern
 *
 * Control access to a real object through a stand-in that has the same interface.
 *  1. Create FileService interface.
 *  2. Create RealFileService class.
 *  3. Create FileAccessProxy.
 *  4. Check user role before calling real service.
 */
public class ProxyPattern {

    // Common interface for the real service and its proxy
    interface FileService {
        void readFile(String fileName);
        void writeFile(String fileName, String content);
    }

    // Real object that does the work, with no security checks of its own
    static class RealFileService implements FileService {
        @Override
        public void readFile(String fileName) {
            System.out.println("Reading file: " + fileName);
        }

        @Override
        public void writeFile(String fileName, String content) {
            System.out.println("Writing '" + content + "' to file: " + fileName);
        }
    }

    // Stands in front of RealFileService and checks the user's role first
    static class FileAccessProxy implements FileService {
        private final String userRole;
        private RealFileService realFileService;

        FileAccessProxy(String userRole) {
            this.userRole = userRole;
        }

        // Real service is created only when access is actually granted
        private RealFileService getRealFileService() {
            if (realFileService == null) {
                realFileService = new RealFileService();
            }
            return realFileService;
        }

        // ADMIN and USER can read
        @Override
        public void readFile(String fileName) {
            if ("ADMIN".equals(userRole) || "USER".equals(userRole)) {
                getRealFileService().readFile(fileName);
            } else {
                System.out.println("Access denied: " + userRole + " cannot read " + fileName);
            }
        }

        // Only ADMIN can write
        @Override
        public void writeFile(String fileName, String content) {
            if ("ADMIN".equals(userRole)) {
                getRealFileService().writeFile(fileName, content);
            } else {
                System.out.println("Access denied: " + userRole + " cannot write to " + fileName);
            }
        }
    }

    public static void main(String[] args) {
        String[] userRoles = {"ADMIN", "USER", "GUEST"};

        // Each role tries the same two operations through the proxy
        for (String userRole : userRoles) {
            System.out.println("--- " + userRole + " ---");
            FileService fileService = new FileAccessProxy(userRole);
            fileService.readFile("salary_report.txt");
            fileService.writeFile("salary_report.txt", "Updated figures");
        }
    }
}