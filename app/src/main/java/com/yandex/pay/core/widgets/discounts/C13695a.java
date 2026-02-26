package com.yandex.pay.core.widgets.discounts;

import androidx.paging.AbstractC2394o;
import java.math.BigDecimal;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.core.widgets.discounts.a */
/* loaded from: classes4.dex */
public final class C13695a {

    /* renamed from: d */
    public static final a f40829d = new a(null);

    /* renamed from: a */
    public final BigDecimal f40830a;

    /* renamed from: b */
    public final boolean f40831b;

    /* renamed from: c */
    public final boolean f40832c;

    /* renamed from: com.yandex.pay.core.widgets.discounts.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13695a m48702a() {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            return new C13695a(ZERO, false, true);
        }

        public a() {
        }
    }

    public C13695a(BigDecimal discount, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(discount, "discount");
        this.f40830a = discount;
        this.f40831b = z11;
        this.f40832c = z12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13695a)) {
            return false;
        }
        C13695a c13695a = (C13695a) obj;
        return Intrinsics.areEqual(this.f40830a, c13695a.f40830a) && this.f40831b == c13695a.f40831b && this.f40832c == c13695a.f40832c;
    }

    public int hashCode() {
        return (((this.f40830a.hashCode() * 31) + AbstractC2394o.m11299a(this.f40831b)) * 31) + AbstractC2394o.m11299a(this.f40832c);
    }

    public String toString() {
        return "UserSplitDiscountViewState(discount=" + this.f40830a + ", isDiscountUntil=" + this.f40831b + ", hideViewWhenZeroDiscount=" + this.f40832c + ")";
    }
}
