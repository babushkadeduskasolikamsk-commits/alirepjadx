package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.InterfaceC12082i;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import t30.C21734g;
import t30.InterfaceC21728a;

/* renamed from: com.google.firebase.crashlytics.internal.common.c0 */
/* loaded from: classes.dex */
public class C11988c0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final a f36218a;

    /* renamed from: b */
    public final InterfaceC12082i f36219b;

    /* renamed from: c */
    public final Thread.UncaughtExceptionHandler f36220c;

    /* renamed from: d */
    public final InterfaceC21728a f36221d;

    /* renamed from: e */
    public final AtomicBoolean f36222e = new AtomicBoolean(false);

    /* renamed from: com.google.firebase.crashlytics.internal.common.c0$a */
    public interface a {
        /* renamed from: a */
        void mo43180a(InterfaceC12082i interfaceC12082i, Thread thread, Throwable th2);
    }

    public C11988c0(a aVar, InterfaceC12082i interfaceC12082i, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC21728a interfaceC21728a) {
        this.f36218a = aVar;
        this.f36219b = interfaceC12082i;
        this.f36220c = uncaughtExceptionHandler;
        this.f36221d = interfaceC21728a;
    }

    /* renamed from: a */
    public boolean m43178a() {
        return this.f36222e.get();
    }

    /* renamed from: b */
    public final boolean m43179b(Thread thread, Throwable th2) {
        if (thread == null) {
            C21734g.m69545f().m69549d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th2 == null) {
            C21734g.m69545f().m69549d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f36221d.mo69525b()) {
            return true;
        }
        C21734g.m69545f().m69547b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        this.f36222e.set(true);
        try {
            try {
                if (m43179b(thread, th2)) {
                    this.f36218a.mo43180a(this.f36219b, thread, th2);
                } else {
                    C21734g.m69545f().m69547b("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e11) {
                C21734g.m69545f().m69550e("An error occurred in the uncaught exception handler", e11);
                if (this.f36220c != null) {
                }
            }
            if (this.f36220c != null) {
                C21734g.m69545f().m69547b("Completed exception processing. Invoking default exception handler.");
                this.f36220c.uncaughtException(thread, th2);
            } else {
                C21734g.m69545f().m69547b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f36222e.set(false);
        } catch (Throwable th3) {
            if (this.f36220c != null) {
                C21734g.m69545f().m69547b("Completed exception processing. Invoking default exception handler.");
                this.f36220c.uncaughtException(thread, th2);
            } else {
                C21734g.m69545f().m69547b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f36222e.set(false);
            throw th3;
        }
    }
}
