package p675vf;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import p675vf.InterfaceC22495c;

/* renamed from: vf.d */
/* loaded from: classes.dex */
public final class C22496d implements InterfaceC22495c {

    /* renamed from: a */
    public final TypedArray f66821a;

    public C22496d(TypedArray wrapped) {
        Intrinsics.checkNotNullParameter(wrapped, "wrapped");
        this.f66821a = wrapped;
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: H0 */
    public int mo71782H0() {
        return this.f66821a.getIndexCount();
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: P1 */
    public int mo71783P1(int i11) {
        return this.f66821a.getIndex(i11);
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: Q */
    public Drawable mo71784Q(int i11) {
        return this.f66821a.getDrawable(i11);
    }

    @Override // p675vf.InterfaceC22495c, java.lang.AutoCloseable
    public void close() {
        InterfaceC22495c.a.m71793a(this);
    }

    @Override // p675vf.InterfaceC22495c
    public String getString(int i11) {
        return this.f66821a.getString(i11);
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: l */
    public void mo71786l() {
        this.f66821a.recycle();
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: m1 */
    public int mo71787m1(int i11, int i12) {
        return this.f66821a.getResourceId(i11, i12);
    }
}
