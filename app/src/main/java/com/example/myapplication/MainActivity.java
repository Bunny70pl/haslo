package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    EditText dlugosc;
    CheckBox maleLitery;
    CheckBox duzeLitery;
    CheckBox cyfry;
    CheckBox znakiSpecjalne;
    TextView mocHasla;
    TextView hasloText;
    Button generujHaslo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dlugosc = findViewById(R.id.editTextNumberDlugosc);
        maleLitery = findViewById(R.id.checkBoxMaleLitery);
        duzeLitery = findViewById(R.id.checkBoxDuzeLitery);
        cyfry = findViewById(R.id.checkBoxCyfry);
        znakiSpecjalne = findViewById(R.id.checkBoxZnakiSpecjalne);
        mocHasla = findViewById(R.id.textViewMocHasla);
        hasloText = findViewById(R.id.textViewHaslo);
        generujHaslo = findViewById(R.id.buttonGeneruj);
        generujHaslo.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        boolean czyMale = maleLitery.isChecked();
                        boolean czyDuze = duzeLitery.isChecked();
                        boolean czyCyfry = cyfry.isChecked();
                        boolean czySpecjalne = znakiSpecjalne.isChecked();
                        int dlugsoscHasla = Integer.parseInt(String.valueOf(dlugosc.getText()));
                        String haslo = generujHaslo(dlugsoscHasla,czyMale,czyDuze,czyCyfry,czySpecjalne);
                        fryfalnie(haslo);
                        int mocHaslaIlosc = 0;
                        if(czyMale){
                            mocHaslaIlosc++;
                        }
                        if(czyDuze){
                            mocHaslaIlosc++;
                        }
                        if(czyCyfry){
                            mocHaslaIlosc++;
                        }
                        if(czySpecjalne){
                            mocHaslaIlosc++;
                        }
                        if(mocHaslaIlosc == 4 && dlugsoscHasla > 12){
                            mocHasla.setText("Moc hasła: Mocne");
                            mocHasla.setTextColor(Color.GREEN);
                        }else if(mocHaslaIlosc == 3 && dlugsoscHasla > 9){
                            mocHasla.setText("Moc hasła: Srednie");
                            mocHasla.setTextColor(Color.YELLOW);
                        }else{
                            mocHasla.setText("Moc hasła: Slabe");
                            mocHasla.setTextColor(Color.RED);
                        }
                    }
                }
        );
    }

    /**
     * nazwa: generujHaslo
     * opis: generuje haslo z wybranych znakow oraz podanej dlugosci
     * @param liczbaLiter liczba calkowita przechowuje ilosc liter hasla
     * @param czymale zmienna logiczna czy w hasle wystepuja male litery
     * @param czyduze zmienna logiczna czy w hasle wystepuja duze litery
     * @param czycyfry zmienna logiczna czy w hasle wystepuja cyfry
     * @param czyznakiSpecjalne zmienna logiczna czy w hasle wystepuja znaki specjalne
     * @return zwarca haslo
     */
    private String generujHaslo(int liczbaLiter, boolean czymale, boolean czyduze, boolean czycyfry , boolean czyznakiSpecjalne){
        String haslo = "";
        String maleLitery = "qwertyuiopasdfghjklzxcvbnm";
        String duzeLitery = "QWERTYUIOPASDFGHJKLZXCVBNM";
        String cyfry = "1234567890";
        String wszystkieZnaki = "";
        String znakiSpejcalne = "!@#$%^&*()<>?:|{}|";
        Random random = new Random();

        if(czymale){
            int i = random.nextInt((maleLitery.length()));
            haslo+= maleLitery.charAt(i);
            wszystkieZnaki += maleLitery;
        }
        if(czycyfry){
            int i = random.nextInt((cyfry.length()));
            haslo+= cyfry.charAt(i);
            wszystkieZnaki += cyfry;
        }
        if(czyduze){
            int i = random.nextInt((duzeLitery.length()));
            haslo+= duzeLitery.charAt(i);
            wszystkieZnaki += duzeLitery;
        }
        if(czyznakiSpecjalne){
            int i = random.nextInt((znakiSpejcalne.length()));
            haslo+= znakiSpejcalne.charAt(i);
            wszystkieZnaki += znakiSpejcalne;
        }
        while(haslo.length() < liczbaLiter){
            int i = random.nextInt(wszystkieZnaki.length());
            haslo+= wszystkieZnaki.charAt(i);
        }
        return haslo;
    }
    /**
     * nazwa: generujHaslo
     * opis: losowe pomieszanie hasla
     * @param haslo  zmmienna tekstowa z haslem
     * @return zwarca haslo ale pomieszane
     */
    private String fryfalnie(String haslo){
        String wyfyrlane = "";
        Random random = new Random();
        while(haslo.length()>2){
            int i = random.nextInt(haslo.length() - 2)+1;
            wyfyrlane += haslo.charAt(i);
            haslo = haslo.substring(0,i) + haslo.substring(i+1);
        }
        int index1 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index1) + haslo.charAt(0) + wyfyrlane.substring(index1,wyfyrlane.length());
        int index2 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index2) + haslo.charAt(1) + wyfyrlane.substring(index2,wyfyrlane.length());
        Toast.makeText(this, wyfyrlane, Toast.LENGTH_SHORT).show();
        return wyfyrlane;
    }
}