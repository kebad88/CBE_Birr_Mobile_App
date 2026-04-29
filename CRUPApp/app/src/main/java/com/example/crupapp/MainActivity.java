package com.example.crupapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText id, fname, lname, mark;
    Button add, select, update, delete, search;
    DatabaseHelper myDb;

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

        id = (EditText) findViewById(R.id.id);
        fname = (EditText) findViewById(R.id.fname);
        lname = (EditText) findViewById(R.id.lname);
        mark = (EditText) findViewById(R.id.mark);
        add = (Button) findViewById(R.id.btnadd);
        select = (Button) findViewById(R.id.btnselect);
        update = (Button) findViewById(R.id.btnupdate);
        delete = (Button) findViewById(R.id.btndelete);
        search = (Button) findViewById(R.id.btnsearch);
        myDb = new DatabaseHelper(this);
        add();
        select();
        update();
        delete();
        search();
    }
    public void add(){
        add.setOnClickListener(v->{
            String fname = this.fname.getText().toString();
            String lname = this.lname.getText().toString();
            int mark = Integer.parseInt(this.mark.getText().toString());
           boolean isInserted = myDb.insertData(fname, lname, mark);
        });
    }
    public void select(){
        select.setOnClickListener(v->{
            Cursor res = myDb.getAllData();
            if (res.getCount() == 0) {
                showmessage("Error", "Nothing found");
                return;
            }
            else {
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()) {
                    buffer.append("ID : " + res.getString(0) + "\n");
                    buffer.append("First Name : " + res.getString(1) + "\n");
                    buffer.append("Last Name : " + res.getString(2) + "\n");
                    buffer.append("Mark : " + res.getString(3) + "\n\n");
                }
                showmessage("Student Data", buffer.toString());
            }
        });
    }
    public void update(){
        update.setOnClickListener(v->{
            String id = this.id.getText().toString();
            String fname = this.fname.getText().toString();
            String lname = this.lname.getText().toString();
            int mark = Integer.parseInt(this.mark.getText().toString());
            boolean isUpdated = myDb.updateData(id, fname, lname, mark);
            if (isUpdated == true)
                showmessage("Success", "Data Updated");
            else
                showmessage("Error", "Data not Updated");
        });
    }
    public void delete(){
        delete.setOnClickListener(v->{
            String id = this.id.getText().toString();
            Integer deletedRows = myDb.deleteData(id);
            if (deletedRows > 0)
                showmessage("Success", "Data Deleted");
            else
                showmessage("Error", "Data not Deleted");

        });
    }
    public void search(){
        search.setOnClickListener(v->{
            String id = this.id.getText().toString();
            Cursor res = myDb.searchData(id);
            if (res.getCount() == 0) {
                showmessage("Error", "Nothing found");
                return;
            }
            else {
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()) {
                    buffer.append("ID : " + res.getString(0) + "\n");
                    buffer.append("First Name : " + res.getString(1) + "\n");
                    buffer.append("Last Name : " + res.getString(2) + "\n");
                    buffer.append("Mark : " + res.getString(3) + "\n\n");
                }
                showmessage("Student Data", buffer.toString());

            }
        });
    }
    public void showmessage(String Title, String Message){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(Title);
        builder.setMessage(Message);
        builder.show();
    }
}