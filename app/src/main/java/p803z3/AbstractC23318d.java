package p803z3;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18458p2;

/* renamed from: z3.d */
/* loaded from: classes3.dex */
public abstract class AbstractC23318d {
    /* renamed from: a */
    public static final CoroutineContext.Element m73776a(ThreadLocal threadLocal, Object obj) {
        Intrinsics.checkNotNullParameter(threadLocal, "<this>");
        return AbstractC18458p2.m59197a(threadLocal, obj);
    }

    /* renamed from: b */
    public static final long m73777b() {
        return Thread.currentThread().getId();
    }
}
