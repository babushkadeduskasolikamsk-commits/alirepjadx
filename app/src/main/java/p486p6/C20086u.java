package p486p6;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;
import p509q6.AbstractC20371a;
import p509q6.C20374d;

/* renamed from: p6.u */
/* loaded from: classes3.dex */
public class C20086u implements InterfaceC20068c, AbstractC20371a.b {

    /* renamed from: a */
    public final String f58989a;

    /* renamed from: b */
    public final boolean f58990b;

    /* renamed from: c */
    public final List f58991c = new ArrayList();

    /* renamed from: d */
    public final ShapeTrimPath.Type f58992d;

    /* renamed from: e */
    public final AbstractC20371a f58993e;

    /* renamed from: f */
    public final AbstractC20371a f58994f;

    /* renamed from: g */
    public final AbstractC20371a f58995g;

    public C20086u(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        this.f58989a = shapeTrimPath.getName();
        this.f58990b = shapeTrimPath.isHidden();
        this.f58992d = shapeTrimPath.getType();
        C20374d c20374dCreateAnimation = shapeTrimPath.getStart().createAnimation();
        this.f58993e = c20374dCreateAnimation;
        C20374d c20374dCreateAnimation2 = shapeTrimPath.getEnd().createAnimation();
        this.f58994f = c20374dCreateAnimation2;
        C20374d c20374dCreateAnimation3 = shapeTrimPath.getOffset().createAnimation();
        this.f58995g = c20374dCreateAnimation3;
        baseLayer.addAnimation(c20374dCreateAnimation);
        baseLayer.addAnimation(c20374dCreateAnimation2);
        baseLayer.addAnimation(c20374dCreateAnimation3);
        c20374dCreateAnimation.m65212a(this);
        c20374dCreateAnimation2.m65212a(this);
        c20374dCreateAnimation3.m65212a(this);
    }

    /* renamed from: c */
    public void m64424c(AbstractC20371a.b bVar) {
        this.f58991c.add(bVar);
    }

    /* renamed from: d */
    public AbstractC20371a m64425d() {
        return this.f58994f;
    }

    /* renamed from: e */
    public AbstractC20371a m64426e() {
        return this.f58995g;
    }

    /* renamed from: f */
    public AbstractC20371a m64427f() {
        return this.f58993e;
    }

    /* renamed from: g */
    public ShapeTrimPath.Type m64428g() {
        return this.f58992d;
    }

    /* renamed from: h */
    public boolean m64429h() {
        return this.f58990b;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        for (int i11 = 0; i11 < this.f58991c.size(); i11++) {
            ((AbstractC20371a.b) this.f58991c.get(i11)).onValueChanged();
        }
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
    }
}
