package androidx.datastore.core;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.core.p */
/* loaded from: classes3.dex */
public abstract class AbstractC1774p {
    /* renamed from: a */
    public static final InterfaceC1765n m8031a(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.canonicalFile.absolutePath");
        return AbstractC1766o.m8008a(absolutePath);
    }
}
