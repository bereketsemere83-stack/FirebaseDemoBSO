package org.baltimorecityschools.firebasedemobso;


import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import com.google.firebase.Firebase;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


import java.util.HashMap;


public class MainActivity extends AppCompatActivity {




    TextView messageTV;
    Button sendBTN, retrieveNTN;
    FirebaseDatabase database;
    DatabaseReference myRef;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        messageTV = (TextView) findViewById(R.id.messageTV);
        sendBTN = (Button) findViewById(R.id.sendBTN);
        retrieveNTN = (Button) findViewById(R.id.retrieveBTN);




        sendBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                database = FirebaseDatabase.getInstance();
                myRef = database.getReference("message");
                myRef.setValue("Hello, world!");
            }


        });
    }
}
