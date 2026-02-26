package com.aliexpress.aer.kernel.design.filters.price;

import com.aliexpress.aer.kernel.design.filters.price.PriceFilterView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p711wj.AbstractC22768d;
import p711wj.C22765a;
import p711wj.C22766b;
import p711wj.C22767c;
import p711wj.C22772h;

/* renamed from: com.aliexpress.aer.kernel.design.filters.price.a */
/* loaded from: classes4.dex */
public final class C5603a implements PriceFilterView.InterfaceC5602c {
    @Override // com.aliexpress.aer.kernel.design.filters.price.PriceFilterView.InterfaceC5602c
    /* renamed from: a */
    public String mo22550a(AbstractC22768d data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof C22772h) {
            C22772h c22772h = (C22772h) data;
            return c22772h.m72420b() + " ー " + c22772h.m72419a();
        }
        if (data instanceof C22766b) {
            return "< " + ((C22766b) data).m72417a();
        }
        if (!(data instanceof C22767c)) {
            if (data instanceof C22765a) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "> " + ((C22767c) data).m72418a();
    }
}
