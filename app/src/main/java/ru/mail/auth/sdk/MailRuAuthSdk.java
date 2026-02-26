package ru.mail.auth.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes6.dex */
public class MailRuAuthSdk {

    /* renamed from: e */
    public static volatile MailRuAuthSdk f62357e;

    /* renamed from: a */
    public OAuthParams f62358a;

    /* renamed from: b */
    public int f62359b = 4000;

    /* renamed from: c */
    public final Context f62360c;

    /* renamed from: d */
    public volatile boolean f62361d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Status {
    }

    public MailRuAuthSdk(Context context) {
        this.f62360c = context;
    }

    /* renamed from: b */
    public static MailRuAuthSdk m67335b() {
        if (f62357e != null) {
            return f62357e;
        }
        throw new IllegalStateException("You must call initialize() first");
    }

    /* renamed from: g */
    public static void m67336g(Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("This method should be called from main thread");
        }
        if (f62357e == null) {
            f62357e = new MailRuAuthSdk(context.getApplicationContext());
        }
    }

    /* renamed from: a */
    public Context m67337a() {
        return this.f62360c;
    }

    /* renamed from: c */
    public int m67338c() {
        return RequestCodeOffset.LOGIN.toRequestCode();
    }

    /* renamed from: d */
    public synchronized OAuthParams m67339d() {
        try {
            if (this.f62358a == null) {
                this.f62358a = new OAuthParams(this.f62360c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f62358a;
    }

    /* renamed from: e */
    public int m67340e() {
        return this.f62359b;
    }

    /* renamed from: f */
    public boolean m67341f(int i11, int i12, Intent intent, InterfaceC21024b interfaceC21024b) {
        if (i11 != m67338c()) {
            return false;
        }
        String stringExtra = intent != null ? intent.getStringExtra("ru.mail.auth.mailru-auth-android.EXTRA_RESULT") : "";
        String stringExtra2 = intent != null ? intent.getStringExtra("ru.mail.auth.mailru-auth-android.EXTRA_RESULT_CODE_VERIFIER") : null;
        if (i12 == -1) {
            interfaceC21024b.onResult(new C21023a(stringExtra, stringExtra2));
            return true;
        }
        interfaceC21024b.mo18867a(AuthError.fromCode(i12));
        return true;
    }

    /* renamed from: h */
    public boolean m67342h() {
        return this.f62361d;
    }

    /* renamed from: i */
    public void m67343i(Activity activity) {
        MailRuSdkServiceActivity.m67345j2(activity, RequestCodeOffset.LOGIN);
    }
}
