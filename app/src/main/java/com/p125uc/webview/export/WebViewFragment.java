package com.p125uc.webview.export;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public class WebViewFragment extends Fragment {

    /* renamed from: a */
    private WebView f38844a;

    /* renamed from: b */
    private boolean f38845b;

    public WebView getWebView() {
        if (this.f38845b) {
            return this.f38844a;
        }
        return null;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        WebView webView = this.f38844a;
        if (webView != null) {
            webView.destroy();
        }
        WebView webView2 = new WebView(getActivity());
        this.f38844a = webView2;
        this.f38845b = true;
        return webView2;
    }

    @Override // android.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        WebView webView = this.f38844a;
        if (webView != null) {
            webView.destroy();
            this.f38844a = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        this.f38845b = false;
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        this.f38844a.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        this.f38844a.onResume();
        super.onResume();
    }
}
