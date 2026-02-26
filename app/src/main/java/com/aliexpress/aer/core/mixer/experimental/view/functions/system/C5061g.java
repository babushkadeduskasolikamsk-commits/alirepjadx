package com.aliexpress.aer.core.mixer.experimental.view.functions.system;

import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.system.g */
/* loaded from: classes.dex */
public final class C5061g implements ColorSystemElementsChanger {

    /* renamed from: a */
    public final Fragment f17817a;

    public C5061g(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f17817a = fragment;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger
    /* renamed from: b */
    public void mo20891b(ColorSystemElementsChanger.BarStyle statusBarStyle) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        statusBarStyle.onColorSystemElementsChanged(this.f17817a);
    }
}
