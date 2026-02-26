package p676vh;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p676vh.InterfaceC22504e;

/* renamed from: vh.d */
/* loaded from: classes.dex */
public final class C22503d implements InterfaceC22502c {

    /* renamed from: a */
    public final InterfaceC22506g f66826a;

    /* renamed from: b */
    public final InterfaceC22504e f66827b;

    /* renamed from: c */
    public boolean f66828c;

    /* renamed from: d */
    public Object f66829d;

    public C22503d(InterfaceC22506g remoteConfig, InterfaceC22504e request) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f66826a = remoteConfig;
        this.f66827b = request;
    }

    /* renamed from: a */
    public final Object m71816a() {
        return this.f66827b.mo71819a().mo21435a(this.f66826a);
    }

    /* renamed from: b */
    public final void m71817b() {
        InterfaceC22504e interfaceC22504e = this.f66827b;
        if (!(interfaceC22504e instanceof InterfaceC22504e.a)) {
            if (!(interfaceC22504e instanceof InterfaceC22504e.b)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        this.f66828c = false;
        InterfaceC22505f interfaceC22505fM71820b = ((InterfaceC22504e.a) interfaceC22504e).m71820b();
        if (interfaceC22505fM71820b != null) {
            interfaceC22505fM71820b.mo62739a(this);
        }
    }

    /* renamed from: c */
    public void m71818c(Object obj) {
        this.f66828c = true;
        this.f66829d = obj;
    }

    @Override // p676vh.InterfaceC22502c
    public String getKey() {
        return this.f66827b.getKey();
    }

    @Override // p676vh.InterfaceC22502c
    public Object getValue() {
        boolean z11 = this.f66828c;
        if (z11) {
            return this.f66829d;
        }
        if (z11) {
            throw new NoWhenBranchMatchedException();
        }
        m71818c(m71816a());
        return this.f66829d;
    }
}
