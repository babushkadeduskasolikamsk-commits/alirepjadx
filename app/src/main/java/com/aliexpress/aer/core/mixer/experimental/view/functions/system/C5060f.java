package com.aliexpress.aer.core.mixer.experimental.view.functions.system;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.system.f */
/* loaded from: classes.dex */
public final class C5060f extends AbstractC5055a implements InterfaceC5059e {

    /* renamed from: c */
    public final Fragment f17816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5060f(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f17816c = fragment;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.AbstractC5055a
    /* renamed from: b */
    public void mo20893b(int i11) {
        FragmentActivity fragmentActivityM9576d2 = this.f17816c.m9576d2();
        if (fragmentActivityM9576d2 == null) {
            return;
        }
        fragmentActivityM9576d2.getWindow().setStatusBarColor(i11);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.InterfaceC5059e
    /* renamed from: c */
    public void mo20899c(int i11) {
        m20895e(i11);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.AbstractC5055a
    /* renamed from: d */
    public int mo20894d() {
        return 23;
    }
}
