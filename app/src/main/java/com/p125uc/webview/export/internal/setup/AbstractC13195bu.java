package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.utility.C13262n;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bu */
/* loaded from: classes5.dex */
public abstract class AbstractC13195bu {

    /* renamed from: g */
    static final Object f39294g = new Object();

    /* renamed from: e */
    protected C13194bt f39295e;

    /* renamed from: f */
    protected UCSubSetupTask f39296f;

    /* renamed from: h */
    HashSet<C13152ae.b> f39297h = new HashSet<>();

    public AbstractC13195bu(UCSubSetupTask uCSubSetupTask, C13194bt c13194bt) {
        this.f39295e = c13194bt;
        this.f39296f = uCSubSetupTask;
    }

    /* renamed from: d */
    public static int m47077d() {
        return C13152ae.d.f39132b;
    }

    /* renamed from: a */
    public boolean mo47068a() {
        return false;
    }

    /* renamed from: b */
    public void mo47069b() {
    }

    /* renamed from: c */
    public final void m47079c() {
        C13233b.m47169a(298);
        C13262n.m47367a();
        if (mo47068a()) {
            return;
        }
        mo47069b();
    }

    /* renamed from: e */
    public final void m47080e() {
        synchronized (f39294g) {
            try {
                if (this.f39297h.isEmpty()) {
                    return;
                }
                Iterator<C13152ae.b> it = this.f39297h.iterator();
                while (it.hasNext()) {
                    C13152ae.m47002a().m47006a(it.next());
                }
                this.f39297h.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final void m47078a(int i11, C13152ae.b bVar, Callable<?> callable, ValueCallback<Object> valueCallback) {
        if (C13152ae.m47002a().m47005a(i11, bVar, callable, valueCallback) == null || i11 == C13152ae.d.f39132b) {
            return;
        }
        synchronized (f39294g) {
            this.f39297h.add(bVar);
        }
    }
}
