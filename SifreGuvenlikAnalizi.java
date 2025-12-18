package Uygulama8;


import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
public class SifreGuvenlikAnalizi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		System.out.println("kaç şifre test edeceksiniz: ");
		int sSayi=input.nextInt();
		input.nextLine();
		StringBuilder buffer=new StringBuilder(2000);
		buffer.append("*** ŞİFRE GÜVENLİK ANALİZİ ***").append("\n");
		int gucluS=0,ortaS=0,zayifS=0;
		double basariOran;
		for(int i=1;i<=sSayi;i++) {
			System.out.println("--- Şifre "+i +"---");
			System.out.println("Şifre girin");
			String sifre=input.nextLine();
			int puan=0;
			int size=(int)sifre.length();


		String uzunluk,bHarf,kHarf,rakam,oKarakter;
			if (sifre.matches(".{8,}")) {
			    puan += 20;
			    uzunluk="[OK]";
			}
			else {
				uzunluk="[NOT]";
			}

			if (sifre.matches(".*[A-Z].*")) {
			    puan += 20;
			    bHarf="[OK]";
			}
			else {
				bHarf="[NOT]";
			}

			if (sifre.matches(".*[a-z].*")) {
			    puan += 20;
			    kHarf="[OK]";
			}
			else {
			    kHarf="[NOT]";
			}

			if (sifre.matches(".*[0-9].*")) {
			    puan += 20;
			    rakam="[OK]";
			}
			else {
			    rakam="[NOT]";
			}	
			if (sifre.matches(".*[!@#$%^&*()_+\\-={}\\[\\]:;'\"\\\\|,.<>/?].*")) {
			    puan += 20;
			    oKarakter = "[OK]";
			} else {
			    oKarakter = "[NOT]";
			}
			String guc;
			if(puan<=100&&puan>80) {
				guc="GÜÇLÜ"; 
				gucluS++;
			}
			else if(puan>=60&&puan<=80) {
				guc="ORTA";
				ortaS++;
			}
			else{
				guc="ZAYIF";
				zayifS++;
			}
			buffer.append("Şifre ").append(i).append("\n");
			buffer.append("Şifre       : ").append(sifre).append("\n");
			buffer.append("Uzunluk       : ").append(size).append("\n");
			buffer.append("Güvenlik       : ").append(guc).append(" (").append(puan).append("/100)").append("\n").append("\n");

			System.out.println(guc+" şifre ("+puan+"/100)\n");
			buffer.append("Kontroller:").append("\n");
			buffer.append(uzunluk+" Min 8 karakter ").append("\n");
			buffer.append(bHarf+" Büyük harf (A-Z) ").append("\n");
			buffer.append(kHarf+" kücük harf (a-z) ").append("\n");
			buffer.append(rakam+" Rakam (0-9) ").append("\n");
			buffer.append(oKarakter+" Özel karakter (!@#$...) ").append("\n").append("\n");
	}
		buffer.append("***GENEL İSTATİSTİKLER***").append("\n");
		buffer.append("Toplam şifre   : ").append(sSayi).append("\n");
		buffer.append("Güçlü şifre   : ").append(gucluS).append("\n");
		buffer.append("Orta şifre   : ").append(ortaS).append("\n");
		buffer.append("Zayif şifre   : ").append(zayifS).append("\n");
		basariOran = (double) gucluS / sSayi * 100;
		buffer.append("Başarı oranı    : ").append(basariOran).append("%").append("\n");
		System.out.println(buffer);
		dosyayaYazdir("sifre_analizi.txt", buffer.toString());
		System.out.println("Dosyaya Kaydedildi");		
}
	public static void dosyayaYazdir(String dosyaAdi, String icerik) {
	    try (BufferedWriter bwriter = Files.newBufferedWriter(
	            Paths.get(dosyaAdi),
	            StandardCharsets.UTF_8)) {
	        bwriter.write(icerik);
	    } catch (IOException e) {
	        System.out.println("Dosya yazma hatası: " + e.getMessage());
	    }
	}
}
