package com.example.myapplication;

import android.content.Context;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

public class ModuleDialog {

    // existing == null  -> Add, otherwise Edit
    public static void show(Context ctx, Module existing, DBHelper db, Runnable onDone) {
        LinearLayout box = new LinearLayout(ctx);
        box.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * ctx.getResources().getDisplayMetrics().density);
        box.setPadding(pad, pad / 2, pad, 0);

        EditText etTitle = new EditText(ctx);
        etTitle.setHint("Title");
        EditText etDesc = new EditText(ctx);
        etDesc.setHint("Description");
        box.addView(etTitle);
        box.addView(etDesc);

        if (existing != null) {
            etTitle.setText(existing.getTitle());
            etDesc.setText(existing.getDescription());
        }

        new AlertDialog.Builder(ctx)
                .setTitle(existing == null ? "Add Module" : "Edit Module")
                .setView(box)
                .setPositiveButton("Save", (d, w) -> {
                    String t = etTitle.getText().toString().trim();
                    String desc = etDesc.getText().toString().trim();
                    if (t.isEmpty()) {
                        Toast.makeText(ctx, "Title is required", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (existing == null) db.insert(t, desc);
                    else db.update(existing.getId(), t, desc);
                    onDone.run();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
