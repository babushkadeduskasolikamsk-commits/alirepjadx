package p315j$.util;

import java.security.PrivilegedAction;

/* renamed from: j$.util.a0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17049a0 implements PrivilegedAction {

    /* renamed from: a */
    public final /* synthetic */ int f49771a;

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f49771a) {
            case 0:
                return Boolean.valueOf(Boolean.getBoolean("org.openjdk.java.util.stream.tripwire"));
            case 1:
                return Boolean.valueOf(Boolean.getBoolean("java.util.secureRandomSeed"));
            default:
                return Boolean.valueOf(Boolean.getBoolean("org.openjdk.java.util.stream.tripwire"));
        }
    }
}
