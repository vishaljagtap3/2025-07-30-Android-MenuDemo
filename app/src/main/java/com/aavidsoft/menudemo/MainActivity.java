package com.aavidsoft.menudemo;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private final int MENU_INFO = 1;
    private final int MENU_HELP = 2;
    private final int MENU_SETTINGS = 3;

    private final int MENU_PHONE_SETTINGS = 11;
    private final int MENU_SYSTEM_SETTINGS = 12;

    private final int MENU_COPY = 22;
    private final int MENU_CUT = 23;
    private final int MENU_PASTE = 24;
    private final int MENU_APPEND = 25;


    private CheckBox chkSettings;

    private TextView txtData;
    private EditText edtData;

    private String data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chkSettings = findViewById(R.id.chkSettings);
        txtData = findViewById(R.id.txtData);
        edtData = findViewById(R.id.edtData);

        registerForContextMenu(txtData);
        registerForContextMenu(edtData);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View view, ContextMenu.ContextMenuInfo menuInfo) {
        if(view == txtData) {
            mt("onCreateContentMenuCalled: txtData");
            menu.add(1, MENU_PASTE, 0, "Paste");
            menu.add(1, MENU_APPEND, 0, "Append");
        }
        if(view == edtData) {
            mt("onCreateContentMenuCalled: edtData");
            menu.add(1, MENU_COPY, 0, "Copy");
            menu.add(1, MENU_CUT, 0, "Cut");
        }

    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case MENU_COPY:
                data = edtData.getText().toString();
                break;
            case MENU_CUT:
                data = edtData.getText().toString();
                edtData.setText("");
                break;
            case MENU_PASTE:
                txtData.setText(data);
                break;
            case MENU_APPEND:
                txtData.append(data);
                break;

        }
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        mt("onCreateOptionsMenu");

        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.activity_main_menu, menu);

        /*MenuItem menuItem = menu.add(1, MENU_INFO, 1, "Info");
        menuItem.setAlphabeticShortcut('i');
        menuItem.setNumericShortcut('9');
        menuItem.setIcon(R.drawable.info);
        menuItem.setCheckable(true);
        menuItem.setChecked(true);
        menuItem.setShowAsAction(MenuItem.SHOW_AS_ACTION_IF_ROOM);

        menu.add(1, MENU_HELP, 1, "Help");
        SubMenu subMenu = menu.addSubMenu(1, MENU_SETTINGS, 1, "Settings");

        subMenu.add(2, MENU_PHONE_SETTINGS, 0, "Phone Settings");
        subMenu.add(2, MENU_SYSTEM_SETTINGS, 0, "System Settings");*/

        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        //mt("onPrepareOptionsMenu");
        //MenuItem menuItemSettings = menu.findItem(MENU_SETTINGS);
        MenuItem menuItemSettings = menu.findItem(R.id.menuSettings);
        menuItemSettings.setEnabled(chkSettings.isChecked());
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == R.id.menuInfo) {
            mt("Info selected");
            return true;
        }

        if(item.getItemId() == R.id.menuHelp) {
            mt("Help selected");
            return true;
        }

        if(item.getItemId() == R.id.menuSettings) {
            mt("Settings selected");
            return true;
        }

        if(item.getItemId() == R.id.menuPhoneSettings) {
            mt("Phone Settings selected");
            return true;
        }

        if(item.getItemId() == R.id.menuSystemSettings) {
            mt("System Settings selected");
            return true;
        }

        /*switch (item.getItemId()) {
            case MENU_INFO:
                mt("Info selected");
                break;
            case MENU_HELP:
                mt("Help selected");
                break;
            case MENU_SETTINGS:
                mt("Settings selected");
                break;

            case MENU_PHONE_SETTINGS:
                mt("Phone Settings selected");
                break;

            case MENU_SYSTEM_SETTINGS:
                mt("System Settings selected");
                break;
        }*/
        return true;
    }

    private void mt(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }
}