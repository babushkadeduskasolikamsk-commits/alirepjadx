package androidx.view;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.u0 */
/* loaded from: classes.dex */
public class C2177u0 {

    /* renamed from: a */
    public final Map f7876a = new LinkedHashMap();

    /* renamed from: a */
    public final void m10421a() {
        Iterator it = this.f7876a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2165o0) it.next()).m10398M();
        }
        this.f7876a.clear();
    }

    /* renamed from: b */
    public final AbstractC2165o0 m10422b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (AbstractC2165o0) this.f7876a.get(key);
    }

    /* renamed from: c */
    public final Set m10423c() {
        return new HashSet(this.f7876a.keySet());
    }

    /* renamed from: d */
    public final void m10424d(String key, AbstractC2165o0 viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        AbstractC2165o0 abstractC2165o0 = (AbstractC2165o0) this.f7876a.put(key, viewModel);
        if (abstractC2165o0 != null) {
            abstractC2165o0.mo9939P();
        }
    }
}
