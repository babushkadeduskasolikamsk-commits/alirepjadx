package p414mb;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: mb.d */
/* loaded from: classes.dex */
public final class C19084d {

    /* renamed from: a */
    public static final C19084d f55563a = new C19084d();

    /* renamed from: b */
    public static InterfaceC19082b f55564b;

    /* renamed from: a */
    public static final String m61182a(String key) {
        String value;
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC19082b interfaceC19082b = f55564b;
        return (interfaceC19082b == null || (value = interfaceC19082b.getValue(key)) == null) ? "" : value;
    }

    /* renamed from: b */
    public static final void m61183b(InterfaceC19082b environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        f55564b = environment;
    }
}
