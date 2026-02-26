package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.x6 */
/* loaded from: classes6.dex */
public final class C16699x6 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15531Bl[] fromModel(@NotNull Map<String, ? extends List<String>> map) {
        int size = map.size();
        C15531Bl[] c15531BlArr = new C15531Bl[size];
        for (int i11 = 0; i11 < size; i11++) {
            c15531BlArr[i11] = new C15531Bl();
        }
        int i12 = 0;
        for (Object obj : map.entrySet()) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            c15531BlArr[i12].f45936a = (String) entry.getKey();
            C15531Bl c15531Bl = c15531BlArr[i12];
            Object[] array = ((Collection) entry.getValue()).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            c15531Bl.f45937b = (String[]) array;
            i12 = i13;
        }
        return c15531BlArr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, List<String>> toModel(@NotNull C15531Bl[] c15531BlArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(c15531BlArr.length), 16));
        for (C15531Bl c15531Bl : c15531BlArr) {
            Pair pairM57998to = TuplesKt.m57998to(c15531Bl.f45936a, ArraysKt.toList(c15531Bl.f45937b));
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return linkedHashMap;
    }
}
