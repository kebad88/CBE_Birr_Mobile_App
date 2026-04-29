package com.example.databaseapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.nio.Buffer;

public class MainActivity extends AppCompatActivity {
 MydbHelper mydb;
    EditText editid,editfname,editlname,editmark;
    Button insert,update,delete,view,search;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mydb = new MydbHelper(this);

        editid = findViewById(R.id.edid);
        editfname = findViewById(R.id.edfn);
        editlname = findViewById(R.id.edln);
        editmark = findViewById(R.id.editTextText4);
        insert = findViewById(R.id.btninsert);
        update = findViewById(R.id.btnupdate);
        delete = findViewById(R.id.btndelete);
        view = findViewById(R.id.btnview);
        search = findViewById(R.id.btnsearch);
        Add();
        Update();
        Delete();
        Retrive();
        RetrivebyID();
    }
    public void Add(){
        insert.setOnClickListener(view -> {
            try {
                boolean i= mydb.InsertData(Integer.parseInt(editid.getText().toString())
                        ,editfname.getText().toString(),editlname.getText().toString(),
                        Float.parseFloat(editmark.getText().toString()));
                if(i==true)
                    showmessage("Success", "Data is inserted successfully");
                else
                    showmessage("Error", "Data is not inserted");
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            } finally {
            }
        });
    }
    public void Update(){
        update.setOnClickListener(view -> {
            boolean u=mydb.UpdateData(Integer.parseInt(editid.getText().toString()),editfname.getText().toString(),editlname.getText().toString(),Float.parseFloat(editmark.getText().toString()));
            if(u==true)
                showmessage("Success", "Data is updated successfully");
            else
                showmessage("Error", "Data is not updated");
        });

    }
    public void Delete(){
        delete.setOnClickListener(view -> {
            boolean d=mydb.DeleteData(Integer.parseInt(editid.getText().toString()));
            if(d==true)
                showmessage("Success", "Data is Deleted successfully");
            else
                showmessage("Error", "Data is not Deleted");
        });
    }
    public void Retrive(){
        view.setOnClickListener(view -> {
            Cursor res = mydb.getData();
            if (res.getCount()<=0)
                showmessage("Error", "No Data Found");
            else{
                StringBuffer buffer = new StringBuffer();
                int i=1;
                while (res.moveToNext()){
                    buffer.append(i+" Studnet Profile \n");
                    buffer.append("ID:"+res.getString(0)+"\n");
                    buffer.append("First Name:"+res.getString(1)+"\n");
                    buffer.append("Last Name:"+res.getString(2)+"\n");
                    buffer.append("MArk:"+res.getString(3)+"\n\n");
                    i++;
            }
                showmessage("Student Data",buffer.toString());
            }
        });
    }
    public void RetrivebyID(){
        search.setOnClickListener(view -> {

        });

    }
    public void showmessage(String t, String m){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(t);
        builder.setMessage(m);
        builder.show();
    }



}