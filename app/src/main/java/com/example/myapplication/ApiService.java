package com.example.myapplication;

import android.os.Handler;
import android.os.Looper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ApiService {

    public interface Callback {
        void onSuccess(List<String[]> posts);
        void onError(String message);
    }

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/posts?_limit=";
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    // GET request: downloads posts and returns {title, body} pairs
    public static void fetchPosts(int limit, Callback callback) {
        executor.execute(() -> {
            HttpURLConnection conn = null;
            try {
                URL url = new URL(BASE_URL + limit);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                int code = conn.getResponseCode();
                if (code != 200) {
                    postError(callback, "Server returned " + code);
                    return;
                }

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                reader.close();

                JSONArray arr = new JSONArray(sb.toString());
                List<String[]> result = new ArrayList<>();
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject o = arr.getJSONObject(i);
                    String title = o.getString("title");
                    String body = o.getString("body").replace("\n", " ");
                    result.add(new String[]{title, body});
                }
                mainHandler.post(() -> callback.onSuccess(result));
            } catch (Exception e) {
                postError(callback, e.getMessage() == null ? "Network error" : e.getMessage());
            } finally {
                if (conn != null) conn.disconnect();
            }
        });
    }

    private static void postError(Callback callback, String message) {
        mainHandler.post(() -> callback.onError(message));
    }
}