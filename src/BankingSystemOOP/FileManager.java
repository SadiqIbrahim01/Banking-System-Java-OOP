package BankingSystemOOP;

import java.io.*;

public class FileManager {
    private static final String FILE_NAME = "bank_data.ser";

    public static void saveBankData(Bank bank) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(bank);
            System.out.println("Bank data has been saved.");
        }
        catch (Exception e) {
            System.out.println("Error while saving bank data: " + e.getMessage());
        }
    }

    public static Bank loadBankData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Bank bank = (Bank) in.readObject();
            System.out.println("Bank data has been loaded.");
            return bank;
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found: " + e.getMessage());
            return new Bank();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error while reading bank data: " + e.getMessage());
            return new Bank();
        }
    }
}
