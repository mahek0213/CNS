// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;
import java.math.*;
import java.security.*;

class ASSIGN6 {

    public static void main(String[] args)throws Exception {
        Scanner sc=new Scanner(System.in);
        
        
        //key generation
        BigInteger p=BigInteger.probablePrime(256,new Random());
        BigInteger q=BigInteger.probablePrime(256,new Random());
        BigInteger n=p.multiply(q);
        BigInteger phi=(p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
        
        BigInteger e=BigInteger.valueOf(65537);
        if(!phi.gcd(e).equals(BigInteger.ONE))
        {
            e=BigInteger.valueOf(3);
        }
        
        BigInteger d=e.modInverse(phi);
        System.out.println("Public key(e,n) : ("+e+","+n+")");
        System.out.println("Public key(e,n) : ("+d+","+n+")");
        //encryption
        
        
        System.out.print("Enter the msg: ");
        String msg=sc.next();
        
        //1.hashcode 
         System.out.print("Sender site..! ");
         byte[] bytehash=MessageDigest.getInstance("SHA-256").digest(msg.getBytes());
         String hashhex=HexFormat.of().formatHex(bytehash);
         System.out.println("HashCode of msg is : "+hashhex);
        //2.digital signature
        
         BigInteger hashInt = new BigInteger(1,bytehash);
         BigInteger signature = hashInt.modPow(d,n);
         System.out.println("Signatre is :"+signature);
         
         System.out.println("Message and signature is sent..");
         
         System.out.println("Receivers site..");
        
        //decryption
    byte[] hash=MessageDigest.getInstance("SHA-256").digest(msg.getBytes());
         String hex=HexFormat.of().formatHex(hash);
         System.out.println("HashCode of msg is : "+hex);
        //2.digital signature
        
         BigInteger Int = new BigInteger(1,hash);
         BigInteger dec = signature.modPow(e,n);
        //  System.out.println("Signatre is :"+dec);
        //1.hashcode 
        
        String decrypt = dec.toString(16);
        
        if(decrypt.length() < hashhex.length())
        {
            decrypt = "0" + decrypt;
        }
        System.out.println("Decrypted mg: "+decrypt);
        if(Int.equals(hashInt))
        {
            System.out.println("Msg is verified");
        }else{
            System.out.println("Not Verified");
        }
        //2.digital signature
        
    }
}