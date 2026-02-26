package com.google.firebase.perf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import c50.C3613k;
import com.google.firebase.C12096f;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.C12201d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import k40.InterfaceC17676b;
import l40.InterfaceC18858g;
import p315j$.util.concurrent.ConcurrentHashMap;
import w40.AbstractC22674b;
import w40.C22673a;

/* loaded from: classes.dex */
public class FirebasePerformance {

    /* renamed from: i */
    public static final C22673a f36600i = C22673a.m72213e();

    /* renamed from: a */
    public final Map f36601a = new ConcurrentHashMap();

    /* renamed from: b */
    public final C12159a f36602b;

    /* renamed from: c */
    public final C12201d f36603c;

    /* renamed from: d */
    public Boolean f36604d;

    /* renamed from: e */
    public final C12096f f36605e;

    /* renamed from: f */
    public final InterfaceC17676b f36606f;

    /* renamed from: g */
    public final InterfaceC18858g f36607g;

    /* renamed from: h */
    public final InterfaceC17676b f36608h;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface HttpMethod {
    }

    public FirebasePerformance(C12096f c12096f, InterfaceC17676b interfaceC17676b, InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b2, RemoteConfigManager remoteConfigManager, C12159a c12159a, SessionManager sessionManager) {
        this.f36604d = null;
        this.f36605e = c12096f;
        this.f36606f = interfaceC17676b;
        this.f36607g = interfaceC18858g;
        this.f36608h = interfaceC17676b2;
        if (c12096f == null) {
            this.f36604d = Boolean.FALSE;
            this.f36602b = c12159a;
            this.f36603c = new C12201d(new Bundle());
            return;
        }
        C3613k.m15724k().m15738r(c12096f, interfaceC18858g, interfaceC17676b2);
        Context contextM43498l = c12096f.m43498l();
        C12201d c12201dM43675a = m43675a(contextM43498l);
        this.f36603c = c12201dM43675a;
        remoteConfigManager.setFirebaseRemoteConfigProvider(interfaceC17676b);
        this.f36602b = c12159a;
        c12159a.m43705P(c12201dM43675a);
        c12159a.m43704O(contextM43498l);
        sessionManager.setApplicationContext(contextM43498l);
        this.f36604d = c12159a.m43714j();
        C22673a c22673a = f36600i;
        if (c22673a.m72220h() && m43679d()) {
            c22673a.m72218f(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", AbstractC22674b.m72225b(c12096f.m43500p().m43630e(), contextM43498l.getPackageName())));
        }
    }

    /* renamed from: a */
    public static C12201d m43675a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e11) {
            e11.getMessage();
            bundle = null;
        }
        return bundle != null ? new C12201d(bundle) : new C12201d();
    }

    /* renamed from: c */
    public static FirebasePerformance m43676c() {
        return (FirebasePerformance) C12096f.m43488m().m43497j(FirebasePerformance.class);
    }

    /* renamed from: f */
    public static Trace m43677f(String str) {
        Trace traceM43812c = Trace.m43812c(str);
        traceM43812c.start();
        return traceM43812c;
    }

    /* renamed from: b */
    public Map m43678b() {
        return new HashMap(this.f36601a);
    }

    /* renamed from: d */
    public boolean m43679d() {
        Boolean bool = this.f36604d;
        return bool != null ? bool.booleanValue() : C12096f.m43488m().m43503v();
    }

    /* renamed from: e */
    public Trace m43680e(String str) {
        return Trace.m43812c(str);
    }
}
