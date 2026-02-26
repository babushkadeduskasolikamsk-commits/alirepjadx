package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import i10.InterfaceC15264g;
import java.util.concurrent.atomic.AtomicReference;
import p478oz.InterfaceC19991a;

/* renamed from: com.my.tracker.obfuscated.b */
/* loaded from: classes5.dex */
public final class C12640b {

    /* renamed from: a */
    final AtomicReference<String> f37885a = new AtomicReference<>();

    /* renamed from: b */
    final AtomicReference<Integer> f37886b = new AtomicReference<>(-1);

    /* renamed from: c */
    boolean f37887c = false;

    /* renamed from: com.my.tracker.obfuscated.b$a */
    public static final class a {

        /* renamed from: a */
        public static final boolean f37888a;

        static {
            boolean z11 = false;
            try {
                if (AppSet.class.equals(AppSet.class) && InterfaceC19991a.class.equals(InterfaceC19991a.class)) {
                    if (AppSetIdInfo.class.equals(AppSetIdInfo.class)) {
                        z11 = true;
                    }
                }
            } catch (Throwable th2) {
                C12728v0.m46440a("AppSetIdProvider: error occurred while working with App Set library classes", th2);
            }
            f37888a = z11;
        }
    }

    /* renamed from: b */
    public void m45920b(Context context) {
        final C12688l0 c12688l0M46097a = C12688l0.m46097a(context);
        this.f37885a.set(c12688l0M46097a.m46108c());
        if (!a.f37888a) {
            C12728v0.m46439a("AppSetIdProvider: app set library is not available");
            return;
        }
        try {
            AppSet.m33832a(context).mo34355g().mo37724h(C12650d.f37949c, new InterfaceC15264g() { // from class: com.my.tracker.obfuscated.d1
                @Override // i10.InterfaceC15264g
                public final void onSuccess(Object obj) {
                    this.f37955a.m45916a(c12688l0M46097a, (AppSetIdInfo) obj);
                }
            });
        } catch (Throwable th2) {
            C12728v0.m46440a("AppSetIdProvider: error occurred while trying to access app set id info", th2);
        }
        m45917a();
    }

    /* renamed from: c */
    public void m45921c(Context context) {
    }

    /* renamed from: a */
    public void m45917a() {
        String str;
        try {
            String str2 = this.f37885a.get();
            if (TextUtils.isEmpty(str2)) {
                synchronized (this.f37885a) {
                    this.f37885a.wait(300L);
                }
                str = "AppSetIdProvider: timeout for collecting id has exceeded";
            } else {
                str = "AppSetIdProvider: app set id has been collected, value: " + str2;
            }
            C12728v0.m46439a(str);
        } catch (Throwable th2) {
            C12728v0.m46440a("AppSetIdProvider: attempt to block thread retrieving app set id finished unsuccessfully", th2);
        }
    }

    /* renamed from: a */
    public void m45918a(Context context) {
        if (this.f37887c) {
            return;
        }
        m45920b(context);
        this.f37887c = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m45916a(C12688l0 c12688l0, AppSetIdInfo appSetIdInfo) {
        int iM33834b = appSetIdInfo.m33834b();
        if (iM33834b != this.f37886b.getAndSet(Integer.valueOf(iM33834b)).intValue()) {
            c12688l0.m46099a(iM33834b);
        }
        String strM33833a = appSetIdInfo.m33833a();
        if (!strM33833a.equals(this.f37885a.getAndSet(strM33833a))) {
            c12688l0.m46116f(strM33833a);
            C12728v0.m46439a("AppSetIdProvider: new id value has been received: " + strM33833a);
        }
        synchronized (this.f37885a) {
            this.f37885a.notify();
        }
    }

    /* renamed from: a */
    public void m45919a(C12696n0 c12696n0, Context context) {
        StringBuilder sb2;
        String str;
        if (TextUtils.isEmpty(this.f37885a.get()) || this.f37886b.get().intValue() == -1) {
            sb2 = new StringBuilder();
            sb2.append("AppSetIdProvider: App Set ID ");
            sb2.append(this.f37885a.get());
            sb2.append(" and Scope ");
            sb2.append(this.f37886b.get());
            str = " were not sent due to its values";
        } else {
            c12696n0.m46261a(this.f37885a.get(), this.f37886b.get().intValue());
            sb2 = new StringBuilder();
            sb2.append("AppSetIdProvider: App Set ID ");
            sb2.append(this.f37885a.get());
            sb2.append(" and Scope ");
            sb2.append(this.f37886b.get());
            str = " set to proto builder successfully";
        }
        sb2.append(str);
        C12728v0.m46439a(sb2.toString());
    }
}
