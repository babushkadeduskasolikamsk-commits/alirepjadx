package ck;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.InterfaceC18526z;
import summer.InterfaceC21604a;
import summer.InterfaceC21632g;
import summer.arch.AbstractC21607a;

/* renamed from: ck.a */
/* loaded from: classes4.dex */
public abstract class AbstractC3706a extends AbstractC21607a implements InterfaceC18448n0, InterfaceC21632g, InterfaceC21604a {

    /* renamed from: f */
    public final InterfaceC18526z f12633f;

    /* renamed from: g */
    public final CoroutineContext f12634g;

    public AbstractC3706a() {
        InterfaceC18526z interfaceC18526zM59144b = AbstractC18450n2.m59144b(null, 1, null);
        this.f12633f = interfaceC18526zM59144b;
        this.f12634g = C18527z0.m59438c().plus(interfaceC18526zM59144b);
    }

    @Override // kotlinx.coroutines.InterfaceC18448n0
    /* renamed from: D0 */
    public CoroutineContext mo10269D0() {
        return this.f12634g;
    }

    @Override // androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        InterfaceC18512v1.a.m59396a(this.f12633f, null, 1, null);
    }
}
