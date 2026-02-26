package androidx.room.coroutines;

import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3284c;

/* renamed from: androidx.room.coroutines.g */
/* loaded from: classes3.dex */
public abstract class AbstractC2660g {
    /* renamed from: a */
    public static final ConnectionPool m12818a(InterfaceC3284c driver, String fileName, int i11, int i12) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName, i11, i12);
    }

    /* renamed from: b */
    public static final ConnectionPool m12819b(InterfaceC3284c driver, String fileName) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new ConnectionPoolImpl(driver, fileName);
    }
}
