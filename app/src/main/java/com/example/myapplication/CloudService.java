package com.example.myapplication;

import android.os.Handler;
import android.os.Looper;

import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CloudService {

    public interface Callback {
        void onSuccess(int count);
        void onError(String message);
    }

    private static final String DB_URL =
            "https://myapplicationdb-3f6d4-default-rtdb.firebaseio.com/modules.json";
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    // PUT request: uploads all modules to the Firebase Realtime Database
    public static void backup(List<Module> modules, Callback callback) {
        executor.execute(() -> {
            HttpURLConnection conn = null;
            try {
                JSONObject root = new JSONObject();
                for (Module m : modules) {
                    JSONObject o = new JSONObject();
                    o.put("title", m.getTitle());
                    o.put("description", m.getDescription());
                    o.put("favorite", m.isFavorite());
                    root.put("m" + m.getId(), o);
                }
                byte[] data = root.toString().getBytes(StandardCharsets.UTF_8);

                URL url = new URL(DB_URL);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("PUT");
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                OutputStream os = conn.getOutputStream();
                os.write(data);
                os.close();

                int code = conn.getResponseCode();
                if (code == 200) {
                    mainHandler.post(() -> callback.onSuccess(modules.size()));
                } else {
                    mainHandler.post(() -> callback.onError("Server returned " + code));
                }
            } catch (Exception e) {
                String msg = e.getMessage() == null ? "Network error" : e.getMessage();
                mainHandler.post(() -> callback.onError(msg));
            } finally {
                if (conn != null) conn.disconnect();
            }
        });
    }
}