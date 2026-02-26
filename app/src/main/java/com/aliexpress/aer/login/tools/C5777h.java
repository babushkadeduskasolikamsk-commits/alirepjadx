package com.aliexpress.aer.login.tools;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Log;
import hh0.InterfaceC15132b;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.controls.VerificationController;

/* renamed from: com.aliexpress.aer.login.tools.h */
/* loaded from: classes4.dex */
public final class C5777h extends VerificationController {

    /* renamed from: s */
    public static final a f19829s = new a(null);

    /* renamed from: t */
    public static final long f19830t = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: u */
    public static final String[] f19831u;

    /* renamed from: r */
    public final Lazy f19832r;

    /* renamed from: com.aliexpress.aer.login.tools.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.tools.h$b */
    public static final class b implements InterfaceC15132b {
        @Override // hh0.InterfaceC15132b
        /* renamed from: a */
        public void mo23289a(String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // hh0.InterfaceC15132b
        /* renamed from: b */
        public void mo23290b(String tag, String message, Throwable exception) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(exception, "exception");
        }

        @Override // hh0.InterfaceC15132b
        /* renamed from: d */
        public void mo23291d(String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // hh0.InterfaceC15132b
        /* renamed from: e */
        public void mo23293e(String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Log.e(tag, message);
        }

        @Override // hh0.InterfaceC15132b
        /* renamed from: d */
        public void mo23292d(String tag, String message, Throwable exception) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(exception, "exception");
        }

        @Override // hh0.InterfaceC15132b
        /* renamed from: e */
        public void mo23294e(String tag, String message, Throwable exception) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(exception, "exception");
            Log.e(tag, message, exception);
        }
    }

    static {
        f19831u = Build.VERSION.SDK_INT >= 26 ? new String[]{"android.permission.READ_CALL_LOG", "android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS"} : new String[]{"android.permission.READ_CALL_LOG", "android.permission.READ_PHONE_STATE"};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5777h(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f19832r = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.tools.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5777h.m23279M0(context);
            }
        });
    }

    /* renamed from: M0 */
    public static final SharedPreferences m23279M0(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    /* renamed from: K0 */
    public final SharedPreferences m23280K0() {
        Object value = this.f19832r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* renamed from: L0 */
    public Void m23281L0() {
        return null;
    }

    @Override // ru.mail.libverify.controls.VerificationController
    /* renamed from: P */
    public String[] mo23282P() {
        if (Build.VERSION.SDK_INT >= 23) {
            return f19831u;
        }
        return null;
    }

    @Override // mf0.InterfaceC19151l0
    /* renamed from: a */
    public boolean mo23283a() {
        return true;
    }

    @Override // mf0.InterfaceC19151l0
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Map mo23284b() {
        return (Map) m23281L0();
    }

    @Override // mf0.InterfaceC19151l0
    /* renamed from: c */
    public InterfaceC15132b mo23285c() {
        return new b();
    }

    @Override // mf0.InterfaceC19151l0
    /* renamed from: d */
    public SharedPreferences mo23286d() {
        return m23280K0();
    }

    @Override // mf0.InterfaceC19151l0
    /* renamed from: e */
    public int mo23287e() {
        return 6;
    }

    @Override // mf0.InterfaceC19151l0
    /* renamed from: f */
    public String mo23288f() {
        return "aliexpress_registration";
    }
}
