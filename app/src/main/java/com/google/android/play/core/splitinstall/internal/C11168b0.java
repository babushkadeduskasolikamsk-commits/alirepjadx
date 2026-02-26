package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* renamed from: com.google.android.play.core.splitinstall.internal.b0 */
/* loaded from: classes5.dex */
public final class C11168b0 implements InterfaceC11184j {
    /* renamed from: c */
    public static void m40449c(ClassLoader classLoader, Set set) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C11208v.m40515c(classLoader, set, new C11216z());
    }

    /* renamed from: d */
    public static boolean m40450d(ClassLoader classLoader, File file, File file2, boolean z11) {
        return C11198q.m40495e(classLoader, file, file2, z11, new C11202s(), "path", new C11165a0());
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: a */
    public final boolean mo40451a(ClassLoader classLoader, File file, File file2, boolean z11) {
        return m40450d(classLoader, file, file2, z11);
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: b */
    public final void mo40452b(ClassLoader classLoader, Set set) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m40449c(classLoader, set);
    }
}
