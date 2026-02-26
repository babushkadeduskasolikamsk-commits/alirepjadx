package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Od */
/* loaded from: classes6.dex */
public final class C15843Od implements Converter {

    /* renamed from: a */
    public final C16478oa f46633a;

    public C15843Od() {
        this(new C16478oa(20480, 100, 1000));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull Map<String, String> map) {
        C15780Lm c15780LmMo54208a = this.f46633a.mo54208a(map);
        C16351j8 c16351j8 = new C16351j8();
        c16351j8.f47987b = ((C15589E4) c15780LmMo54208a.f46475b).f46044b;
        Map map2 = (Map) c15780LmMo54208a.f46474a;
        if (map2 != null) {
            c16351j8.f47986a = new C16326i8[map2.size()];
            int i11 = 0;
            for (Map.Entry entry : map2.entrySet()) {
                c16351j8.f47986a[i11] = new C16326i8();
                c16351j8.f47986a[i11].f47889a = StringUtils.getUTF8Bytes((String) entry.getKey());
                c16351j8.f47986a[i11].f47890b = StringUtils.getUTF8Bytes((String) entry.getValue());
                i11++;
            }
        }
        return new C16135ai(c16351j8, c15780LmMo54208a.f46475b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C15843Od(@NonNull C16478oa c16478oa) {
        this.f46633a = c16478oa;
    }

    @NonNull
    /* renamed from: a */
    public final Map<String, String> m54123a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
