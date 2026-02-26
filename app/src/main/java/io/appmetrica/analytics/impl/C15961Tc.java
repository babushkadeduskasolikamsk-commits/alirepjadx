package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Tc */
/* loaded from: classes6.dex */
public final class C15961Tc implements Converter {

    /* renamed from: a */
    public final C15818Nc f46890a = C16278ga.m54855h().m54868m();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15606El[] fromModel(@NotNull Map<String, ? extends Object> map) {
        C15606El c15606El;
        Map<String, C15647Gc> mapMo54095b = this.f46890a.mo54095b();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            C15647Gc c15647Gc = mapMo54095b.get(key);
            if (c15647Gc == null || value == null) {
                c15606El = null;
            } else {
                c15606El = new C15606El();
                c15606El.f46072a = key;
                c15606El.f46073b = (byte[]) c15647Gc.f46155c.fromModel(value);
            }
            if (c15606El != null) {
                arrayList.add(c15606El);
            }
        }
        Object[] array = arrayList.toArray(new C15606El[0]);
        if (array != null) {
            return (C15606El[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, Object> toModel(@NotNull C15606El[] c15606ElArr) {
        Map<String, C15647Gc> mapMo54095b = this.f46890a.mo54095b();
        ArrayList arrayList = new ArrayList();
        for (C15606El c15606El : c15606ElArr) {
            C15647Gc c15647Gc = mapMo54095b.get(c15606El.f46072a);
            Pair pairM57998to = c15647Gc != null ? TuplesKt.m57998to(c15606El.f46072a, c15647Gc.f46155c.toModel(c15606El.f46073b)) : null;
            if (pairM57998to != null) {
                arrayList.add(pairM57998to);
            }
        }
        return MapsKt.toMap(arrayList);
    }
}
