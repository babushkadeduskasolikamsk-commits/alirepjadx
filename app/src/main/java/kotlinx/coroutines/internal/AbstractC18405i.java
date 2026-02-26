package kotlinx.coroutines.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18235f1;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18462q2;
import kotlinx.coroutines.DispatchException;

/* renamed from: kotlinx.coroutines.internal.i */
/* loaded from: classes3.dex */
public abstract class AbstractC18405i {

    /* renamed from: a */
    public static final C18394c0 f53609a = new C18394c0("UNDEFINED");

    /* renamed from: b */
    public static final C18394c0 f53610b = new C18394c0("REUSABLE_CLAIMED");

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: all -> 0x0067, DONT_GENERATE, TryCatch #0 {all -> 0x0067, blocks: (B:11:0x003e, B:13:0x004c, B:15:0x0052, B:28:0x0091, B:18:0x0069, B:20:0x0079, B:25:0x0088, B:27:0x008e, B:33:0x009e, B:36:0x00a7, B:35:0x00a4, B:23:0x007f), top: B:45:0x003e, inners: #1 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m59029b(kotlin.coroutines.Continuation r6, java.lang.Object r7) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.internal.C18403h
            if (r0 == 0) goto Lb2
            kotlinx.coroutines.internal.h r6 = (kotlinx.coroutines.internal.C18403h) r6
            java.lang.Object r0 = kotlinx.coroutines.AbstractC18197c0.m58326b(r7)
            kotlinx.coroutines.i0 r1 = r6.f53605d
            kotlin.coroutines.CoroutineContext r2 = r6.getContext()
            boolean r1 = m59031d(r1, r2)
            r2 = 1
            if (r1 == 0) goto L26
            r6.f53607f = r0
            r6.f53786c = r2
            kotlinx.coroutines.i0 r7 = r6.f53605d
            kotlin.coroutines.CoroutineContext r0 = r6.getContext()
            m59030c(r7, r0, r6)
            goto Lac
        L26:
            kotlinx.coroutines.q2 r1 = kotlinx.coroutines.C18462q2.f53679a
            kotlinx.coroutines.f1 r1 = r1.m59208b()
            boolean r3 = r1.m58623W0()
            if (r3 == 0) goto L3b
            r6.f53607f = r0
            r6.f53786c = r2
            r1.m58620F0(r6)
            goto Lac
        L3b:
            r1.m58622Q0(r2)
            kotlin.coroutines.CoroutineContext r3 = r6.getContext()     // Catch: java.lang.Throwable -> L67
            kotlinx.coroutines.v1$b r4 = kotlinx.coroutines.InterfaceC18512v1.f53781m0     // Catch: java.lang.Throwable -> L67
            kotlin.coroutines.CoroutineContext$Element r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L67
            kotlinx.coroutines.v1 r3 = (kotlinx.coroutines.InterfaceC18512v1) r3     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L69
            boolean r4 = r3.isActive()     // Catch: java.lang.Throwable -> L67
            if (r4 != 0) goto L69
            java.util.concurrent.CancellationException r7 = r3.mo58269j()     // Catch: java.lang.Throwable -> L67
            r6.mo59168a(r0, r7)     // Catch: java.lang.Throwable -> L67
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = kotlin.Result.m74317constructorimpl(r7)     // Catch: java.lang.Throwable -> L67
            r6.resumeWith(r7)     // Catch: java.lang.Throwable -> L67
            goto L91
        L67:
            r7 = move-exception
            goto La8
        L69:
            kotlin.coroutines.Continuation r0 = r6.f53606e     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = r6.f53608g     // Catch: java.lang.Throwable -> L67
            kotlin.coroutines.CoroutineContext r4 = r0.getContext()     // Catch: java.lang.Throwable -> L67
            java.lang.Object r3 = kotlinx.coroutines.internal.AbstractC18408j0.m59044i(r4, r3)     // Catch: java.lang.Throwable -> L67
            kotlinx.coroutines.internal.c0 r5 = kotlinx.coroutines.internal.AbstractC18408j0.f53611a     // Catch: java.lang.Throwable -> L67
            if (r3 == r5) goto L7e
            kotlinx.coroutines.y2 r0 = kotlinx.coroutines.AbstractC18377g0.m58916m(r0, r4, r3)     // Catch: java.lang.Throwable -> L67
            goto L7f
        L7e:
            r0 = 0
        L7f:
            kotlin.coroutines.Continuation r5 = r6.f53606e     // Catch: java.lang.Throwable -> L9b
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> L9b
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L8e
            boolean r7 = r0.m59433f1()     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L91
        L8e:
            kotlinx.coroutines.internal.AbstractC18408j0.m59041f(r4, r3)     // Catch: java.lang.Throwable -> L67
        L91:
            boolean r7 = r1.m58626f1()     // Catch: java.lang.Throwable -> L67
            if (r7 != 0) goto L91
        L97:
            r1.m58628w0(r2)
            goto Lac
        L9b:
            r7 = move-exception
            if (r0 == 0) goto La4
            boolean r0 = r0.m59433f1()     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto La7
        La4:
            kotlinx.coroutines.internal.AbstractC18408j0.m59041f(r4, r3)     // Catch: java.lang.Throwable -> L67
        La7:
            throw r7     // Catch: java.lang.Throwable -> L67
        La8:
            r6.m59407f(r7)     // Catch: java.lang.Throwable -> Lad
            goto L97
        Lac:
            return
        Lad:
            r6 = move-exception
            r1.m58628w0(r2)
            throw r6
        Lb2:
            r6.resumeWith(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.AbstractC18405i.m59029b(kotlin.coroutines.Continuation, java.lang.Object):void");
    }

    /* renamed from: c */
    public static final void m59030c(AbstractC18385i0 abstractC18385i0, CoroutineContext coroutineContext, Runnable runnable) {
        try {
            abstractC18385i0.mo10332i0(coroutineContext, runnable);
        } catch (Throwable th2) {
            throw new DispatchException(th2, abstractC18385i0, coroutineContext);
        }
    }

    /* renamed from: d */
    public static final boolean m59031d(AbstractC18385i0 abstractC18385i0, CoroutineContext coroutineContext) throws DispatchException {
        try {
            return abstractC18385i0.mo10333r0(coroutineContext);
        } catch (Throwable th2) {
            throw new DispatchException(th2, abstractC18385i0, coroutineContext);
        }
    }

    /* renamed from: e */
    public static final boolean m59032e(C18403h c18403h) {
        Unit unit = Unit.INSTANCE;
        AbstractC18235f1 abstractC18235f1M59208b = C18462q2.f53679a.m59208b();
        if (abstractC18235f1M59208b.m58624Y0()) {
            return false;
        }
        if (abstractC18235f1M59208b.m58623W0()) {
            c18403h.f53607f = unit;
            c18403h.f53786c = 1;
            abstractC18235f1M59208b.m58620F0(c18403h);
            return true;
        }
        abstractC18235f1M59208b.m58622Q0(true);
        try {
            c18403h.run();
            do {
            } while (abstractC18235f1M59208b.m58626f1());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
