/*
Create a subclass of class HashMap<String, String> which stores username and password.
Override the method put(key, value).
It throws an exception UsernameExistsException if some username is entered again.
*/

package CapgeminiAssesment28Feb;

import java.util.HashMap;
import java.util.Scanner;

class ChildMap extends HashMap<String, String> {
    @Override
    public String put(String key, String value) {
        if (this.containsKey(key)) {
            throw new RuntimeException("UsernameExistsException: " + key);
        }
        return super.put(key, value);
    }
}

public class ExceptionHandling {
    public static void main(String[] args) {
        ChildMap obj = new ChildMap();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of usernames: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            try {
                obj.put(username, password);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Stored usernames and passwords:");
        System.out.println(obj);
    }
}
