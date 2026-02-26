package androidx.room.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18384i;

/* loaded from: classes3.dex */
public abstract class RunBlockingUninterruptible_androidKt {
    /* renamed from: a */
    public static final Object m12814a(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Thread.interrupted();
        return AbstractC18384i.m58950b(null, new C2653x860047f8(block, null), 1, null);
    }
}
