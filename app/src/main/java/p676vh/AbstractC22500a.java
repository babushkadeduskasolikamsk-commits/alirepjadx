package p676vh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import p676vh.InterfaceC22504e;

/* renamed from: vh.a */
/* loaded from: classes.dex */
public abstract class AbstractC22500a implements InterfaceC22506g {

    /* renamed from: a */
    public final Map f66824a = new LinkedHashMap();

    /* renamed from: b */
    public final Set f66825b = new LinkedHashSet();

    @Override // p676vh.InterfaceC22506g
    /* renamed from: a */
    public final InterfaceC22502c mo71811a(InterfaceC22504e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C22503d c22503d = new C22503d(this, request);
        if (request instanceof InterfaceC22504e.a) {
            Map map = this.f66824a;
            String key = ((InterfaceC22504e.a) request).getKey();
            Object arrayList = map.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(key, arrayList);
            }
            ((Collection) arrayList).add(c22503d);
        }
        return c22503d;
    }

    /* renamed from: b */
    public final void m71812b(C22507h update) {
        Intrinsics.checkNotNullParameter(update, "update");
        Iterator it = this.f66825b.iterator();
        while (it.hasNext()) {
            ((InterfaceC22508i) it.next()).mo17566a(this, update);
        }
        Iterator it2 = update.m71821a().iterator();
        while (it2.hasNext()) {
            List list = (List) this.f66824a.get((String) it2.next());
            if (list != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    ((C22503d) it3.next()).m71817b();
                }
            }
        }
    }

    /* renamed from: c */
    public final void m71813c(InterfaceC22508i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f66825b.add(listener);
    }

    /* renamed from: d */
    public final void m71814d(InterfaceC22502c entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        List list = (List) this.f66824a.get(entry.getKey());
        if (list != null) {
            TypeIntrinsics.asMutableCollection(list).remove(entry);
        }
    }

    /* renamed from: e */
    public final void m71815e(InterfaceC22508i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f66825b.remove(listener);
    }
}
