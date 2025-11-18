import java.util.Base64;
import java.util.HashMap;
import java.util.Scanner;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class PasswordManagement{
    private static final String ALGORITHM = "AES";
    private static final byte[] keyValue = new byte[]{  'T', 'h', 'e', 'B', 'e', 's', 't', 'S', 'e', 'c', 'r', 'e', 't', 'K', 'e', 'y'};
    private HashMap<String, String> passwordStore = new HashMap<>();

    public static void main(String[] args){
        PasswordManagement manager= new PasswordManagement();
        Scanner scanner= new Scanner(System.in);
        while(true){
            System.out.println("1. Add Password");
            System.out.println("2. Retrieve Password");
            System.out.println("3 Exit");
            System.out.println("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter site: ");
                    String site = scanner.nextLine();
                    System.out.println("Enter Password: ");
                    String password = scanner.nextLine();
                    manager.addPassword(site, password);
                    break;
                case 2:
                    System.out.println("Enter site: ");
                    site = scanner.nextLine();
                    String retrievePassword = manager.getPassword(site);
                    System.out.println("Password: "+retrievePassword);
                    break;
                case 3:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        }
    }

    private void addPassword(String site, String password) {
        try{
            String encryptedPassword = encrypt(password);
            passwordStore.put(site, encryptedPassword);
            System.out.println("Password added successfully.");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public String getPassword(String site){
        try{
            String encryptedPassword = passwordStore.get(site);
            return encryptedPassword != null ? decrypt(encryptedPassword): "No Password Found";
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    private String encrypt(String data) throws Exception {
        SecretKeySpec key = new SecretKeySpec(keyValue, ALGORITHM);
        Cipher c = Cipher.getInstance(ALGORITHM);
        c.init(Cipher.ENCRYPT_MODE,key);
        byte[] encVal = c.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(encVal);
    }

    private String decrypt(String encryptedData) throws Exception {
        SecretKeySpec key = new SecretKeySpec(keyValue, ALGORITHM);
        Cipher c = Cipher.getInstance(ALGORITHM);
        c.init(Cipher.ENCRYPT_MODE,key);
        byte[] decVal = Base64.getDecoder().decode(encryptedData);
        byte[] decValue = c.doFinal(decVal);
        return new String(decValue);
    }
    
}