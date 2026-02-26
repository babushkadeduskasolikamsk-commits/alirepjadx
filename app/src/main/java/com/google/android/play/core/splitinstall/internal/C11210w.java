package com.google.android.play.core.splitinstall.internal;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* renamed from: com.google.android.play.core.splitinstall.internal.w */
/* loaded from: classes5.dex */
public final class C11210w implements InterfaceC11184j {
    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: a */
    public final boolean mo40451a(ClassLoader classLoader, File file, File file2, boolean z11) {
        return C11208v.m40516d(classLoader, file, file2, z11, AddressConverterKt.EXTRA_ZIP_CODE);
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: b */
    public final void mo40452b(ClassLoader classLoader, Set set) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C11208v.m40515c(classLoader, set, new C11204t());
    }
}
