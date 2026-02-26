package com.aliexpress.aer.core.feature.extractor;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.feature.extractor.h */
/* loaded from: classes.dex */
public final class C4878h implements InterfaceC4873c {

    /* renamed from: a */
    public static final C4878h f17384a = new C4878h();

    @Override // com.aliexpress.aer.core.feature.extractor.InterfaceC4874d
    public Boolean get(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return StringsKt.toBooleanStrictOrNull(value);
    }
}
