package com.example.sqlite_db;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName;
    Button btnInsert, btnView, btnUpdate, btnDelete;
    TextView tvResult;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);

        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        tvResult = findViewById(R.id.tvResult);

        dbHelper = new DBHelper(this);

        // INSERT
        btnInsert.setOnClickListener(v -> {

            int id = Integer.parseInt(etId.getText().toString());
            String name = etName.getText().toString();

            boolean check = dbHelper.insertData(id, name);

            if(check)
                Toast.makeText(this,
                        "Inserted Successfully",
                        Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this,
                        "Insertion Failed",
                        Toast.LENGTH_SHORT).show();
        });

        // VIEW
        btnView.setOnClickListener(v -> {

            Cursor cursor = dbHelper.getData();

            StringBuilder builder = new StringBuilder();

            while(cursor.moveToNext()) {

                builder.append("ID : ")
                        .append(cursor.getInt(0))
                        .append("\n");

                builder.append("Name : ")
                        .append(cursor.getString(1))
                        .append("\n\n");
            }

            tvResult.setText(builder.toString());
        });

        // UPDATE
        btnUpdate.setOnClickListener(v -> {

            int id = Integer.parseInt(etId.getText().toString());
            String name = etName.getText().toString();

            boolean check = dbHelper.updateData(id, name);

            if(check)
                Toast.makeText(this,
                        "Updated Successfully",
                        Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this,
                        "Update Failed",
                        Toast.LENGTH_SHORT).show();
        });

        // DELETE
        btnDelete.setOnClickListener(v -> {

            int id = Integer.parseInt(etId.getText().toString());

            boolean check = dbHelper.deleteData(id);

            if(check)
                Toast.makeText(this,
                        "Deleted Successfully",
                        Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this,
                        "Delete Failed",
                        Toast.LENGTH_SHORT).show();
        });
    }
}