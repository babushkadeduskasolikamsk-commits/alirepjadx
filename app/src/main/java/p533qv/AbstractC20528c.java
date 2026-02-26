package p533qv;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.InterfaceC8445d;
import tv.AbstractC21946l;

/* renamed from: qv.c */
/* loaded from: classes4.dex */
public abstract class AbstractC20528c implements InterfaceC20534i {

    /* renamed from: a */
    public final int f60345a;

    /* renamed from: b */
    public final int f60346b;

    /* renamed from: c */
    public InterfaceC8445d f60347c;

    public AbstractC20528c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: a */
    public final InterfaceC8445d mo31909a() {
        return this.f60347c;
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: g */
    public final void mo31911g(InterfaceC8445d interfaceC8445d) {
        this.f60347c = interfaceC8445d;
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: h */
    public final void mo31912h(InterfaceC20533h interfaceC20533h) {
        interfaceC20533h.mo31815d(this.f60345a, this.f60346b);
    }

    public AbstractC20528c(int i11, int i12) {
        if (AbstractC21946l.m70076v(i11, i12)) {
            this.f60345a = i11;
            this.f60346b = i12;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i11 + " and height: " + i12);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStop() {
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: d */
    public void mo31910d(Drawable drawable) {
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: i */
    public void mo31332i(Drawable drawable) {
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: k */
    public final void mo31913k(InterfaceC20533h interfaceC20533h) {
    }
}
