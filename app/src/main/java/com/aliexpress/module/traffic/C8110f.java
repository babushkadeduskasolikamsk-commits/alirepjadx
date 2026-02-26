package com.aliexpress.module.traffic;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.aliexpress.service.app.AbstractC8160a;
import er.InterfaceC14288a;
import er.InterfaceC14289b;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* renamed from: com.aliexpress.module.traffic.f */
/* loaded from: classes.dex */
public class C8110f implements InterfaceC8112h {

    /* renamed from: b */
    public static volatile C8110f f24961b;

    /* renamed from: c */
    public static final Handler f24962c = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public Context f24963a;

    /* renamed from: com.aliexpress.module.traffic.f$a */
    /* loaded from: classes4.dex */
    public class a implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC14288a f24964a;

        /* renamed from: com.aliexpress.module.traffic.f$a$a, reason: collision with other inner class name */
        public class RunnableC23679a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f24966a;

            public RunnableC23679a(String str) {
                this.f24966a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC14288a interfaceC14288a = a.this.f24964a;
                if (interfaceC14288a != null) {
                    interfaceC14288a.onResult(this.f24966a);
                }
            }
        }

        public a(InterfaceC14288a interfaceC14288a) {
            this.f24964a = interfaceC14288a;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            C8110f.f24962c.post(new RunnableC23679a(C8110f.this.m30477f().mo30474a()));
            return null;
        }
    }

    /* renamed from: com.aliexpress.module.traffic.f$b */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC14288a f24968a;

        /* renamed from: b */
        public final /* synthetic */ String f24969b;

        public b(InterfaceC14288a interfaceC14288a, String str) {
            this.f24968a = interfaceC14288a;
            this.f24969b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC14288a interfaceC14288a = this.f24968a;
            if (interfaceC14288a != null) {
                interfaceC14288a.onResult(this.f24969b);
            }
        }
    }

    /* renamed from: com.aliexpress.module.traffic.f$c */
    /* loaded from: classes4.dex */
    public class c implements AbstractC20524f.a {

        /* renamed from: com.aliexpress.module.traffic.f$c$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ boolean f24972a;

            public a(boolean z11) {
                this.f24972a = z11;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.getClass();
            }
        }

        public c(InterfaceC14289b interfaceC14289b) {
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            C8110f.f24962c.post(new a(C8110f.this.m30477f().mo30475b()));
            return null;
        }
    }

    /* renamed from: com.aliexpress.module.traffic.f$d */
    /* loaded from: classes4.dex */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f24974a;

        public d(InterfaceC14289b interfaceC14289b, boolean z11) {
            this.f24974a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public C8110f(Context context) {
        this.f24963a = context.getApplicationContext();
    }

    /* renamed from: g */
    public static C8110f m30472g() {
        return m30473h(AbstractC8160a.m30717b());
    }

    /* renamed from: h */
    public static C8110f m30473h(Context context) {
        if (f24961b == null) {
            synchronized (C8110f.class) {
                try {
                    if (f24961b == null) {
                        if (context == null && (context = AbstractC8160a.m30717b()) == null) {
                            throw new Error("context can not be null");
                        }
                        f24961b = new C8110f(context);
                    }
                } finally {
                }
            }
        }
        return f24961b;
    }

    @Override // com.aliexpress.module.traffic.InterfaceC8112h
    /* renamed from: a */
    public String mo30474a() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return m30477f().mo30474a();
        }
        throw new Error("you can not invoke this method on main thread,may be you can invoke getAdid(OnGetAdidCallback callback) instead or invoke it on a non main thread");
    }

    @Override // com.aliexpress.module.traffic.InterfaceC8112h
    /* renamed from: b */
    public boolean mo30475b() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return m30477f().mo30475b();
        }
        throw new Error("you can not invoke this method on main thread,may be you can invoke isLimitAdTrackingEnabled(OnIsLimitAdTrackingEnabledCallback callback) instead or invoke it on a non main thread");
    }

    /* renamed from: e */
    public void m30476e(InterfaceC14288a interfaceC14288a) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            AbstractC20523e.m65574b().m65568c(new a(interfaceC14288a));
        } else {
            f24962c.post(new b(interfaceC14288a, m30477f().mo30474a()));
        }
    }

    /* renamed from: f */
    public final InterfaceC8112h m30477f() {
        return RunnableC8111g.m30480f(this.f24963a);
    }

    /* renamed from: i */
    public void m30478i(InterfaceC14289b interfaceC14289b) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            AbstractC20523e.m65574b().m65568c(new c(interfaceC14289b));
        } else {
            f24962c.post(new d(interfaceC14289b, m30477f().mo30475b()));
        }
    }
}
