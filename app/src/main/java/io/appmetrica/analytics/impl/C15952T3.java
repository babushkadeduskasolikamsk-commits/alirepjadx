package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.T3 */
/* loaded from: classes6.dex */
public final class C15952T3 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16048X3 fromModel(@NotNull C15928S3 c15928s3) {
        C16048X3 c16048x3 = new C16048X3();
        c16048x3.f47060a = m54242a(c15928s3.f46793a);
        int size = c15928s3.f46794b.size();
        C15976U3[] c15976u3Arr = new C15976U3[size];
        for (int i11 = 0; i11 < size; i11++) {
            c15976u3Arr[i11] = m54242a((C15904R3) c15928s3.f46794b.get(i11));
        }
        c16048x3.f47061b = c15976u3Arr;
        return c16048x3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15928S3 toModel(@NotNull C16048X3 c16048x3) {
        C15976U3 c15976u3 = c16048x3.f47060a;
        if (c15976u3 == null) {
            c15976u3 = new C15976U3();
        }
        C15904R3 c15904r3M54241a = m54241a(c15976u3);
        C15976U3[] c15976u3Arr = c16048x3.f47061b;
        ArrayList arrayList = new ArrayList(c15976u3Arr.length);
        for (C15976U3 c15976u32 : c15976u3Arr) {
            arrayList.add(m54241a(c15976u32));
        }
        return new C15928S3(c15904r3M54241a, arrayList);
    }

    /* renamed from: a */
    public static C15976U3 m54242a(C15904R3 c15904r3) {
        C16024W3 c16024w3;
        C15976U3 c15976u3 = new C15976U3();
        Map map = c15904r3.f46760a;
        int i11 = 0;
        if (map != null) {
            c16024w3 = new C16024W3();
            int size = map.size();
            C16000V3[] c16000v3Arr = new C16000V3[size];
            for (int i12 = 0; i12 < size; i12++) {
                c16000v3Arr[i12] = new C16000V3();
            }
            c16024w3.f46999a = c16000v3Arr;
            int i13 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                C16000V3 c16000v3 = c16024w3.f46999a[i13];
                c16000v3.f46955a = str;
                c16000v3.f46956b = str2;
                i13++;
            }
        } else {
            c16024w3 = null;
        }
        c15976u3.f46922a = c16024w3;
        int iOrdinal = c15904r3.f46761b.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                i11 = 2;
                if (iOrdinal != 2) {
                    i11 = 3;
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } else {
                i11 = 1;
            }
        }
        c15976u3.f46923b = i11;
        return c15976u3;
    }

    /* renamed from: a */
    public static C15904R3 m54241a(C15976U3 c15976u3) {
        LinkedHashMap linkedHashMap;
        EnumC15861P7 enumC15861P7;
        C16024W3 c16024w3 = c15976u3.f46922a;
        if (c16024w3 != null) {
            C16000V3[] c16000v3Arr = c16024w3.f46999a;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(c16000v3Arr.length), 16));
            for (C16000V3 c16000v3 : c16000v3Arr) {
                Pair pairM57998to = TuplesKt.m57998to(c16000v3.f46955a, c16000v3.f46956b);
                linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        int i11 = c15976u3.f46923b;
        if (i11 == 0) {
            enumC15861P7 = EnumC15861P7.f46651b;
        } else if (i11 == 1) {
            enumC15861P7 = EnumC15861P7.f46652c;
        } else if (i11 == 2) {
            enumC15861P7 = EnumC15861P7.f46653d;
        } else if (i11 != 3) {
            enumC15861P7 = EnumC15861P7.f46651b;
        } else {
            enumC15861P7 = EnumC15861P7.f46654e;
        }
        return new C15904R3(linkedHashMap, enumC15861P7);
    }
}
