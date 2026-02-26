package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.core.s */
/* loaded from: classes.dex */
public final class C1777s extends AbstractC1780v {

    /* renamed from: b */
    public final Throwable f6602b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1777s(Throwable readException, int i11) {
        super(i11, null);
        Intrinsics.checkNotNullParameter(readException, "readException");
        this.f6602b = readException;
    }

    /* renamed from: b */
    public final Throwable m8037b() {
        return this.f6602b;
    }
}
