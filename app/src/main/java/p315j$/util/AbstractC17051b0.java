package p315j$.util;

import java.security.AccessController;

/* renamed from: j$.util.b0 */
/* loaded from: classes2.dex */
public abstract class AbstractC17051b0 {

    /* renamed from: a */
    public static final boolean f49772a = ((Boolean) AccessController.doPrivileged(new C17049a0(0))).booleanValue();

    /* renamed from: a */
    public static void m56284a(Class cls, String str) {
        throw new UnsupportedOperationException(cls + " tripwire tripped but logging not supported: " + str);
    }
}
