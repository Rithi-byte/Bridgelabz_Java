package javaLinkedList;

/*
 * ===================================================================
 * QUESTION 7 : Singly Linked List - Social Media Friend Connections
 * ===================================================================
 * Each user node stores: User ID, Name, Age, and a list of Friend IDs.
 * The friend list is itself a NESTED singly linked list.
 *
 *   Operations:
 *   1. Add a friend connection (both directions)
 *   2. Remove a friend connection
 *   3. Find mutual friends of two users
 *   4. Display all friends of a user
 *   5. Search a user by Name or ID
 *   6. Count friends for each user
 * ===================================================================
 */
public class SocialMediaFriends {

    // Inner list node : just one friend ID
    static class FriendNode {
        int friendId;
        FriendNode next;
        FriendNode(int friendId) { this.friendId = friendId; }
    }

    // Outer list node : one user
    static class User {
        int userId;
        String name;
        int age;
        FriendNode friends; // head of this user's friend list
        User next;

        User(int userId, String name, int age) {
            this.userId = userId;
            this.name = name;
            this.age = age;
        }

        // does this user already have 'id' as a friend?
        boolean hasFriend(int id) {
            for (FriendNode f = friends; f != null; f = f.next) if (f.friendId == id) return true;
            return false;
        }

        // add id at the front of the friend list (O(1))
        void addFriend(int id) {
            FriendNode f = new FriendNode(id);
            f.next = friends;
            friends = f;
        }

        // remove id from the friend list
        void removeFriend(int id) {
            if (friends == null) return;
            if (friends.friendId == id) { friends = friends.next; return; }
            FriendNode p = friends;
            while (p.next != null && p.next.friendId != id) p = p.next;
            if (p.next != null) p.next = p.next.next;
        }

        int friendCount() {
            int c = 0;
            for (FriendNode f = friends; f != null; f = f.next) c++;
            return c;
        }
    }

    private User head;

    // add a new user at the end
    public void addUser(int id, String name, int age) {
        User u = new User(id, name, age);
        if (head == null) { head = u; return; }
        User t = head;
        while (t.next != null) t = t.next;
        t.next = u;
    }

    // ---------- 5a. Search by ID ----------
    public User searchById(int id) {
        for (User u = head; u != null; u = u.next) if (u.userId == id) return u;
        return null;
    }

    // ---------- 5b. Search by name ----------
    public User searchByName(String name) {
        for (User u = head; u != null; u = u.next) if (u.name.equalsIgnoreCase(name)) return u;
        return null;
    }

    // ---------- 1. Add connection (friendship goes both ways) ----------
    public void addConnection(int id1, int id2) {
        User a = searchById(id1), b = searchById(id2);
        if (a == null || b == null || id1 == id2) { System.out.println("Invalid users"); return; }
        if (a.hasFriend(id2)) { System.out.println(a.name + " & " + b.name + " are already friends"); return; }
        a.addFriend(id2);
        b.addFriend(id1);
        System.out.println(a.name + " <-> " + b.name + " connected");
    }

    // ---------- 2. Remove connection ----------
    public void removeConnection(int id1, int id2) {
        User a = searchById(id1), b = searchById(id2);
        if (a == null || b == null || !a.hasFriend(id2)) { System.out.println("No such connection"); return; }
        a.removeFriend(id2);
        b.removeFriend(id1);
        System.out.println(a.name + " x " + b.name + " disconnected");
    }

    /*
     * ---------- 3. Mutual friends ----------
     * For every friend of A, check whether B also has that friend.
     * O(fA * fB) - fine for small friend lists.
     */
    public void mutualFriends(int id1, int id2) {
        User a = searchById(id1), b = searchById(id2);
        if (a == null || b == null) { System.out.println("Invalid users"); return; }
        StringBuilder sb = new StringBuilder();
        for (FriendNode f = a.friends; f != null; f = f.next) {
            if (b.hasFriend(f.friendId)) sb.append(searchById(f.friendId).name).append(" ");
        }
        System.out.println("Mutual friends of " + a.name + " & " + b.name + ": "
                + (sb.length() == 0 ? "none" : sb.toString().trim()));
    }

    // ---------- 4. Display friends of a user ----------
    public void displayFriends(int id) {
        User u = searchById(id);
        if (u == null) { System.out.println("User not found"); return; }
        StringBuilder sb = new StringBuilder(u.name + "'s friends: ");
        if (u.friends == null) sb.append("none");
        for (FriendNode f = u.friends; f != null; f = f.next) {
            sb.append(searchById(f.friendId).name).append(f.next != null ? ", " : "");
        }
        System.out.println(sb);
    }

    // ---------- 6. Friend count for every user ----------
    public void countAllFriends() {
        System.out.println("--- Friend counts ---");
        for (User u = head; u != null; u = u.next) {
            System.out.println("  " + u.name + " (id " + u.userId + "): " + u.friendCount());
        }
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        SocialMediaFriends sm = new SocialMediaFriends();
        sm.addUser(1, "Ravi", 22);
        sm.addUser(2, "Priya", 21);
        sm.addUser(3, "Sam", 23);
        sm.addUser(4, "Nisha", 20);

        sm.addConnection(1, 2);
        sm.addConnection(1, 3);
        sm.addConnection(2, 3);
        sm.addConnection(2, 4);
        sm.addConnection(1, 2); // duplicate

        System.out.println();
        sm.displayFriends(1);
        sm.displayFriends(2);
        sm.mutualFriends(1, 2);

        System.out.println();
        User u = sm.searchByName("nisha");
        System.out.println("Search 'nisha': " + (u != null ? "id " + u.userId + ", age " + u.age : "not found"));

        System.out.println();
        sm.removeConnection(1, 3);
        sm.mutualFriends(1, 2);
        sm.countAllFriends();
    }
}