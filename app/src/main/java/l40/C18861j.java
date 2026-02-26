package l40;

import com.google.firebase.installations.local.AbstractC12103b;
import i10.C15270j;

/* renamed from: l40.j */
/* loaded from: classes.dex */
public class C18861j implements InterfaceC18864m {

    /* renamed from: a */
    public final C15270j f55000a;

    public C18861j(C15270j c15270j) {
        this.f55000a = c15270j;
    }

    @Override // l40.InterfaceC18864m
    /* renamed from: a */
    public boolean mo60588a(Exception exc) {
        return false;
    }

    @Override // l40.InterfaceC18864m
    /* renamed from: b */
    public boolean mo60589b(AbstractC12103b abstractC12103b) {
        if (!abstractC12103b.m43574l() && !abstractC12103b.m43573k() && !abstractC12103b.m43571i()) {
            return false;
        }
        this.f55000a.m53171e(abstractC12103b.mo43556d());
        return true;
    }
}
