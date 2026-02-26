package p486p6;

import android.graphics.Path;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;
import p509q6.AbstractC20371a;
import p509q6.C20383m;
import p669v6.AbstractC22416i;
import p699w6.C22681c;

/* renamed from: p6.r */
/* loaded from: classes3.dex */
public class C20083r implements InterfaceC20078m, AbstractC20371a.b, InterfaceC20076k {

    /* renamed from: b */
    public final String f58978b;

    /* renamed from: c */
    public final boolean f58979c;

    /* renamed from: d */
    public final LottieDrawable f58980d;

    /* renamed from: e */
    public final C20383m f58981e;

    /* renamed from: f */
    public boolean f58982f;

    /* renamed from: a */
    public final Path f58977a = new Path();

    /* renamed from: g */
    public final C20067b f58983g = new C20067b();

    public C20083r(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapePath shapePath) {
        this.f58978b = shapePath.getName();
        this.f58979c = shapePath.isHidden();
        this.f58980d = lottieDrawable;
        C20383m c20383mCreateAnimation = shapePath.getShapePath().createAnimation();
        this.f58981e = c20383mCreateAnimation;
        baseLayer.addAnimation(c20383mCreateAnimation);
        c20383mCreateAnimation.m65212a(this);
    }

    /* renamed from: c */
    private void m64423c() {
        this.f58982f = false;
        this.f58980d.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        if (obj == InterfaceC3992m0.f13491P) {
            this.f58981e.m65226o(c22681c);
        }
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58978b;
    }

    @Override // p486p6.InterfaceC20078m
    public Path getPath() {
        if (this.f58982f && !this.f58981e.m65222k()) {
            return this.f58977a;
        }
        this.f58977a.reset();
        if (this.f58979c) {
            this.f58982f = true;
            return this.f58977a;
        }
        Path path = (Path) this.f58981e.mo65219h();
        if (path == null) {
            return this.f58977a;
        }
        this.f58977a.set(path);
        this.f58977a.setFillType(Path.FillType.EVEN_ODD);
        this.f58983g.m64394b(this.f58977a);
        this.f58982f = true;
        return this.f58977a;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        m64423c();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // p486p6.InterfaceC20068c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setContents(java.util.List r6, java.util.List r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L3c
            java.lang.Object r1 = r6.get(r0)
            p6.c r1 = (p486p6.InterfaceC20068c) r1
            boolean r2 = r1 instanceof p486p6.C20086u
            if (r2 == 0) goto L26
            r2 = r1
            p6.u r2 = (p486p6.C20086u) r2
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r3 = r2.m64428g()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r4 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            p6.b r1 = r5.f58983g
            r1.m64393a(r2)
            r2.m64424c(r5)
            goto L39
        L26:
            boolean r2 = r1 instanceof p486p6.InterfaceC20084s
            if (r2 == 0) goto L39
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            p6.s r1 = (p486p6.InterfaceC20084s) r1
            r1.mo64420b(r5)
            r7.add(r1)
        L39:
            int r0 = r0 + 1
            goto L2
        L3c:
            q6.m r6 = r5.f58981e
            r6.m65261s(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p486p6.C20083r.setContents(java.util.List, java.util.List):void");
    }
}
