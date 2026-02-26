package kw;

import com.fusion.nodes.attribute.C8812b;
import com.fusion.nodes.attribute.C8815e;
import com.fusion.nodes.attribute.C8819i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p400lw.AbstractC18990d;
import p400lw.AbstractC18993g;
import p400lw.C18989c;

/* renamed from: kw.d */
/* loaded from: classes.dex */
public final class C18794d {

    /* renamed from: a */
    public final C18989c f54423a = new C18989c();

    /* renamed from: b */
    public Set f54424b = new LinkedHashSet();

    /* renamed from: c */
    public C8815e f54425c;

    /* renamed from: a */
    public final void m60473a(AbstractC18993g.b... bVarArr) {
        AbstractC18990d.m60934a((AbstractC18993g.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        ArrayList arrayList = new ArrayList();
        for (AbstractC18993g.b bVar : bVarArr) {
            CollectionsKt.addAll(arrayList, bVar.m60947b());
        }
        Iterator it = CollectionsKt.toSet(arrayList).iterator();
        while (it.hasNext()) {
            ((C8819i) it.next()).m33177b();
        }
    }

    /* renamed from: b */
    public final C8812b m60474b() {
        C8815e c8815e = this.f54425c;
        if (c8815e != null) {
            return c8815e.m33167g();
        }
        return null;
    }

    /* renamed from: c */
    public final C18989c m60475c() {
        return this.f54423a;
    }

    /* renamed from: d */
    public final boolean m60476d() {
        return this.f54423a.m60917g() || !this.f54424b.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final boolean m60477e() {
        AbstractC18993g abstractC18993gM60916f = this.f54423a.m60916f();
        AbstractC18993g.b bVarM60481i = m60481i();
        this.f54423a.m60912b();
        if (!(abstractC18993gM60916f instanceof AbstractC18993g.b)) {
            return false;
        }
        m60473a(abstractC18993gM60916f, bVarM60481i);
        return true;
    }

    /* renamed from: f */
    public final Object m60478f(Function0 eval) {
        Intrinsics.checkNotNullParameter(eval, "eval");
        C18989c c18989c = this.f54423a;
        c18989c.m60921k(c18989c.m60914d() + 1);
        Object objInvoke = eval.invoke();
        this.f54423a.m60921k(r0.m60914d() - 1);
        return objInvoke;
    }

    /* renamed from: g */
    public final void m60479g(C8819i callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f54424b.add(callback);
    }

    /* renamed from: h */
    public final void m60480h(C8815e watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        this.f54423a.m60919i(watcher);
    }

    /* renamed from: i */
    public final AbstractC18993g.b m60481i() {
        if (this.f54424b.isEmpty()) {
            return AbstractC18993g.b.f55357c.m60949a();
        }
        Set set = this.f54424b;
        this.f54424b = new LinkedHashSet();
        return new AbstractC18993g.b(set, CollectionsKt.emptyList());
    }

    /* renamed from: j */
    public final Object m60482j(C8815e watcher, Function0 eval) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        Intrinsics.checkNotNullParameter(eval, "eval");
        this.f54423a.m60922l(watcher);
        C8815e c8815e = this.f54425c;
        if (c8815e != null && c8815e != watcher) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f54425c = watcher;
        Object objInvoke = eval.invoke();
        this.f54425c = null;
        this.f54423a.m60913c(watcher);
        return objInvoke;
    }
}
