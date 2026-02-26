package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.c7 */
/* loaded from: classes6.dex */
public final class C16175c7 implements ProtobufConverter {

    /* renamed from: a */
    public final C15698Id f47417a;

    /* renamed from: b */
    public final C16375k7 f47418b;

    public C16175c7() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16450n7 fromModel(@NotNull C16225e7 c16225e7) {
        C16450n7 c16450n7 = new C16450n7();
        Integer num = c16225e7.f47565a;
        if (num != null) {
            c16450n7.f48214a = num.intValue();
        }
        String str = c16225e7.f47566b;
        if (str != null) {
            c16450n7.f48215b = str;
        }
        String str2 = c16225e7.f47567c;
        if (str2 != null) {
            c16450n7.f48216c = str2;
        }
        Long l11 = c16225e7.f47568d;
        if (l11 != null) {
            c16450n7.f48217d = l11.longValue();
        }
        C16350j7 c16350j7 = c16225e7.f47569e;
        if (c16350j7 != null) {
            c16450n7.f48218e = this.f47418b.fromModel(c16350j7);
        }
        String str3 = c16225e7.f47570f;
        if (str3 != null) {
            c16450n7.f48219f = str3;
        }
        String str4 = c16225e7.f47571g;
        if (str4 != null) {
            c16450n7.f48220g = str4;
        }
        Long l12 = c16225e7.f47572h;
        if (l12 != null) {
            c16450n7.f48221h = l12.longValue();
        }
        Integer num2 = c16225e7.f47573i;
        if (num2 != null) {
            c16450n7.f48222i = num2.intValue();
        }
        Integer num3 = c16225e7.f47574j;
        if (num3 != null) {
            c16450n7.f48223j = num3.intValue();
        }
        String str5 = c16225e7.f47575k;
        if (str5 != null) {
            c16450n7.f48224k = str5;
        }
        EnumC15593E8 enumC15593E8 = c16225e7.f47576l;
        if (enumC15593E8 != null) {
            c16450n7.f48225l = enumC15593E8.f46050a;
        }
        String str6 = c16225e7.f47577m;
        if (str6 != null) {
            c16450n7.f48226m = str6;
        }
        EnumC16030W9 enumC16030W9 = c16225e7.f47578n;
        if (enumC16030W9 != null) {
            c16450n7.f48227n = enumC16030W9.f47019a;
        }
        EnumC16377k9 enumC16377k9 = c16225e7.f47579o;
        if (enumC16377k9 != null) {
            c16450n7.f48228o = enumC16377k9.f48045a;
        }
        Boolean bool = c16225e7.f47580p;
        if (bool != null) {
            c16450n7.f48229p = this.f47417a.fromModel(bool).intValue();
        }
        Integer num4 = c16225e7.f47581q;
        if (num4 != null) {
            c16450n7.f48230q = num4.intValue();
        }
        byte[] bArr = c16225e7.f47582r;
        if (bArr != null) {
            c16450n7.f48231r = bArr;
        }
        return c16450n7;
    }

    public C16175c7(@NotNull C15698Id c15698Id, @NotNull C16375k7 c16375k7) {
        this.f47417a = c15698Id;
        this.f47418b = c16375k7;
    }

