package com.twitter.sdk.android.core;

import a60.AbstractC0127b;
import a60.AbstractC0130e;
import a60.C0126a;
import android.content.Context;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* renamed from: com.twitter.sdk.android.core.p */
/* loaded from: classes5.dex */
public class C13051p {

    /* renamed from: g */
    public static final InterfaceC13019f f38690g = new C13015b();

    /* renamed from: h */
    public static volatile C13051p f38691h;

    /* renamed from: a */
    public final Context f38692a;

    /* renamed from: b */
    public final ExecutorService f38693b;

    /* renamed from: c */
    public final TwitterAuthConfig f38694c;

    /* renamed from: d */
    public final C0126a f38695d;

    /* renamed from: e */
    public final InterfaceC13019f f38696e;

    /* renamed from: f */
    public final boolean f38697f;

    public C13051p(C13053r c13053r) {
        Context context = c13053r.f38700a;
        this.f38692a = context;
        this.f38695d = new C0126a(context);
        TwitterAuthConfig twitterAuthConfig = c13053r.f38702c;
        if (twitterAuthConfig == null) {
            this.f38694c = new TwitterAuthConfig(AbstractC0127b.m456c(context, "com.twitter.sdk.android.CONSUMER_KEY", ""), AbstractC0127b.m456c(context, "com.twitter.sdk.android.CONSUMER_SECRET", ""));
        } else {
            this.f38694c = twitterAuthConfig;
        }
        ExecutorService executorService = c13053r.f38703d;
        if (executorService == null) {
            this.f38693b = AbstractC0130e.m462e("twitter-worker");
        } else {
            this.f38693b = executorService;
        }
        InterfaceC13019f interfaceC13019f = c13053r.f38701b;
        if (interfaceC13019f == null) {
            this.f38696e = f38690g;
        } else {
            this.f38696e = interfaceC13019f;
        }
        Boolean bool = c13053r.f38704e;
        if (bool == null) {
            this.f38697f = false;
        } else {
            this.f38697f = bool.booleanValue();
        }
    }

    /* renamed from: a */
    public static void m46773a() {
        if (f38691h == null) {
            throw new IllegalStateException("Must initialize Twitter before using getInstance()");
        }
    }

    /* renamed from: b */
    public static synchronized C13051p m46774b(C13053r c13053r) {
        if (f38691h != null) {
            return f38691h;
        }
        f38691h = new C13051p(c13053r);
        return f38691h;
    }

    /* renamed from: f */
    public static C13051p m46775f() {
        m46773a();
        return f38691h;
    }

    /* renamed from: g */
    public static InterfaceC13019f m46776g() {
        return f38691h == null ? f38690g : f38691h.f38696e;
    }

    /* renamed from: i */
    public static void m46777i(C13053r c13053r) {
        m46774b(c13053r);
    }

    /* renamed from: j */
    public static boolean m46778j() {
        if (f38691h == null) {
            return false;
        }
        return f38691h.f38697f;
    }

    /* renamed from: c */
    public C0126a m46779c() {
        return this.f38695d;
    }

    /* renamed from: d */
    public Context m46780d(String str) {
        return new C13054s(this.f38692a, str, ".TwitterKit" + File.separator + str);
    }

    /* renamed from: e */
    public ExecutorService m46781e() {
        return this.f38693b;
    }

    /* renamed from: h */
    public TwitterAuthConfig m46782h() {
        return this.f38694c;
    }
}
