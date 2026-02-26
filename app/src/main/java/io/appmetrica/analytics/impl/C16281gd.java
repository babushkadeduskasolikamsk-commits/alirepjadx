package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.gd */
/* loaded from: classes6.dex */
public final class C16281gd implements ProtobufConverter {

    /* renamed from: a */
    @NotNull
    public static final C16256fd f47758a = new C16256fd();

    /* renamed from: b */
    public static final Map f47759b = MapsKt.mapOf(TuplesKt.m57998to(NativeCrashSource.UNKNOWN, 0), TuplesKt.m57998to(NativeCrashSource.CRASHPAD, 3));

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16098Z5 fromModel(@NotNull C16356jd c16356jd) {
        C16098Z5 c16098z5 = new C16098Z5();
        c16098z5.f47211f = 1;
        C16074Y5 c16074y5 = new C16074Y5();
        c16074y5.f47128a = c16356jd.f47993a;
        C16174c6 c16174c6 = new C16174c6();
        Integer num = (Integer) f47759b.get(c16356jd.f47994b.f47908a);
        if (num != null) {
            c16174c6.f47415a = num.intValue();
        }
        String str = c16356jd.f47994b.f47909b;
        if (str == null) {
            str = "";
        }
        c16174c6.f47416b = str;
        c16074y5.f47129b = c16174c6;
        c16098z5.f47212g = c16074y5;
        return c16098z5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    @NotNull
    /* renamed from: a */
    public final C16356jd m54883a(@NotNull C16098Z5 c16098z5) {
        throw new UnsupportedOperationException();
    }
}
