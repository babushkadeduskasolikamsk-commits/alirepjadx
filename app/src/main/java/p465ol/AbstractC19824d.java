package p465ol;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.InterfaceC18512v1;

/* renamed from: ol.d */
/* loaded from: classes.dex */
public abstract class AbstractC19824d {

    /* renamed from: a */
    public final Object f58560a;

    /* renamed from: b */
    public a f58561b;

    /* renamed from: c */
    public InterfaceC18512v1 f58562c;

    /* renamed from: ol.d$a */
    public interface a {
        /* renamed from: a */
        void mo64032a(boolean z11);
    }

    public AbstractC19824d(Object obj) {
        this.f58560a = obj;
    }

    /* renamed from: a */
    public void m64046a() {
        InterfaceC18512v1 interfaceC18512v1 = this.f58562c;
        if (interfaceC18512v1 != null && interfaceC18512v1.isActive()) {
            InterfaceC18512v1 interfaceC18512v12 = this.f58562c;
            if (interfaceC18512v12 != null) {
                InterfaceC18512v1.a.m59396a(interfaceC18512v12, null, 1, null);
            }
            this.f58562c = null;
        }
        mo22134c(false);
    }

    /* renamed from: b */
    public final InterfaceC18512v1 m64047b() {
        return this.f58562c;
    }

    /* renamed from: c */
    public void mo22134c(boolean z11) {
        a aVar = this.f58561b;
        if (aVar != null) {
            aVar.mo64032a(z11);
        }
    }

    /* renamed from: d */
    public abstract void mo22135d();

    /* renamed from: e */
    public final void m64048e(a aVar) {
        this.f58561b = aVar;
    }

    /* renamed from: f */
    public final void m64049f(InterfaceC18512v1 interfaceC18512v1) {
        this.f58562c = interfaceC18512v1;
    }

    /* renamed from: g */
    public abstract void mo22136g();

    public /* synthetic */ AbstractC19824d(Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : obj);
    }
}
