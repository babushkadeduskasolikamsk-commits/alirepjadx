package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.core.o */
/* loaded from: classes.dex */
public abstract class AbstractC1766o {
    /* renamed from: a */
    public static final InterfaceC1765n m8008a(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new SingleProcessCoordinator(filePath);
    }
}
