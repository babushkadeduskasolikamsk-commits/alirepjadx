package com.aliexpress.aer.core.feature.extractor;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.feature.extractor.f */
/* loaded from: classes.dex */
public final class C4876f implements InterfaceC4873c {

    /* renamed from: a */
    public final List f17383a;

    public C4876f(List values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.f17383a = values;
    }

    @Override // com.aliexpress.aer.core.feature.extractor.InterfaceC4874d
    public Boolean get(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return Boolean.valueOf(this.f17383a.contains(value));
    }
}
