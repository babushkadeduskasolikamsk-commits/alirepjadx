package p180e7;

import p473ou.AbstractC19973c;
import p473ou.InterfaceC19972b;
import p498pu.C20288a;
import p532qu.AbstractC20523e;
import p532qu.InterfaceC20519a;

/* renamed from: e7.c */
/* loaded from: classes.dex */
public abstract class AbstractC14176c extends AbstractC19973c {

    /* renamed from: w */
    public C20288a f41918w;

    public AbstractC14176c(C20288a c20288a, int i11, InterfaceC19972b interfaceC19972b) {
        this(c20288a, i11, interfaceC19972b, false);
    }

    /* renamed from: A */
    public void m50141A() {
        m64227g(new C14174a());
    }

    @Override // p473ou.AbstractC19973c, p532qu.InterfaceC20520b
    /* renamed from: b */
    public void mo29985b(InterfaceC20519a interfaceC20519a) {
        super.mo29985b(interfaceC20519a);
        C20288a c20288a = this.f41918w;
        if (c20288a != null) {
            c20288a.m64949c(this);
        }
    }

    public AbstractC14176c(C20288a c20288a, int i11, InterfaceC19972b interfaceC19972b, boolean z11) {
        super(i11, interfaceC19972b, z11);
        this.f41918w = c20288a;
        if (c20288a != null) {
            c20288a.m64947a(this);
        }
        m64237r(AbstractC20523e.m65573a());
    }
}
