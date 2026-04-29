package com.example.androidwithdatabase;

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
    DatabaseHelper myDb;
    EditText id,name,witness;
    Button insert,update,select;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        myDb=new DatabaseHelper(this);
        id=findViewById(R.id.edid);
        name=findViewById(R.id.edname);
        witness=findViewById(R.id.edwit);
        insert=findViewById(R.id.btninsert);
        update=findViewById(R.id.btnupdate);
        select=findViewById(R.id.btnselect);

        insert.setOnClickListener(v->{
            myDb.insertData(Integer.parseInt(id.getText().toString()),
                    name.getText().toString(),
                    witness.getText().toString());

        });
        update.setOnClickListener(v->{
           myDb.updateData(Integer.parseInt(id.getText().toString()),
                   name.getText().toString(),
                   witness.getText().toString());
        });
        select.setOnClickListener(v->{
            myDb.getData();
            Cursor cursor=myDb.getData();
            if(cursor.getCount()==0){
                showMessage("Error","No Data Found");
            }
            StringBuffer buffer=new StringBuffer();
            while(cursor.moveToNext()){
                buffer.append("ID:"+cursor.getString(0)+"\n");
                buffer.append("Name:"+cursor.getString(1)+"\n");
                buffer.append("Witness:"+cursor.getString(2)+"\n \n");
            }
            showMessage("Inserted Data",buffer.toString());
        });

    }
    public void showMessage(String t,String m){
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(t);
        builder.setMessage(m);
        builder.show();
    }
}