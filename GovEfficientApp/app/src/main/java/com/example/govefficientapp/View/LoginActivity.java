// LoginActivity.java
package com.example.govefficientapp.View;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.DataRepository;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserRole;
import com.example.govefficientapp.R;

import com.example.govefficientapp.Utils.HashUtils;
import com.example.govefficientapp.View.Citizen.CitizenActivity;
import com.example.govefficientapp.View.Coordinator.CoordinatorActivity;
import com.example.govefficientapp.View.Worker.WorkerActivity;

import java.util.List;

/**
 * Login Activity. The first screen of our app. Allow users to login through input, and give visual
 * feedback if anything goes wrong. If the user input match something in database, then login to the
 * role and start the activity.
 * @author Ruimin Ba
 */
public class LoginActivity extends AppCompatActivity {
    private EditText etEmail;
    private EditText etPassword;
    private Button btnLogin;

    private AppFacade appFacade;
    private Switch switch1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        appFacade = AppFacade.getInstance(this);
        DataRepository dataRepository = DataRepository.getInstance(this);
        dataRepository.getDataStreamManager().setFacade(appFacade);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        switch1   = findViewById(R.id.switch1);

        // set default state
        if (dataRepository.isDataStream()){
            switch1.setChecked(true);
        }else
            switch1.setChecked(false);


        // listen for changes
        switch1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                dataRepository.setDataStream(isChecked);
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = etEmail.getText().toString().trim();
                String pwdInput = etPassword.getText().toString();
                if (email.isEmpty() || pwdInput.isEmpty()) {
                    Toast.makeText(LoginActivity.this,
                            "Please enter both email and password",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                User user = matchUser(email, pwdInput);
                if (user == null) {
                    Toast.makeText(LoginActivity.this,
                            "Email or password is incorrect",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(LoginActivity.this,
                            "Login successful, role: " + user.getRole(),
                            Toast.LENGTH_SHORT).show();

                    launchActivity(user.getRole(), email, user);
                }
            }
        });
        
        // Let enter perform a click, so you can skip press button
        // Idea from: https://www.oryoy.com/news/android-kai-fa-ji-qiao-shi-xian-hui-che-jian-zhi-jie-chu-fa-que-ding-an-niu-gong-neng.html
        etPassword.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_DONE) {
                    btnLogin.performClick();
                    return true;
                }
                return false;
            }
        });
    }

    /**
     * Find the user by email, then compare the stored SHA-256 hash
     * with the hash of the entered password.
     *
     * @param email     the user's email
     * @param password  the plain-text password entered by the user
     * @return the matching User object if credentials are valid, otherwise null
     */
    private User matchUser(String email, String password) {
        List<User> all = appFacade.getAllUsers();
        String inputHash = HashUtils.sha256(password);
        for (User u : all) {
            if (u.getEmail().equalsIgnoreCase(email) &&
                    inputHash.equals(u.getPassword())) {
                return u;
            }
        }
        return null;
    }

    /**
     * Launch the appropriate activity based on the user's role.
     *
     * @param role  the UserRole enum
     * @param email the user's email to pass to the next activity
     */
    private void launchActivity(UserRole role, String email, User user) {
        Intent intent;
        appFacade.setCurrentLoginUser(user);
        appFacade.startStream();
        switch (role) {
            case CITIZEN:

                intent = new Intent(this, CitizenActivity.class);
                break;
            case WORKER:
                intent = new Intent(this, WorkerActivity.class);
                break;
            case COORDINATOR:
                intent = new Intent(this, CoordinatorActivity.class);
                break;
            default:
                Toast.makeText(this, "Invalid role", Toast.LENGTH_SHORT).show();
                return;
        }
        intent.putExtra("email", email);
        intent.putExtra("id", user.getUserId());
        startActivity(intent);
        finish();
    }
}
