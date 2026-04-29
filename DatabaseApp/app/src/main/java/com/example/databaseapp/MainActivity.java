package com.example.databaseapp;

import android.database.Cursor;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper myDB;
    EditText fname,lname,marks,id;
    Button btninsert,btnview,btnupdate,btnsearch,btndelete;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDB =new DatabaseHelper(this);
        fname=findViewById(R.id.fname);
        lname=findViewById(R.id.lname);
        marks=findViewById(R.id.mark);
        btninsert=findViewById(R.id.btninsert);
        btnview=findViewById(R.id.btnview);
        btnupdate=findViewById(R.id.btnupdate);
        id=findViewById(R.id.id);
        btnsearch=findViewById(R.id.btnsearch);
        btndelete=findViewById(R.id.btnDelete);

        // to select all records from the table
        btnview.setOnClickListener(View -> {
            Cursor res = myDB.getAllData();
            if (res.getCount() == 0) {
                Message("Error", "No Data is found");
            } else {
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()) {
                    buffer.append("ID: " + res.getString(0) + "\n");
                    buffer.append("First Name:" + res.getString(1) + "\n");
                    buffer.append("Last Name:" + res.getString(2) + "\n");
                    buffer.append("Mark:" + res.getString(3) + "\n\n");
                }
                Message("Student Data", buffer.toString());
            }});

        // to insert data into the table
            btninsert.setOnClickListener(v -> {
                boolean isInserted = myDB.insertData(fname.getText().toString(), lname.getText().toString(), marks.getText().toString());
                if (isInserted == true)
                    Toast.makeText(MainActivity.this, "Data Inserted", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(MainActivity.this, "Data not Inserted", Toast.LENGTH_LONG).show();
            });
            // to update data in the table
        btnupdate.setOnClickListener(v -> {
            boolean isUpdated = myDB.updateData(id.getText().toString(),fname.getText().toString(), lname.getText().toString(), marks.getText().toString());
            if (isUpdated == true)
                Toast.makeText(MainActivity.this, "Data Updated", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(MainActivity.this, "Data not Updated", Toast.LENGTH_LONG).show();
        });
        // to delete data from the table
        btndelete.setOnClickListener(v -> {
            Integer deletedRows = myDB.deleteData(id.getText().toString());
            if (deletedRows > 0)
                Toast.makeText(MainActivity.this, "Data Deleted", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(MainActivity.this, "Data not Deleted", Toast.LENGTH_LONG).show();

        });
        // to search data from the table
        btnsearch.setOnClickListener(v -> {
            Cursor res = myDB.getSingleData(id.getText().toString());
            if (res.getCount() == 0) {
                Message("Error", "No Data is found");
            } else {
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()) {
                    buffer.append("ID: " + res.getString(0) + "\n");
                    buffer.append("First Name:" + res.getString(1) + "\n");
                    buffer.append("Last Name:" + res.getString(2) + "\n");
                    buffer.append("Mark:" + res.getString(3) + "\n\n");
                }
                Message("Student Data", buffer.toString());
            }
            });

        }


        // to display the data in the alert dialog
        public void Message(String Title, String Message){
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setCancelable(true);
            builder.setTitle(Title);
            builder.setMessage(Message);
            builder.show();
        }

}