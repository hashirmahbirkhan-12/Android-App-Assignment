package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class BrowserActivity extends AppCompatActivity {

    private WebView webView;
    private EditText etUrl;
    private ProgressBar progressBar;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browser);

        webView = findViewById(R.id.webView);
        etUrl = findViewById(R.id.etUrl);
        progressBar = findViewById(R.id.progressBar);
        Button btnGo = findViewById(R.id.btnGo);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);

        // Keep links inside the app and update the address bar
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                etUrl.setText(url);
                progressBar.setVisibility(View.GONE);
                getSharedPreferences("app_prefs", MODE_PRIVATE)
                        .edit().putString("last_url", url).apply();
            }
        });

        // Loading bar
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                progressBar.setVisibility(newProgress < 100 ? View.VISIBLE : View.GONE);
                progressBar.setProgress(newProgress);
            }
        });

        btnGo.setOnClickListener(v -> loadFromBox());
        etUrl.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_GO) {
                loadFromBox();
                return true;
            }
            return false;
        });

        // Back button goes back in the page history first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack();
                } else {
                    finish();
                }
            }
        });

        String start = getIntent().getStringExtra("url");
        if (start == null) {
            SharedPreferences prefs = getSharedPreferences("app_prefs", MODE_PRIVATE);
            start = prefs.getString("last_url", "https://www.google.com");
        }
        webView.loadUrl(start);
    }

    private void loadFromBox() {
        String text = etUrl.getText().toString().trim();
        if (text.isEmpty()) return;

        String url;
        if (text.startsWith("http://") || text.startsWith("https://")) {
            url = text;
        } else if (text.contains(" ") || !text.contains(".")) {
            url = "https://www.google.com/search?q=" + Uri.encode(text);
        } else {
            url = "https://" + text;
        }
        webView.loadUrl(url);
    }
}