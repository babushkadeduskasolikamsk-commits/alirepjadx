package ru.mail.auth.sdk;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: ru.mail.auth.sdk.d */
/* loaded from: classes6.dex */
public class C21026d {

    /* renamed from: a */
    public int f62371a;

    /* renamed from: b */
    public String f62372b;

    public C21026d(int i11, String str) {
        this.f62371a = i11;
        this.f62372b = str;
    }

    /* renamed from: a */
    public static C21026d m67370a(C21025c c21025c, Uri uri) {
        if (uri == null) {
            return new C21026d(0, null);
        }
        String queryParameter = uri.getQueryParameter("code");
        if (queryParameter != null && TextUtils.equals(c21025c.m67368h(), uri.getQueryParameter("state"))) {
            return new C21026d(-1, queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("error");
        return queryParameter2 != null ? TextUtils.equals(queryParameter2, "access_denied") ? new C21026d(2, null) : new C21026d(1, queryParameter2) : new C21026d(1, null);
    }

    /* renamed from: b */
    public String m67371b() {
        return this.f62372b;
    }

    /* renamed from: c */
    public int m67372c() {
        return this.f62371a;
    }
}
