package com.aliexpress.aer.login.p077ui.snsList;

import android.view.View;
import androidx.view.InterfaceC2179v0;
import androidx.view.ViewTreeViewModelStoreOwner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.snsList.q */
/* loaded from: classes4.dex */
public final class C6692q implements Function0 {

    /* renamed from: a */
    public final /* synthetic */ View f21444a;

    public C6692q(View view) {
        this.f21444a = view;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2179v0 invoke() {
        if (this.f21444a.isInEditMode()) {
            return new C6690o();
        }
        InterfaceC2179v0 interfaceC2179v0M10311a = ViewTreeViewModelStoreOwner.m10311a(this.f21444a);
        Intrinsics.checkNotNull(interfaceC2179v0M10311a);
        return interfaceC2179v0M10311a;
    }
}
