package p465ol;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import p465ol.AbstractC19824d;

/* renamed from: ol.c */
/* loaded from: classes.dex */
public final class C19823c {

    /* renamed from: d */
    public static int f58556d;

    /* renamed from: f */
    public static boolean f58558f;

    /* renamed from: g */
    public static a f58559g;

    /* renamed from: a */
    public static final C19823c f58553a = new C19823c();

    /* renamed from: b */
    public static boolean f58554b = true;

    /* renamed from: c */
    public static final LinkedList f58555c = new LinkedList();

    /* renamed from: e */
    public static int f58557e = -1;

    /* renamed from: ol.c$a */
    /* loaded from: classes4.dex */
    public interface a {
        /* renamed from: a */
        void mo53507a();
    }

    /* renamed from: k */
    public static final void m64034k(boolean z11) {
        f58553a.m64041h(z11);
    }

    /* renamed from: b */
    public final void m64035b(int i11, AbstractC19824d step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (f58554b && i11 >= 0) {
            LinkedList linkedList = f58555c;
            if (i11 > linkedList.size()) {
                return;
            }
            linkedList.add(i11, step);
            if (f58558f) {
                m64043j(step);
            } else {
                m64044l();
            }
        }
    }

    /* renamed from: c */
    public final void m64036c(AbstractC19824d step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (f58554b) {
            f58555c.add(step);
            if (f58558f) {
                m64043j(step);
            } else {
                m64044l();
            }
        }
    }

    /* renamed from: d */
    public final void m64037d(List steps) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        if (f58554b && !steps.isEmpty()) {
            f58555c.addAll(steps);
            if (!f58558f) {
                m64044l();
                return;
            }
            Iterator it = steps.iterator();
            while (it.hasNext()) {
                f58553a.m64043j((AbstractC19824d) it.next());
            }
        }
    }

    /* renamed from: e */
    public final void m64038e(AbstractC19824d... steps) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        if (f58554b) {
            m64037d(ArraysKt.asList(steps));
        }
    }

    /* renamed from: f */
    public final void m64039f() {
        for (AbstractC19824d abstractC19824d : f58555c) {
            abstractC19824d.m64048e(null);
            abstractC19824d.m64046a();
        }
        f58555c.clear();
        f58556d = 0;
        f58557e = -1;
        f58558f = false;
    }

    /* renamed from: g */
    public final void m64040g() {
        f58558f = false;
        a aVar = f58559g;
        if (aVar != null) {
            aVar.mo53507a();
        }
    }

    /* renamed from: h */
    public final void m64041h(boolean z11) {
        if (z11) {
            f58556d++;
        }
        m64045m();
    }

    /* renamed from: i */
    public final void m64042i(a aVar) {
        f58559g = aVar;
    }

    /* renamed from: j */
    public final void m64043j(AbstractC19824d abstractC19824d) {
        abstractC19824d.m64048e(new AbstractC19824d.a() { // from class: ol.b
            @Override // p465ol.AbstractC19824d.a
            /* renamed from: a */
            public final void mo64032a(boolean z11) {
                C19823c.m64034k(z11);
            }
        });
        abstractC19824d.mo22135d();
    }

    /* renamed from: l */
    public final void m64044l() {
        f58558f = true;
        LinkedList linkedList = f58555c;
        if (linkedList.isEmpty()) {
            f58558f = false;
            a aVar = f58559g;
            if (aVar != null) {
                aVar.mo53507a();
                return;
            }
            return;
        }
        int size = f58557e;
        if (size < 0) {
            size = linkedList.size();
        }
        f58557e = size;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f58553a.m64043j((AbstractC19824d) it.next());
        }
        m64045m();
    }

    /* renamed from: m */
    public final void m64045m() {
        LinkedList linkedList = f58555c;
        if (linkedList.isEmpty()) {
            m64040g();
            return;
        }
        if (f58556d >= f58557e) {
            linkedList.clear();
            m64040g();
            return;
        }
        AbstractC19824d abstractC19824d = (AbstractC19824d) linkedList.poll();
        if (abstractC19824d == null) {
            m64040g();
        } else {
            abstractC19824d.mo22136g();
        }
    }
}
