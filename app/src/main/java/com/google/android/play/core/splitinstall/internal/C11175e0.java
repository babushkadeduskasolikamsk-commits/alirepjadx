package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* renamed from: com.google.android.play.core.splitinstall.internal.e0 */
/* loaded from: classes.dex */
public final class C11175e0 implements InterfaceC11184j {
    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: a */
    public final boolean mo40451a(ClassLoader classLoader, File file, File file2, boolean z11) {
        return C11198q.m40495e(classLoader, file, file2, z11, new C11202s(), "path", new C11173d0());
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: b */
    public final void mo40452b(ClassLoader classLoader, Set set) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C11168b0.m40449c(classLoader, set);
    }
}
