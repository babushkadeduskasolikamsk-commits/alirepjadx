package coil.util;

import coil.size.AbstractC3809c;
import coil.size.C3813g;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: coil.util.q */
/* loaded from: classes3.dex */
public final class C3833q extends AbstractC3830n {

    /* renamed from: a */
    public static final a f13130a = new a(null);

    /* renamed from: coil.util.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C3833q(InterfaceC3834r interfaceC3834r) {
        super(null);
    }

    @Override // coil.util.AbstractC3830n
    /* renamed from: a */
    public boolean mo16561a(C3813g c3813g) {
        AbstractC3809c abstractC3809cM16491d = c3813g.m16491d();
        if ((abstractC3809cM16491d instanceof AbstractC3809c.a ? ((AbstractC3809c.a) abstractC3809cM16491d).f13091a : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        AbstractC3809c abstractC3809cM16490c = c3813g.m16490c();
        return (abstractC3809cM16490c instanceof AbstractC3809c.a ? ((AbstractC3809c.a) abstractC3809cM16490c).f13091a : Integer.MAX_VALUE) > 100;
    }

    @Override // coil.util.AbstractC3830n
    /* renamed from: b */
    public boolean mo16562b() {
        return C3829m.f13119a.m16560b(null);
    }
}
