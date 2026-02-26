package uy;

import com.fusion.C8775g;
import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.nodes.attribute.C8817g;
import kotlin.jvm.internal.Intrinsics;
import p536qy.AbstractC20555a;
import p592rx.C21316g;

/* renamed from: uy.f */
/* loaded from: classes.dex */
public final class C22302f {

    /* renamed from: a */
    public final InterfaceC8820b f66335a;

    /* renamed from: b */
    public final C21316g f66336b;

    /* renamed from: c */
    public final C8817g f66337c;

    /* renamed from: d */
    public final AbstractC20555a f66338d;

    public C22302f(InterfaceC8820b eventAttr, C21316g attributeId, C8817g contextScope, AbstractC20555a atomNodeFactory) {
        Intrinsics.checkNotNullParameter(eventAttr, "eventAttr");
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        Intrinsics.checkNotNullParameter(contextScope, "contextScope");
        Intrinsics.checkNotNullParameter(atomNodeFactory, "atomNodeFactory");
        this.f66335a = eventAttr;
        this.f66336b = attributeId;
        this.f66337c = contextScope;
        this.f66338d = atomNodeFactory;
    }

    /* renamed from: b */
    public final void m71179b() {
        m71181d(this.f66337c.m33172b());
    }

    /* renamed from: c */
    public final void m71180c(Object obj) {
        m71181d(FusionScope.f27302j.m33138b(this.f66337c.m33172b(), obj));
    }

    /* renamed from: d */
    public final void m71181d(FusionScope fusionScope) {
        FusionContext fusionContextM33171a = this.f66337c.m33171a();
        C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
        try {
            this.f66335a.mo33178a(fusionContextM33171a, fusionScope);
            c8775gM32936b.m32932f();
        } finally {
            c8775gM32936b.m32930a();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22302f)) {
            return false;
        }
        C22302f c22302f = (C22302f) obj;
        return Intrinsics.areEqual(this.f66335a, c22302f.f66335a) && Intrinsics.areEqual(this.f66336b, c22302f.f66336b) && Intrinsics.areEqual(this.f66337c, c22302f.f66337c) && Intrinsics.areEqual(this.f66338d, c22302f.f66338d);
    }

    public int hashCode() {
        return (((((this.f66335a.hashCode() * 31) + this.f66336b.hashCode()) * 31) + this.f66337c.hashCode()) * 31) + this.f66338d.hashCode();
    }

    public String toString() {
        return "FusionEvent(eventAttr=" + this.f66335a + ", attributeId=" + this.f66336b + ", contextScope=" + this.f66337c + ", atomNodeFactory=" + this.f66338d + ")";
    }
}
