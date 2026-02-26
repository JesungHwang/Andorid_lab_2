//I, Jesung Hwang, 000733643 certify that this material is my original work.
//No other person's work has been used without due acknowledgement.

package ca.mohawk.hwang_lab_3;

import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    private boolean isUnlocked = false;
    private boolean failedAttempt = false;
    private Snackbar passwordSnackBar;
    private boolean showSnackBar = false;
    private final String PASSWORD = "1234";

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("showSnackBar", showSnackBar);
        outState.putBoolean("isUnlocked", isUnlocked);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        if (savedInstanceState != null) {
            showSnackBar = savedInstanceState.getBoolean("showSnackBar", false);
            isUnlocked = savedInstanceState.getBoolean("isUnlocked", false);
        }
        TextView textview = findViewById(R.id.textView);
        textview.setText(getString(R.string.locked_message));
    }

    @Override
    protected void onResume() {
        super.onResume();
        handleRotation();
    }

    public void onShowSnackBar(View v) {
        View mainScreen = findViewById(R.id.main);
        passwordSnackBar = Snackbar.make(mainScreen, "", Snackbar.LENGTH_INDEFINITE);
        View customSnackView = getLayoutInflater().inflate(R.layout.sbar, null);
        ViewGroup snackbarLayout = (ViewGroup) passwordSnackBar.getView();

        snackbarLayout.setPadding(25, 25, 25, 25);
        snackbarLayout.addView(customSnackView, 0);
        Button unlockBtn = customSnackView.findViewById(R.id.unlockButton);
        EditText passwordInput = customSnackView.findViewById(R.id.passwordInput);
        unlockBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String entered = passwordInput.getText().toString();

                if (entered.equals(PASSWORD)) {
                    isUnlocked = true;
                    dismissSnackBar();
                    TextView textview = findViewById(R.id.textView);
                    textview.setText(getString(R.string.secret_data));
                } else {
                    dismissSnackBar();
                    showDialog(null);
                }
            }
        });
        passwordSnackBar.show();
    }

    private void dismissSnackBar() {
        if (passwordSnackBar != null && passwordSnackBar.isShown()) {
            passwordSnackBar.dismiss();
        }
    }

    private void handleRotation() {
        int rotation = getDisplay().getRotation();
        boolean isPortrait = (rotation == Surface.ROTATION_0 || rotation == Surface.ROTATION_180);
        TextView tv = findViewById(R.id.textView);
        if (isUnlocked) {
            tv.setText(getString(R.string.secret_data));
            return;
        }
        if (!isPortrait) {
            showSnackBar = true;
            dismissSnackBar();
            tv.setText(getString(R.string.landscape_message));
            return;
        }
        if (failedAttempt) {
            failedAttempt = false;
            tv.setText(getString(R.string.locked_message));
            return;
        }
        if(showSnackBar){
            onShowSnackBar(null);
        }
    }

    public void showDialog(View v) {
        failedAttempt = true;
        AlertDialog.Builder builder =new AlertDialog.Builder(this);
        builder.setMessage("Wrong Password");
        builder.setCancelable(false);
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }
}
