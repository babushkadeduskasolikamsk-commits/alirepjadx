package com.redmadrobot.inputmask.helper;

import com.redmadrobot.inputmask.model.CaretString;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.redmadrobot.inputmask.helper.c */
/* loaded from: classes5.dex */
public final class C12762c extends C12760a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12762c(CaretString caretString) {
        super(caretString, 0, 2, null);
        Intrinsics.checkNotNullParameter(caretString, "caretString");
    }

    @Override // com.redmadrobot.inputmask.helper.C12760a
    /* renamed from: d */
    public boolean mo46551d() {
        return m46550c() <= m46549b().getCaretPosition();
    }
}
