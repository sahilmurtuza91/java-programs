package operator;

public class encrypt_decrypt_grade {
public static void main(String[] args) {
	System.out.println("Now we are going to perform the encrypting and decrypting the grade by adding 8: ");
	char grade='A';
	System.out.println("The original grade is "+grade);
	char encryptedgrade=(char)(grade+8);
	System.out.println("Now the encrypted grade is "+ encryptedgrade);
	System.out.println(grade);
	char decryptedgrade=(char)(encryptedgrade-8);
	System.out.println("Now the decrypted grade is "+ decryptedgrade);
}
}
