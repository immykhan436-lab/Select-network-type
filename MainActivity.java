package net.menu;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        try {
            startActivity(new Intent().setClassName(
                "com.android.phone",
                "com.android.phone.settings.RadioInfo"));
        } catch (Exception e) {
            Toast.makeText(this, "Blocked. Dial *#*#4636#*#*",
                Toast.LENGTH_LONG).show();
        }
        finish();
    }
}
