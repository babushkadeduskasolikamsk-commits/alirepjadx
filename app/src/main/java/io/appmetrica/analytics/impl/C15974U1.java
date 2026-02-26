package io.appmetrica.analytics.impl;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.appmetrica.analytics.impl.U1 */
/* loaded from: classes6.dex */
public final class C15974U1 implements Thread.UncaughtExceptionHandler {

    /* renamed from: f */
    public static final AtomicBoolean f46915f = new AtomicBoolean();

    /* renamed from: a */
    public final List f46916a;

    /* renamed from: b */
    public final Thread.UncaughtExceptionHandler f46917b;

    /* renamed from: c */
    public final C15557Cm f46918c;

    /* renamed from: d */
    public final InterfaceC16059Xe f46919d;

    /* renamed from: e */
    public final C16549r6 f46920e;

    public C15974U1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, ArrayList arrayList, C15936Sb c15936Sb, C16549r6 c16549r6, C15557Cm c15557Cm) {
        this.f46916a = arrayList;
        this.f46917b = uncaughtExceptionHandler;
        this.f46919d = c15936Sb;
        this.f46920e = c16549r6;
        this.f46918c = c15557Cm;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        StackTraceElement[] stackTrace;
        try {
            f46915f.set(true);
            C16715xm c16715xmApply = this.f46920e.apply(thread);
            C15557Cm c15557Cm = this.f46918c;
            Thread threadM55621a = ((C16765zm) c15557Cm.f45974a).m55621a();
            ArrayList arrayListM53722a = c15557Cm.m53722a(threadM55621a, thread);
            if (thread != threadM55621a) {
                try {
                    stackTrace = threadM55621a.getStackTrace();
                } catch (SecurityException unused) {
                    stackTrace = null;
                }
                arrayListM53722a.add(0, (C16715xm) c15557Cm.f45975b.apply(threadM55621a, stackTrace));
            }
            C16020W c16020w = new C16020W(c16715xmApply, arrayListM53722a, ((C15936Sb) this.f46919d).m54231c());
            Iterator it = this.f46916a.iterator();
            while (it.hasNext()) {
                ((AbstractC16424m6) ((InterfaceC16728ya) it.next())).m55100a(th2, c16020w);
            }
        } finally {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f46917b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th2);
            }
        }
    }
}
