package r00;

import dalvik.system.PathClassLoader;

/* renamed from: r00.e */
/* loaded from: classes5.dex */
public final class C20583e extends PathClassLoader {
    public C20583e(String str, ClassLoader classLoader) {
        super(str, classLoader);
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z11) {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, z11);
    }
}
