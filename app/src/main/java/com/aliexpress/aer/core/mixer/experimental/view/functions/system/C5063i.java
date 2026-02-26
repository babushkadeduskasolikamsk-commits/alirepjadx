package com.aliexpress.aer.core.mixer.experimental.view.functions.system;

import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.system.i */
/* loaded from: classes.dex */
public final class C5063i implements ColorSystemElementsChanger, InterfaceC5057c, InterfaceC5059e {

    /* renamed from: a */
    public final /* synthetic */ ColorSystemElementsChanger f17818a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5057c f17819b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5059e f17820c;

    public C5063i(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f17818a = AbstractC5062h.m20900a(fragment);
        this.f17819b = AbstractC5056b.m20896a(fragment);
        this.f17820c = AbstractC5056b.m20897b(fragment);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.InterfaceC5057c
    /* renamed from: a */
    public void mo20898a(int i11) {
        this.f17819b.mo20898a(i11);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger
    /* renamed from: b */
    public void mo20891b(ColorSystemElementsChanger.BarStyle statusBarStyle) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        this.f17818a.mo20891b(statusBarStyle);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.InterfaceC5059e
    /* renamed from: c */
    public void mo20899c(int i11) {
        this.f17820c.mo20899c(i11);
    }
}
