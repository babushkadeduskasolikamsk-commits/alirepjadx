package com.yandex.authsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.authsdk.internal.f */
/* loaded from: classes5.dex */
public final class C13393f {

    /* renamed from: b */
    public static final a f40086b = new a(null);

    /* renamed from: a */
    public final SharedPreferences f40087a;

    /* renamed from: com.yandex.authsdk.internal.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C13393f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f40087a = context.getSharedPreferences("authsdk", 0);
    }

    /* renamed from: a */
    public final String m47848a() {
        return this.f40087a.getString("state_value", null);
    }

    /* renamed from: b */
    public final void m47849b(String stateValue) {
        Intrinsics.checkNotNullParameter(stateValue, "stateValue");
        this.f40087a.edit().putString("state_value", stateValue).apply();
    }
}
