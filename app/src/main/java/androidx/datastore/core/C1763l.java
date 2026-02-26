package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.core.l */
/* loaded from: classes.dex */
public final class C1763l extends AbstractC1780v {

    /* renamed from: b */
    public final Throwable f6575b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1763l(Throwable finalException) {
        super(Integer.MAX_VALUE, null);
        Intrinsics.checkNotNullParameter(finalException, "finalException");
        this.f6575b = finalException;
    }

    /* renamed from: b */
    public final Throwable m8007b() {
        return this.f6575b;
    }
}
