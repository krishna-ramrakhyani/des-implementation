public class Main {
    public static void main(String[] args) {
        DES d = new DES();
        String cipher = d.verifyAndEncryptMessage("Hello i am krishna ramrakhyani thank you for listening to me ok i am trying fully tension not agar abi hogya toh sexy ekdum");
        System.out.println("Encrypted text: " + cipher);
        System.out.println("Decrypted text: " + d.decrypt(cipher));
    }
}
