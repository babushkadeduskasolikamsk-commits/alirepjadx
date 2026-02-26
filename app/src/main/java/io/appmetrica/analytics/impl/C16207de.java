package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.de */
/* loaded from: classes6.dex */
public final class C16207de implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16050X5[] fromModel(@NotNull Map<String, String> map) {
        int size = map.size();
        C16050X5[] c16050x5Arr = new C16050X5[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            c16050x5Arr[i12] = new C16050X5();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            C16050X5 c16050x5 = c16050x5Arr[i11];
            String key = entry.getKey();
            Charset charset = Charsets.UTF_8;
            c16050x5.f47063a = key.getBytes(charset);
            c16050x5Arr[i11].f47064b = entry.getValue().getBytes(charset);
            i11++;
        }
        return c16050x5Arr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, String> m54715a(@NotNull C16050X5[] c16050x5Arr) {
        throw new UnsupportedOperationException();
    }
}
