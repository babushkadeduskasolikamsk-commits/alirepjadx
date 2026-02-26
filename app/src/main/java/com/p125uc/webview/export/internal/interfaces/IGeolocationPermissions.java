package com.p125uc.webview.export.internal.interfaces;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Interface;
import java.util.Set;

@Interface
/* loaded from: classes5.dex */
public interface IGeolocationPermissions {
    void allow(String str);

    void clear(String str);

    void clearAll();

    void getAllowed(String str, ValueCallback<Boolean> valueCallback);

    void getOrigins(ValueCallback<Set<String>> valueCallback);
}
