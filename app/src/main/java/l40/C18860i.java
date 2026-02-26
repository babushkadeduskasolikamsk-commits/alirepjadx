package l40;

import com.google.firebase.installations.local.AbstractC12103b;
import i10.C15270j;

/* renamed from: l40.i */
/* loaded from: classes.dex */
public class C18860i implements InterfaceC18864m {

    /* renamed from: a */
    public final C18865n f54998a;

    /* renamed from: b */
    public final C15270j f54999b;

    public C18860i(C18865n c18865n, C15270j c15270j) {
        this.f54998a = c18865n;
        this.f54999b = c15270j;
    }

    @Override // l40.InterfaceC18864m
    /* renamed from: a */
    public boolean mo60588a(Exception exc) {
        this.f54999b.m53170d(exc);
        return true;
    }

    @Override // l40.InterfaceC18864m
    /* renamed from: b */
    public boolean mo60589b(AbstractC12103b abstractC12103b) {
        if (!abstractC12103b.m43573k() || this.f54998a.m60601f(abstractC12103b)) {
            return false;
        }
        this.f54999b.m53169c(AbstractC18862k.m60590a().mo60583b(abstractC12103b.mo43554b()).mo60585d(abstractC12103b.mo43555c()).mo60584c(abstractC12103b.mo43560h()).mo60582a());
        return true;
    }
}
