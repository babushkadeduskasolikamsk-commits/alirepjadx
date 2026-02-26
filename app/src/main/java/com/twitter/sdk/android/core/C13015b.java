package com.twitter.sdk.android.core;

import android.util.Log;

/* renamed from: com.twitter.sdk.android.core.b */
/* loaded from: classes5.dex */
public class C13015b implements InterfaceC13019f {

    /* renamed from: a */
    public int f38594a = 4;

    /* renamed from: a */
    public void m46664a(String str, String str2, Throwable th2) {
        m46665b(str, 3);
    }

    /* renamed from: b */
    public boolean m46665b(String str, int i11) {
        return this.f38594a <= i11;
    }

    /* renamed from: c */
    public void m46666c(String str, String str2, Throwable th2) {
        m46665b(str, 5);
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13019f
    /* renamed from: d */
    public void mo46667d(String str, String str2) {
        m46664a(str, str2, null);
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13019f
    /* renamed from: e */
    public void mo46669e(String str, String str2, Throwable th2) {
        if (m46665b(str, 6)) {
            Log.e(str, str2, th2);
        }
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13019f
    /* renamed from: w */
    public void mo46670w(String str, String str2) {
        m46666c(str, str2, null);
    }

    @Override // com.twitter.sdk.android.core.InterfaceC13019f
    /* renamed from: e */
    public void mo46668e(String str, String str2) {
        mo46669e(str, str2, null);
    }
}
