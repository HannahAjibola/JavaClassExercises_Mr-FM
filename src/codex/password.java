//package codex;
//
//import java.util.Scanner;
//
//public class password {
//    static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter your password: ");
//        String password = scanner.nextLine();
//
//        if (isValidPassword(password)) {
//            System.out.println("Valid password");
//        } else {
//            System.out.println("Invalid password");
//            System.out.println("Password must be 8–26 characters and include uppercase, digit, and special character.");
//
//        }
//    }
//
//    public static boolean isValidPassword(String password) {
//        if (password.length() < 8 || password.length() > 26){
//            System.out.println("Invalid!!!");
//        }
//
//        boolean digits = false;
//        boolean upper = false;
//        boolean special = false;
//
//        for (char ch : password.toCharArray()){
//            if (Character.isUpperCase(ch)){
//                upper = true;
//            }if (Character.isDigit(ch)){
//                digits = true;
//            }if (Character.(){
//                special = true;
//            }
//        }
//        return digits && upper && special;
//    }
//}