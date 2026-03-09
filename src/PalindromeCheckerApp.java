import java.util.*;

public class PalindromeCheckerApp {

    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Boolean PalindromeChecker(String str) {
        int i = 0;
        int j = str.length() - 1;

        for (i = 0; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(j))
                return false;
            j--;
        }
        return true;
    }

    public static Boolean PalindromeChecker2(String str) {
        String reversedText = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversedText = reversedText + str.charAt(i);
        }
        if (str.equals(reversedText)) {
            return true;
        } else {
            return false;
        }
    }

    public static Boolean PalindromeChecker3(String str1) {

        char[] str = str1.toCharArray();

        int start = 0;
        int end = str.length - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (str[start] != str[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (isPalindrome) {
            return true;
        } else {
            return false;
        }
    }

    public static Boolean PalindromeChecker4(String str) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    public static Boolean PalindromeChecker5(String str) {
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            queue.add(ch);
            stack.push(ch);
        }

        while (!queue.isEmpty()) {
            if (queue.remove() != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    public static Boolean PalindromeChecker6(String str) {
        Deque<Character> deque = new LinkedList<>();

        for (int i = 0; i < str.length(); i++) {
            deque.addLast(str.charAt(i));
        }

        while (deque.size() > 1) {
            char front = deque.removeFirst();
            char rear = deque.removeLast();

            if (front != rear) {
                return false;
            }
        }

        return true;
    }

    // UC8: Linked List Based Palindrome Checker
    public static Boolean PalindromeChecker8(String str) {

        if (str == null || str.length() == 0)
            return true;

        Node head = new Node(str.charAt(0));
        Node temp = head;

        // Convert string to linked list
        for (int i = 1; i < str.length(); i++) {
            temp.next = new Node(str.charAt(i));
            temp = temp.next;
        }

        Node slow = head;
        Node fast = head;

        // Find middle using fast & slow pointer
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        Node prev = null;
        Node curr = slow;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Compare first half and reversed second half
        Node first = head;
        Node second = prev;

        while (second != null) {
            if (first.data != second.data) {
                return false;
            }
            first = first.next;
            second = second.next;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version: 1.0");
        System.out.println("System initialized successfully");

        Scanner sc = new Scanner(System.in);

        System.out.println("Input text :");
        String str = sc.nextLine();

        System.out.println(PalindromeChecker(str));
        System.out.println("Compare original and reversed\n");
        System.out.println(PalindromeChecker2(str));
        System.out.println("\n");
        System.out.println(PalindromeChecker3(str));
        System.out.println("\n");
        System.out.println(PalindromeChecker4(str));
        System.out.println("\n");
        System.out.println(PalindromeChecker5(str));
        System.out.println("\n");
        System.out.println(PalindromeChecker6(str));
        System.out.println("\n");
        System.out.println(PalindromeChecker8(str));

        sc.close();
    }
}