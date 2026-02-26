package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* renamed from: kotlinx.coroutines.i */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC18384i {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m58949a(kotlin.coroutines.CoroutineContext r4, kotlin.jvm.functions.Function2 r5) {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            kotlin.coroutines.ContinuationInterceptor$Key r1 = kotlin.coroutines.ContinuationInterceptor.INSTANCE
            kotlin.coroutines.CoroutineContext$Element r1 = r4.get(r1)
            kotlin.coroutines.ContinuationInterceptor r1 = (kotlin.coroutines.ContinuationInterceptor) r1
            if (r1 != 0) goto L1f
            kotlinx.coroutines.q2 r1 = kotlinx.coroutines.C18462q2.f53679a
            kotlinx.coroutines.f1 r1 = r1.m59208b()
            kotlinx.coroutines.p1 r2 = kotlinx.coroutines.C18457p1.f53675a
            kotlin.coroutines.CoroutineContext r4 = r4.plus(r1)
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.AbstractC18377g0.m58914k(r2, r4)
            goto L42
        L1f:
            boolean r2 = r1 instanceof kotlinx.coroutines.AbstractC18235f1
            r3 = 0
            if (r2 == 0) goto L27
            kotlinx.coroutines.f1 r1 = (kotlinx.coroutines.AbstractC18235f1) r1
            goto L28
        L27:
            r1 = r3
        L28:
            if (r1 == 0) goto L36
            boolean r2 = r1.m58627k1()
            if (r2 == 0) goto L31
            r3 = r1
        L31:
            if (r3 != 0) goto L34
            goto L36
        L34:
            r1 = r3
            goto L3c
        L36:
            kotlinx.coroutines.q2 r1 = kotlinx.coroutines.C18462q2.f53679a
            kotlinx.coroutines.f1 r1 = r1.m59207a()
        L3c:
            kotlinx.coroutines.p1 r2 = kotlinx.coroutines.C18457p1.f53675a
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.AbstractC18377g0.m58914k(r2, r4)
        L42:
            kotlinx.coroutines.f r2 = new kotlinx.coroutines.f
            r2.<init>(r4, r0, r1)
            kotlinx.coroutines.CoroutineStart r4 = kotlinx.coroutines.CoroutineStart.DEFAULT
            r2.m58315d1(r4, r2, r5)
            java.lang.Object r4 = r2.m58616e1()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.AbstractC18384i.m58949a(kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2):java.lang.Object");
    }

    /* renamed from: b */
    public static /* synthetic */ Object m58950b(CoroutineContext coroutineContext, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return AbstractC18380h.m58944e(coroutineContext, function2);
    }
}
