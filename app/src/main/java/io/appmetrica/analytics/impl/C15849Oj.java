package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Oj */
/* loaded from: classes6.dex */
public final class C15849Oj implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15897Qj fromModel(@NotNull Map<String, byte[]> map) {
        C15897Qj c15897Qj = new C15897Qj();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            C15920Rj c15920Rj = new C15920Rj();
            c15920Rj.f46786a = entry.getKey().getBytes(Charsets.UTF_8);
            c15920Rj.f46787b = entry.getValue();
            arrayList.add(c15920Rj);
        }
        Object[] array = arrayList.toArray(new C15920Rj[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        c15897Qj.f46743a = (C15920Rj[]) array;
        return c15897Qj;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, byte[]> toModel(@NotNull C15897Qj c15897Qj) {
        C15920Rj[] c15920RjArr = c15897Qj.f46743a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(c15920RjArr.length), 16));
        for (C15920Rj c15920Rj : c15920RjArr) {
            Pair pairM57998to = TuplesKt.m57998to(new String(c15920Rj.f46786a, Charsets.UTF_8), c15920Rj.f46787b);
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return linkedHashMap;
    }
}
