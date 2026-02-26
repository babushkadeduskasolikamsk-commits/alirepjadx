package com.google.android.play.core.splitinstall.internal;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import java.io.File;
import java.util.Set;

/* renamed from: com.google.android.play.core.splitinstall.internal.r */
/* loaded from: classes5.dex */
public final class C11200r implements InterfaceC11184j {
    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: a */
    public final boolean mo40451a(ClassLoader classLoader, File file, File file2, boolean z11) {
        return C11198q.m40495e(classLoader, file, file2, z11, new C11190m(), AddressConverterKt.EXTRA_ZIP_CODE, new C11192n());
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: b */
    public final void mo40452b(ClassLoader classLoader, Set set) {
        C11198q.m40494d(classLoader, set);
    }
}
