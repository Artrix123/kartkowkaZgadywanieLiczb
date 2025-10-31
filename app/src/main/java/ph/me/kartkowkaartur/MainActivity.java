package ph.me.kartkowkaartur;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Random random = new Random();
    TextView liczba, tekst;
    ImageButton plus,minus;
    Button wylosuj, sprawdz;
    int wylosowanaLiczba, currentLiczba;
    boolean czyWylosowana;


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

        tekst = findViewById(R.id.textView3);
        liczba = findViewById(R.id.textView);
        plus = findViewById(R.id.imageButton2);
        minus = findViewById(R.id.imageButton);
        wylosuj = findViewById(R.id.button);
        sprawdz = findViewById(R.id.button2);
        if (savedInstanceState!=null){
            currentLiczba = savedInstanceState.getInt("LICZBA");
            liczba.setText(String.valueOf(currentLiczba));
            czyWylosowana = savedInstanceState.getBoolean("CZYWYLOSOWANA");
            wylosowanaLiczba = savedInstanceState.getInt("WYLOSOWANALICZBA");
        }
        else {
            currentLiczba = 50;
            czyWylosowana = false;
        }

        wylosuj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        wylosuj();
                    }
                }
        );
        plus.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (currentLiczba<100) {
                            currentLiczba++;
                            liczba.setText(String.valueOf(currentLiczba));
                        }
                    }
                }
        );
        minus.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (currentLiczba>0) {
                            currentLiczba--;
                            liczba.setText(String.valueOf(currentLiczba));
                        }
                    }
                }
        );
        sprawdz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (czyWylosowana==false){
                            wylosuj();
                        }
                        if (currentLiczba==wylosowanaLiczba) {
                            liczba.setText("Gratulacje trafiłeś!");
                            koniec();
                        }
                        else if (currentLiczba<wylosowanaLiczba){
                            zaMalo();
                        }
                        else {
                            zaDuzo();
                        }
                    }
                }
        );
    }
    public void wylosuj(){
        wylosowanaLiczba = random.nextInt(100);
        czyWylosowana = true;
    }
    public void zaMalo(){
        Toast.makeText(this, "Podałeś za małą liczbe", Toast.LENGTH_SHORT).show();
    }
    public void zaDuzo(){
        Toast.makeText(this, "Podałeś za dużą liczbe", Toast.LENGTH_SHORT).show();
    }
    public void koniec(){
        plus.setVisibility(View.GONE);
        minus.setVisibility(View.GONE);
        tekst.setVisibility(View.GONE);
        sprawdz.setVisibility(View.GONE);
        wylosuj.setVisibility(View.GONE);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("LICZBA", currentLiczba);
        outState.putInt("WYLOSOWANALICZBA", wylosowanaLiczba);
        outState.putBoolean("CZYWYLOSOWANA", czyWylosowana);
    }
}