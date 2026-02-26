package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.sm */
/* loaded from: classes6.dex */
public class C16590sm implements InterfaceC15529Bj {

    /* renamed from: a */
    public final InterfaceC16703xa f48589a;

    /* renamed from: b */
    public final Object f48590b = new Object();

    /* renamed from: c */
    public boolean f48591c = false;

    /* renamed from: d */
    public final InterfaceC15969Tk f48592d;

    public C16590sm(@NonNull InterfaceC16703xa interfaceC16703xa, @NonNull InterfaceC15969Tk interfaceC15969Tk) {
        this.f48589a = interfaceC16703xa;
        this.f48592d = interfaceC15969Tk;
    }

    /* renamed from: a */
    public void mo54294a() {
    }

    /* renamed from: b */
    public final void m55402b() {
        synchronized (this.f48590b) {
            try {
                if (!this.f48591c) {
                    m55405e();
                    mo54294a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public final InterfaceC16703xa m55403c() {
        return this.f48589a;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: d */
    public final InterfaceC15969Tk m55404d() {
        return this.f48592d;
    }

    /* renamed from: e */
    public final void m55405e() {
        synchronized (this.f48590b) {
            try {
                if (!this.f48591c) {
                    mo54295f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void mo54295f() {
        this.f48592d.mo54299a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final void onCreate() {
        synchronized (this.f48590b) {
            try {
                if (this.f48591c) {
                    this.f48591c = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final void onDestroy() {
        synchronized (this.f48590b) {
            try {
                if (!this.f48591c) {
                    mo54294a();
                    this.f48591c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
