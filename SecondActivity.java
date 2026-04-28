package com.ankit.luckynumberr;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class SecondActivity extends AppCompatActivity {
    TextView welcometxt, luckynumbertxt;
    Button share_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        welcometxt= findViewById(R.id.textView2);
        luckynumbertxt= findViewById(R.id.Lucky_number_txt);
        share_btn=findViewById(R.id.share_btn);
        //receiving data from main activity
       Intent i = getIntent();
       String userName = i.getStringExtra("name");
       int random_num= generateRandomNumber();
       luckynumbertxt.setText(""+random_num);
       share_btn.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               shareData(userName, random_num);
           }
       });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    //generating random number
    public int generateRandomNumber(){
        Random random = new Random();
        int upper_limit = 1000;
        int randomNumberGenerated = random.nextInt(upper_limit);
        return randomNumberGenerated;
    }
 public void shareData(String username, int randomNum){
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_SUBJECT,username+"got lucky today");
        i.putExtra(Intent.EXTRA_TEXT,"His Lucky umber is:"+randomNum);
        startActivity(Intent.createChooser(i,"Choose a Platform"));
 }
}