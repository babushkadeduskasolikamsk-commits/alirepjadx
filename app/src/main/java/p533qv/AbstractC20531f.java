package p533qv;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p591rv.InterfaceC21305d;

/* renamed from: qv.f */
/* loaded from: classes.dex */
public abstract class AbstractC20531f extends AbstractC20535j implements InterfaceC21305d.a {

    /* renamed from: h */
    public Animatable f60360h;

    public AbstractC20531f(ImageView imageView) {
        super(imageView);
    }

    @Override // p591rv.InterfaceC21305d.a
    /* renamed from: b */
    public void mo65600b(Drawable drawable) {
        ((ImageView) this.f60363a).setImageDrawable(drawable);
    }

    @Override // p591rv.InterfaceC21305d.a
    /* renamed from: c */
    public Drawable mo65601c() {
        return ((ImageView) this.f60363a).getDrawable();
    }

    @Override // p533qv.AbstractC20535j, p533qv.AbstractC20526a, p533qv.InterfaceC20534i
    /* renamed from: d */
    public void mo31910d(Drawable drawable) {
        super.mo31910d(drawable);
        m65603r(null);
        mo65600b(drawable);
    }

    @Override // p533qv.AbstractC20535j, p533qv.AbstractC20526a, p533qv.InterfaceC20534i
    /* renamed from: e */
    public void mo28296e(Drawable drawable) {
        super.mo28296e(drawable);
        Animatable animatable = this.f60360h;
        if (animatable != null) {
            animatable.stop();
        }
        m65603r(null);
        mo65600b(drawable);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: f */
    public void mo28297f(Object obj, InterfaceC21305d interfaceC21305d) {
        if (interfaceC21305d == null || !interfaceC21305d.mo32747a(obj, this)) {
            m65603r(obj);
        } else {
            m65602p(obj);
        }
    }

    @Override // p533qv.AbstractC20526a, p533qv.InterfaceC20534i
    /* renamed from: i */
    public void mo31332i(Drawable drawable) {
        super.mo31332i(drawable);
        m65603r(null);
        mo65600b(drawable);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStart() {
        Animatable animatable = this.f60360h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStop() {
        Animatable animatable = this.f60360h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: p */
    public final void m65602p(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.f60360h = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f60360h = animatable;
        animatable.start();
    }

    /* renamed from: q */
    public abstract void mo50154q(Object obj);

    /* renamed from: r */
    public final void m65603r(Object obj) {
        mo50154q(obj);
        m65602p(obj);
    }
}
