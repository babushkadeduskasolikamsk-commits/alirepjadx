package p591rv;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import p591rv.InterfaceC21305d;

/* renamed from: rv.b */
/* loaded from: classes4.dex */
public class C21303b implements InterfaceC21305d {

    /* renamed from: a */
    public final int f63242a;

    /* renamed from: b */
    public final boolean f63243b;

    public C21303b(int i11, boolean z11) {
        this.f63242a = i11;
        this.f63243b = z11;
    }

    @Override // p591rv.InterfaceC21305d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo32747a(Drawable drawable, InterfaceC21305d.a aVar) {
        Drawable drawableMo65601c = aVar.mo65601c();
        if (drawableMo65601c == null) {
            drawableMo65601c = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableMo65601c, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f63243b);
        transitionDrawable.startTransition(this.f63242a);
        aVar.mo65600b(transitionDrawable);
        return true;
    }
}
