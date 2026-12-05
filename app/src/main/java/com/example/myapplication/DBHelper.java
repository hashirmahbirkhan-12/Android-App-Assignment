package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "modules.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE modules (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, description TEXT, favorite INTEGER DEFAULT 0)");
        seed(db, "Profile", "View and manage your account details");
        seed(db, "Notifications", "Alerts and recent activity");
        seed(db, "Messages", "Chat with other users");
        seed(db, "Settings", "App preferences and theme");
        seed(db, "Help & Support", "FAQs and contact information");
        seed(db, "About", "App version and developer info");
    }

    private void seed(SQLiteDatabase db, String title, String description) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("description", description);
        db.insert("modules", null, v);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS modules");
        onCreate(db);
    }

    public List<Module> getAll(boolean favoritesOnly) {
        List<Module> list = new ArrayList<>();
        Cursor c = getReadableDatabase().query("modules", null,
                favoritesOnly ? "favorite = 1" : null, null, null, null, "id ASC");
        while (c.moveToNext()) {
            list.add(new Module(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3) == 1));
        }
        c.close();
        return list;
    }

    public void insert(String title, String description) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("description", description);
        getWritableDatabase().insert("modules", null, v);
    }

    public void update(int id, String title, String description) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("description", description);
        getWritableDatabase().update("modules", v, "id = ?", new String[]{String.valueOf(id)});
    }

    public void delete(int id) {
        getWritableDatabase().delete("modules", "id = ?", new String[]{String.valueOf(id)});
    }

    public void setFavorite(int id, boolean favorite) {
        ContentValues v = new ContentValues();
        v.put("favorite", favorite ? 1 : 0);
        getWritableDatabase().update("modules", v, "id = ?", new String[]{String.valueOf(id)});
    }
}