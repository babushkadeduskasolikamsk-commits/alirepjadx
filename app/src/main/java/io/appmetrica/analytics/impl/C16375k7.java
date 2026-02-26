package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.k7 */
/* loaded from: classes6.dex */
public final class C16375k7 implements Converter {

    /* renamed from: a */
    public final C15698Id f48038a;

    public C16375k7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16475o7 fromModel(@NotNull C16350j7 c16350j7) {
        C16475o7 c16475o7 = new C16475o7();
        Boolean bool = c16350j7.f47975a;
        if (bool != null) {
            c16475o7.f48275a = this.f48038a.fromModel(bool).intValue();
        }
        Double d11 = c16350j7.f47977c;
        if (d11 != null) {
            c16475o7.f48277c = d11.doubleValue();
        }
        Double d12 = c16350j7.f47976b;
        if (d12 != null) {
            c16475o7.f48276b = d12.doubleValue();
        }
        Long l11 = c16350j7.f47982h;
        if (l11 != null) {
            c16475o7.f48282h = l11.longValue();
        }
        Integer num = c16350j7.f47980f;
        if (num != null) {
            c16475o7.f48280f = num.intValue();
        }
        Integer num2 = c16350j7.f47979e;
        if (num2 != null) {
            c16475o7.f48279e = num2.intValue();
        }
        Integer num3 = c16350j7.f47981g;
        if (num3 != null) {
            c16475o7.f48281g = num3.intValue();
        }
        Integer num4 = c16350j7.f47978d;
        if (num4 != null) {
            c16475o7.f48278d = num4.intValue();
        }
        String str = c16350j7.f47983i;
        if (str != null) {
            c16475o7.f48283i = str;
        }
        String str2 = c16350j7.f47984j;
        if (str2 != null) {
            c16475o7.f48284j = str2;
        }
        return c16475o7;
    }

    public C16375k7(@NotNull C15698Id c15698Id) {
        this.f48038a = c15698Id;
    }

    public /* synthetic */ C16375k7(C15698Id c15698Id, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C15698Id() : c15698Id);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16350j7 toModel(@Nullable C16475o7 c16475o7) {
        if (c16475o7 == null) {
            return new C16350j7(null, null, null, null, null, null, null, null, null, null);
        }
        C16475o7 c16475o72 = new C16475o7();
        Boolean boolM53888a = this.f48038a.m53888a(c16475o7.f48275a);
        double d11 = c16475o7.f48277c;
        Double dValueOf = !((d11 > c16475o72.f48277c ? 1 : (d11 == c16475o72.f48277c ? 0 : -1)) == 0) ? Double.valueOf(d11) : null;
        double d12 = c16475o7.f48276b;
        Double dValueOf2 = !(d12 == c16475o72.f48276b) ? Double.valueOf(d12) : null;
        long j11 = c16475o7.f48282h;
        Long lValueOf = j11 != c16475o72.f48282h ? Long.valueOf(j11) : null;
        int i11 = c16475o7.f48280f;
        Integer numValueOf = i11 != c16475o72.f48280f ? Integer.valueOf(i11) : null;
        int i12 = c16475o7.f48279e;
        Integer numValueOf2 = i12 != c16475o72.f48279e ? Integer.valueOf(i12) : null;
        int i13 = c16475o7.f48281g;
        Integer numValueOf3 = i13 != c16475o72.f48281g ? Integer.valueOf(i13) : null;
        int i14 = c16475o7.f48278d;
        Integer numValueOf4 = i14 != c16475o72.f48278d ? Integer.valueOf(i14) : null;
        String str = c16475o7.f48283i;
        String str2 = !Intrinsics.areEqual(str, c16475o72.f48283i) ? str : null;
        String str3 = c16475o7.f48284j;
        return new C16350j7(boolM53888a, dValueOf2, dValueOf, numValueOf4, numValueOf2, numValueOf, numValueOf3, lValueOf, str2, !Intrinsics.areEqual(str3, c16475o72.f48284j) ? str3 : null);
    }
}
