package org.baltimorecityschools.firebasedemobso;


import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class MainActivity extends AppCompatActivity {


    TextView messageTV;
    Button sendBTN, retrieveBTN;
    FirebaseDatabase database;
    DatabaseReference myRef;
    EditText nameET;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        messageTV = (TextView) findViewById(R.id.messageTV);
        sendBTN = (Button) findViewById(R.id.sendBTN);
        retrieveBTN = (Button) findViewById(R.id.retrieveBTN);
        nameET = (EditText) findViewById(R.id.nameET);


        sendBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                database = FirebaseDatabase.getInstance();
                String name = nameET.getText().toString();
                myRef = database.getReference("name");
                myRef.setValue(name);
            }

        });


        retrieveBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                myRef.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot dataSnapshot) {

                        String value = dataSnapshot.getValue(String.class);
                        Log.d("Firebase", "Value is: " + value);
                        messageTV.setText(value);
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {

                        Log.w("Firebase", "Failed to read value.", error.toException());
                    }
                });
            }
        });


    }

}





