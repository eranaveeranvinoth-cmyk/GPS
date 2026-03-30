package com.example.ex7_091; 
 
 
import android.content.Intent; 
import android.net.Uri; 
import android.os.Bundle; 
import android.widget.Button; 
 
import androidx.activity.EdgeToEdge; 
import androidx.appcompat.app.AppCompatActivity; 
import androidx.core.graphics.Insets; 
import androidx.core.view.ViewCompat; 
import androidx.core.view.WindowInsetsCompat; 
 
public class MainActivity extends AppCompatActivity { 
 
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
 
        Button btnOpenMap = findViewById(R.id.btn_open_map); 
 
        btnOpenMap.setOnClickListener(v -> { 
 
            double latitude = 9.591605; 
            double longitude = 77.947231; 
 
            String label = "Kamaraj College of Engineering and Technology, K. Vellakulam"; 
 
            Uri gmmIntentUri = Uri.parse( 
                    "geo:0,0?q=" + latitude + "," + longitude + "(" + Uri.encode(label) + ")" 
            ); 
 
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri); 
 
            mapIntent.setPackage("com.google.android.apps.maps"); 
 
            if (mapIntent.resolveActivity(getPackageManager()) != null) { 
                startActivity(mapIntent); 
            } else { 
                String url = "https://www.google.com/maps/search/?api=1&query=" 
                        + latitude + "," + longitude; 
 
                Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url)); 
                startActivity(webIntent); 
            } 
        }); 
    } 
} 

 