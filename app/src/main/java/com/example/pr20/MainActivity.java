package com.example.pr20;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    EditText edName, edSurname, edMail, edPhone, edAge, edCity;
    Button save, read;
    TextView tvResult;

    private DatabaseReference myDataBase;
    final String USER_KEY = "User";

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

        edName = findViewById(R.id.name);
        edSurname = findViewById(R.id.surname);
        edMail = findViewById(R.id.mail);
        edPhone = findViewById(R.id.phone);
        edAge = findViewById(R.id.age);
        edCity = findViewById(R.id.city);

        save = findViewById(R.id.save);
        read = findViewById(R.id.read);

        save.setOnClickListener(this);
        read.setOnClickListener(this);

        tvResult = findViewById(R.id.tvResult);

        myDataBase = FirebaseDatabase.getInstance().getReference(USER_KEY);

    }

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.save) {

            String name = edName.getText().toString();
            String surname = edSurname.getText().toString();
            String mail = edMail.getText().toString();
            String phone = edPhone.getText().toString();
            String age = edAge.getText().toString();
            String city = edCity.getText().toString();

            User newUser = new User(name, surname, mail, phone, age, city);

            myDataBase.push().setValue(newUser);

        }

        if (v.getId() == R.id.read) {

            myDataBase.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {

                    StringBuilder result = new StringBuilder();

                    for (DataSnapshot ds : snapshot.getChildren()) {

                        User user = ds.getValue(User.class);

                        if (user != null) {
                            result.append("Имя: ").append(user.name).append("\n");
                            result.append("Фамилия: ").append(user.surname).append("\n");
                            result.append("Почта: ").append(user.mail).append("\n");
                            result.append("Телефон: ").append(user.phone).append("\n");
                            result.append("Возраст: ").append(user.age).append("\n");
                            result.append("Город: ").append(user.city).append("\n\n");
                        }
                    }

                    tvResult.setText(result.toString());
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    tvResult.setText("Ошибка");

                }
            });
        }
    }
}