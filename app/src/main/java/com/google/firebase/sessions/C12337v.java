package com.google.firebase.sessions;

import android.util.Base64;
import kotlin.text.StringsKt;

/* renamed from: com.google.firebase.sessions.v */
/* loaded from: classes5.dex */
public final class C12337v {

    /* renamed from: a */
    public static final C12337v f37094a = new C12337v();

    /* renamed from: b */
    public static final String f37095b;

    /* renamed from: c */
    public static final String f37096c;

    /* renamed from: d */
    public static final String f37097d;

    static {
        String strEncodeToString = Base64.encodeToString(StringsKt.encodeToByteArray(C12336u.f37093a.m44553e()), 10);
        f37095b = strEncodeToString;
        f37096c = "firebase_session_" + strEncodeToString + "_data";
        f37097d = "firebase_session_" + strEncodeToString + "_settings";
    }

    /* renamed from: a */
    public final String m44554a() {
        return f37096c;
    }

    /* renamed from: b */
    public final String m44555b() {
        return f37097d;
    }
}
