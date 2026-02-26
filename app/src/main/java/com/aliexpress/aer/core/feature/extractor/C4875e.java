package com.aliexpress.aer.core.feature.extractor;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.feature.extractor.e */
/* loaded from: classes.dex */
public final class C4875e implements InterfaceC4873c {

    /* renamed from: a */
    public final List f17382a;

    public C4875e(List prefixes) {
        Intrinsics.checkNotNullParameter(prefixes, "prefixes");
        this.f17382a = prefixes;
    }

    @Override // com.aliexpress.aer.core.feature.extractor.InterfaceC4874d
    public Boolean get(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List list = this.f17382a;
        boolean z11 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (StringsKt.startsWith$default(value, (String) it.next(), false, 2, (Object) null)) {
                    z11 = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z11);
    }
}
