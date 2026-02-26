package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.F8 */
/* loaded from: classes6.dex */
public final class C15618F8 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] fromModel(@NotNull Map<String, byte[]> map) {
        C15668H8 c15668h8 = new C15668H8();
        int size = map.size();
        C15643G8[] c15643g8Arr = new C15643G8[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            c15643g8Arr[i12] = new C15643G8();
        }
        c15668h8.f46196a = c15643g8Arr;
        for (Object obj : map.entrySet()) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            c15668h8.f46196a[i11].f46146a = (String) entry.getKey();
            c15668h8.f46196a[i11].f46147b = (byte[]) entry.getValue();
            i11 = i13;
        }
        return MessageNano.toByteArray(c15668h8);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, byte[]> toModel(@NotNull byte[] bArr) {
        C15643G8[] c15643g8Arr = ((C15668H8) MessageNano.mergeFrom(new C15668H8(), bArr)).f46196a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(c15643g8Arr.length), 16));
        for (C15643G8 c15643g8 : c15643g8Arr) {
            Pair pairM57998to = TuplesKt.m57998to(c15643g8.f46146a, c15643g8.f46147b);
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return linkedHashMap;
    }
}
