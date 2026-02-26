package com.aliexpress.aer.login.p077ui.snsList;

import androidx.view.AbstractC2165o0;
import androidx.view.C2169q0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.snsList.n */
/* loaded from: classes4.dex */
public final class C6689n extends C2169q0.c {
    @Override // androidx.view.C2169q0.c, androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return Intrinsics.areEqual(modelClass, SnsListHorizontalViewModel.class) ? new SnsListHorizontalViewModel(new C6679d()) : super.create(modelClass);
    }
}
