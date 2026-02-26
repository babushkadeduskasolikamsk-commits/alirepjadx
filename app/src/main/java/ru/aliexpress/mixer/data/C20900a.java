package ru.aliexpress.mixer.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mixer.data.a */
/* loaded from: classes3.dex */
public final class C20900a {

    /* renamed from: a */
    public final Map f61970a = new LinkedHashMap();

    /* renamed from: b */
    public final List f61971b = new ArrayList();

    /* renamed from: c */
    public final List f61972c = new ArrayList();

    /* renamed from: d */
    public final List f61973d = new ArrayList();

    /* renamed from: a */
    public final void m66896a(Function1 configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.f61972c.add(configure);
    }

    /* renamed from: b */
    public final void m66897b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f61971b.add(key);
    }

    /* renamed from: c */
    public final void m66898c(MixerRequestMeta meta, List interceptorKeys) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(interceptorKeys, "interceptorKeys");
        Iterator it = this.f61973d.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(meta);
        }
        Iterator it2 = interceptorKeys.iterator();
        while (it2.hasNext()) {
            Function1 function1 = (Function1) this.f61970a.get((String) it2.next());
            if (function1 != null) {
                function1.invoke(meta);
            }
        }
    }

    /* renamed from: d */
    public final void m66899d(MixerRequestMeta meta, List interceptorKeys) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(interceptorKeys, "interceptorKeys");
        Iterator it = this.f61972c.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(meta);
        }
        m66898c(meta, CollectionsKt.plus((Collection) interceptorKeys, (Iterable) this.f61971b));
    }
}
