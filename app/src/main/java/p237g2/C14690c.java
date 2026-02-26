package p237g2;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: g2.c */
/* loaded from: classes.dex */
public final class C14690c {

    /* renamed from: a */
    public final LinkedHashMap f43563a;

    public C14690c(int i11, float f11) {
        this.f43563a = new LinkedHashMap(i11, f11, true);
    }

    /* renamed from: a */
    public final Object m51782a(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f43563a.get(key);
    }

    /* renamed from: b */
    public final Set m51783b() {
        Set setEntrySet = this.f43563a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "map.entries");
        return setEntrySet;
    }

    /* renamed from: c */
    public final boolean m51784c() {
        return this.f43563a.isEmpty();
    }

    /* renamed from: d */
    public final Object m51785d(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f43563a.put(key, value);
    }

    /* renamed from: e */
    public final Object m51786e(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f43563a.remove(key);
    }
}
