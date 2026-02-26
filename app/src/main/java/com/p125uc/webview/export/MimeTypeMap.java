package com.p125uc.webview.export;

import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IMimeTypeMap;
import java.util.HashMap;

@Api
/* loaded from: classes5.dex */
public class MimeTypeMap {

    /* renamed from: a */
    private static HashMap<Integer, MimeTypeMap> f38793a;

    /* renamed from: b */
    private IMimeTypeMap f38794b;

    private MimeTypeMap(IMimeTypeMap iMimeTypeMap) {
        this.f38794b = iMimeTypeMap;
    }

    /* renamed from: a */
    private static synchronized MimeTypeMap m46851a(int i11) throws RuntimeException {
        MimeTypeMap mimeTypeMap;
        try {
            if (f38793a == null) {
                f38793a = new HashMap<>();
            }
            mimeTypeMap = f38793a.get(Integer.valueOf(i11));
            if (mimeTypeMap == null) {
                mimeTypeMap = new MimeTypeMap(SDKFactory.m46941e(i11));
                f38793a.put(Integer.valueOf(i11), mimeTypeMap);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mimeTypeMap;
    }

    public static String getFileExtensionFromUrl(String str) {
        return getSingleton().f38794b.getFileExtensionFromUrlEx(str);
    }

    public static MimeTypeMap getSingleton() throws RuntimeException {
        return m46851a(SDKFactory.m46940e());
    }

    public String getExtensionFromMimeType(String str) {
        return this.f38794b.getExtensionFromMimeType(str);
    }

    public String getMimeTypeFromExtension(String str) {
        return this.f38794b.getMimeTypeFromExtension(str);
    }

    public boolean hasExtension(String str) {
        return this.f38794b.hasExtension(str);
    }

    public boolean hasMimeType(String str) {
        return this.f38794b.hasMimeType(str);
    }

    public String toString() {
        return "MimeTypeMap@" + hashCode() + "[" + this.f38794b + "]";
    }

    public static MimeTypeMap getSingleton(WebView webView) throws RuntimeException {
        return m46851a(webView.getCurrentViewCoreType());
    }
}
