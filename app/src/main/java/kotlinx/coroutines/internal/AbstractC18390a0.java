package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.internal.a0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18390a0 {
    /* renamed from: a */
    public static Object m58975a(Object obj) {
        return obj;
    }

    /* renamed from: b */
    public static final AbstractC18430z m58976b(Object obj) {
        if (obj == AbstractC18391b.f53594a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (AbstractC18430z) obj;
    }

    /* renamed from: c */
    public static final boolean m58977c(Object obj) {
        return obj == AbstractC18391b.f53594a;
    }
}
