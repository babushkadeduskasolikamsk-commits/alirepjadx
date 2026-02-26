package p459of;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import nf.AbstractC19453c;
import nf.C19455e;
import p415mf.AbstractC19125c;
import p415mf.InterfaceC19124b;
import p676vh.InterfaceC22501b;
import p676vh.InterfaceC22502c;
import p676vh.InterfaceC22504e;
import p676vh.InterfaceC22505f;
import p676vh.InterfaceC22506g;
import pf.C20174a;

/* renamed from: of.f */
/* loaded from: classes.dex */
public abstract class AbstractC19650f implements InterfaceC19652h, InterfaceC19653i {

    /* renamed from: a */
    public final Lazy f57612a;

    /* renamed from: b */
    public Object f57613b;

    public /* synthetic */ AbstractC19650f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: h */
    public static final List m62745h(AbstractC19650f abstractC19650f) {
        return abstractC19650f.m62752m();
    }

    /* renamed from: j */
    public static final void m62746j(AbstractC19650f abstractC19650f, InterfaceC22502c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractC19650f.m62750g();
    }

    /* renamed from: k */
    public static final Object m62747k(AbstractC19650f abstractC19650f, C19455e c19455e, InterfaceC22506g DynamicConfigEntryRequest) {
        Intrinsics.checkNotNullParameter(DynamicConfigEntryRequest, "$this$DynamicConfigEntryRequest");
        return abstractC19650f.m62753n(c19455e);
    }

    /* renamed from: l */
    public static final Object m62748l(AbstractC19650f abstractC19650f, C19455e c19455e, InterfaceC22506g StaticConfigEntryRequest) {
        Intrinsics.checkNotNullParameter(StaticConfigEntryRequest, "$this$StaticConfigEntryRequest");
        return abstractC19650f.m62753n(c19455e);
    }

    /* renamed from: p */
    public static final Object m62749p(InterfaceC22502c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    @Override // p459of.InterfaceC19653i
    /* renamed from: a */
    public boolean mo15240a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(getKey(), key)) {
            return true;
        }
        List listMo62761w = mo62761w();
        if ((listMo62761w instanceof Collection) && listMo62761w.isEmpty()) {
            return false;
        }
        Iterator it = listMo62761w.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(AbstractC19453c.m62390a(((C19455e) it.next()).m62392a()), key)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final void m62750g() {
        this.f57613b = null;
    }

    @Override // p459of.InterfaceC19652h
    public Object getValue() {
        Object obj = this.f57613b;
        if (obj != null) {
            return obj;
        }
        Object objM62754o = m62754o();
        this.f57613b = objM62754o;
        return objM62754o;
    }

    /* renamed from: i */
    public final InterfaceC22504e m62751i(String str, final C19455e c19455e) {
        boolean zMo62756r = mo62756r();
        if (zMo62756r) {
            return new InterfaceC22504e.a(str, new InterfaceC22505f() { // from class: of.c
                @Override // p676vh.InterfaceC22505f
                /* renamed from: a */
                public final void mo62739a(InterfaceC22502c interfaceC22502c) {
                    AbstractC19650f.m62746j(this.f57607a, interfaceC22502c);
                }
            }, new InterfaceC22501b() { // from class: of.d
                @Override // p676vh.InterfaceC22501b
                /* renamed from: a */
                public final Object mo21435a(InterfaceC22506g interfaceC22506g) {
                    return AbstractC19650f.m62747k(this.f57608a, c19455e, interfaceC22506g);
                }
            });
        }
        if (zMo62756r) {
            throw new NoWhenBranchMatchedException();
        }
        return new InterfaceC22504e.b(str, new InterfaceC22501b() { // from class: of.e
            @Override // p676vh.InterfaceC22501b
            /* renamed from: a */
            public final Object mo21435a(InterfaceC22506g interfaceC22506g) {
                return AbstractC19650f.m62748l(this.f57610a, c19455e, interfaceC22506g);
            }
        });
    }

    /* renamed from: m */
    public final List m62752m() {
        List<C19455e> listMo62761w = mo62761w();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMo62761w, 10));
        for (C19455e c19455e : listMo62761w) {
            arrayList.add(c19455e.m62392a().mo62388a().mo71811a(m62751i(m62762x(c19455e), c19455e)));
        }
        return arrayList;
    }

    /* renamed from: n */
    public final Object m62753n(C19455e c19455e) {
        return c19455e.m62393b(m62762x(c19455e));
    }

    /* renamed from: o */
    public final Object m62754o() {
        Object objM62760v = m62760v();
        if (objM62760v != null) {
            return objM62760v;
        }
        if (C20174a.f59134a.m64619a() && mo62763y()) {
            return mo62758t();
        }
        Object objMo62755q = mo62755q(SequencesKt.map(CollectionsKt.asSequence(m62757s()), new Function1() { // from class: of.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC19650f.m62749p((InterfaceC22502c) obj);
            }
        }));
        return objMo62755q == null ? mo62758t() : objMo62755q;
    }

    /* renamed from: q */
    public abstract Object mo62755q(Sequence sequence);

    /* renamed from: r */
    public abstract boolean mo62756r();

    /* renamed from: s */
    public final List m62757s() {
        return (List) this.f57612a.getValue();
    }

    /* renamed from: t */
    public abstract Object mo62758t();

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (C19455e c19455e : mo62761w()) {
            sb2.append(c19455e.m62392a().getTypeName());
            sb2.append(" (");
            sb2.append(m62762x(c19455e));
            sb2.append("): ");
            sb2.append(m62753n(c19455e));
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            sb2.append('\n');
        }
        sb2.append("force (");
        String strM61451a = AbstractC19125c.m61451a(mo62759u());
        if (strM61451a == null) {
            strM61451a = getKey();
        }
        sb2.append(strM61451a);
        sb2.append("): ");
        sb2.append(m62760v());
        Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
        sb2.append('\n');
        sb2.append("default: ");
        sb2.append(mo62758t());
        Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
        sb2.append('\n');
        sb2.append("isDevInProgress: ");
        sb2.append(mo62763y());
        if (!mo62756r()) {
            sb2.append('\n');
            sb2.append("Reload app to apply changes!");
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public abstract InterfaceC19124b mo62759u();

    /* renamed from: v */
    public Object m62760v() {
        return mo62759u().mo61450a(getKey());
    }

    /* renamed from: w */
    public abstract List mo62761w();

    /* renamed from: x */
    public final String m62762x(C19455e c19455e) {
        String strM62390a = AbstractC19453c.m62390a(c19455e.m62392a());
        return strM62390a == null ? getKey() : strM62390a;
    }

    /* renamed from: y */
    public abstract boolean mo62763y();

    public AbstractC19650f() {
        this.f57612a = LazyKt.lazy(new Function0() { // from class: of.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC19650f.m62745h(this.f57606a);
            }
        });
    }
}