    public /* synthetic */ C16175c7(C15698Id c15698Id, C16375k7 c16375k7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C15698Id() : c15698Id, (i11 & 2) != 0 ? new C16375k7(null, 1, null) : c16375k7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16225e7 toModel(@NotNull C16450n7 c16450n7) {
        EnumC16377k9 enumC16377k9;
        C16450n7 c16450n72 = new C16450n7();
        int i11 = c16450n7.f48214a;
        Integer numValueOf = i11 != c16450n72.f48214a ? Integer.valueOf(i11) : null;
        String str = c16450n7.f48215b;
        String str2 = !Intrinsics.areEqual(str, c16450n72.f48215b) ? str : null;
        String str3 = c16450n7.f48216c;
        String str4 = !Intrinsics.areEqual(str3, c16450n72.f48216c) ? str3 : null;
        long j11 = c16450n7.f48217d;
        Long lValueOf = j11 != c16450n72.f48217d ? Long.valueOf(j11) : null;
        C16350j7 model = this.f47418b.toModel(c16450n7.f48218e);
        String str5 = c16450n7.f48219f;
        String str6 = !Intrinsics.areEqual(str5, c16450n72.f48219f) ? str5 : null;
        String str7 = c16450n7.f48220g;
        String str8 = !Intrinsics.areEqual(str7, c16450n72.f48220g) ? str7 : null;
        long j12 = c16450n7.f48221h;
        Long lValueOf2 = Long.valueOf(j12);
        if (j12 == c16450n72.f48221h) {
            lValueOf2 = null;
        }
        int i12 = c16450n7.f48222i;
        Integer numValueOf2 = i12 != c16450n72.f48222i ? Integer.valueOf(i12) : null;
        int i13 = c16450n7.f48223j;
        Integer numValueOf3 = i13 != c16450n72.f48223j ? Integer.valueOf(i13) : null;
        String str9 = c16450n7.f48224k;
        String str10 = !Intrinsics.areEqual(str9, c16450n72.f48224k) ? str9 : null;
        int i14 = c16450n7.f48225l;
        Integer numValueOf4 = Integer.valueOf(i14);
        if (i14 == c16450n72.f48225l) {
            numValueOf4 = null;
        }
        EnumC15593E8 enumC15593E8M53769a = numValueOf4 != null ? EnumC15593E8.m53769a(Integer.valueOf(numValueOf4.intValue())) : null;
        String str11 = c16450n7.f48226m;
        String str12 = !Intrinsics.areEqual(str11, c16450n72.f48226m) ? str11 : null;
        int i15 = c16450n7.f48227n;
        Integer numValueOf5 = Integer.valueOf(i15);
        if (i15 == c16450n72.f48227n) {
            numValueOf5 = null;
        }
        EnumC16030W9 enumC16030W9M54382a = numValueOf5 != null ? EnumC16030W9.m54382a(Integer.valueOf(numValueOf5.intValue())) : null;
        int i16 = c16450n7.f48228o;
        Integer numValueOf6 = Integer.valueOf(i16);
        if (i16 == c16450n72.f48228o) {
            numValueOf6 = null;
        }
        if (numValueOf6 != null) {
            int iIntValue = numValueOf6.intValue();
            EnumC16377k9[] enumC16377k9ArrValues = EnumC16377k9.values();
            int length = enumC16377k9ArrValues.length;
            int i17 = 0;
            while (true) {
                if (i17 < length) {
                    enumC16377k9 = enumC16377k9ArrValues[i17];
                    EnumC16377k9[] enumC16377k9Arr = enumC16377k9ArrValues;
                    if (enumC16377k9.f48045a == iIntValue) {
                        break;
                    }
                    i17++;
                    enumC16377k9ArrValues = enumC16377k9Arr;
                } else {
                    enumC16377k9 = EnumC16377k9.NATIVE;
                    break;
                }
            }
        } else {
            enumC16377k9 = null;
        }
        Boolean boolM53888a = this.f47417a.m53888a(c16450n7.f48229p);
        int i18 = c16450n7.f48230q;
        Integer numValueOf7 = i18 != c16450n72.f48230q ? Integer.valueOf(i18) : null;
        byte[] bArr = c16450n7.f48231r;
        return new C16225e7(numValueOf, str2, str4, lValueOf, model, str6, str8, lValueOf2, numValueOf2, numValueOf3, str10, enumC15593E8M53769a, str12, enumC16030W9M54382a, enumC16377k9, boolM53888a, numValueOf7, !Arrays.equals(bArr, c16450n72.f48231r) ? bArr : null);
    }
}
