package p486p6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.C4025a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p509q6.AbstractC20371a;
import p509q6.C20374d;
import p509q6.C20386p;
import p669v6.AbstractC22416i;
import p699w6.C22681c;

/* renamed from: p6.p */
/* loaded from: classes3.dex */
public class C20081p implements InterfaceC20070e, InterfaceC20078m, InterfaceC20075j, AbstractC20371a.b, InterfaceC20076k {

    /* renamed from: a */
    public final Matrix f58963a = new Matrix();

    /* renamed from: b */
    public final Path f58964b = new Path();

    /* renamed from: c */
    public final LottieDrawable f58965c;

    /* renamed from: d */
    public final BaseLayer f58966d;

    /* renamed from: e */
    public final String f58967e;

    /* renamed from: f */
    public final boolean f58968f;

    /* renamed from: g */
    public final AbstractC20371a f58969g;

    /* renamed from: h */
    public final AbstractC20371a f58970h;

    /* renamed from: i */
    public final C20386p f58971i;

    /* renamed from: j */
    public C20069d f58972j;

    public C20081p(LottieDrawable lottieDrawable, BaseLayer baseLayer, Repeater repeater) {
        this.f58965c = lottieDrawable;
        this.f58966d = baseLayer;
        this.f58967e = repeater.getName();
        this.f58968f = repeater.isHidden();
        C20374d c20374dCreateAnimation = repeater.getCopies().createAnimation();
        this.f58969g = c20374dCreateAnimation;
        baseLayer.addAnimation(c20374dCreateAnimation);
        c20374dCreateAnimation.m65212a(this);
        C20374d c20374dCreateAnimation2 = repeater.getOffset().createAnimation();
        this.f58970h = c20374dCreateAnimation2;
        baseLayer.addAnimation(c20374dCreateAnimation2);
        c20374dCreateAnimation2.m65212a(this);
        C20386p c20386pCreateAnimation = repeater.getTransform().createAnimation();
        this.f58971i = c20386pCreateAnimation;
        c20386pCreateAnimation.m65269a(baseLayer);
        c20386pCreateAnimation.m65270b(this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        if (this.f58971i.m65271c(obj, c22681c)) {
            return;
        }
        if (obj == InterfaceC3992m0.f13512u) {
            this.f58969g.m65226o(c22681c);
        } else if (obj == InterfaceC3992m0.f13513v) {
            this.f58970h.m65226o(c22681c);
        }
    }

    @Override // p486p6.InterfaceC20075j
    /* renamed from: c */
    public void mo64410c(ListIterator listIterator) {
        if (this.f58972j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((InterfaceC20068c) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f58972j = new C20069d(this.f58965c, this.f58966d, "Repeater", this.f58968f, arrayList, null);
    }

    @Override // p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, C4025a c4025a) {
        float fFloatValue = ((Float) this.f58969g.mo65219h()).floatValue();
        float fFloatValue2 = ((Float) this.f58970h.mo65219h()).floatValue();
        float fFloatValue3 = ((Float) this.f58971i.m65277i().mo65219h()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.f58971i.m65273e().mo65219h()).floatValue() / 100.0f;
        for (int i12 = ((int) fFloatValue) - 1; i12 >= 0; i12--) {
            this.f58963a.set(matrix);
            float f11 = i12;
            this.f58963a.preConcat(this.f58971i.m65275g(f11 + fFloatValue2));
            this.f58972j.draw(canvas, this.f58963a, (int) (i11 * AbstractC22416i.m71516i(fFloatValue3, fFloatValue4, f11 / fFloatValue)), c4025a);
        }
    }

    @Override // p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        this.f58972j.getBounds(rectF, matrix, z11);
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58967e;
    }

    @Override // p486p6.InterfaceC20078m
    public Path getPath() {
        Path path = this.f58972j.getPath();
        this.f58964b.reset();
        float fFloatValue = ((Float) this.f58969g.mo65219h()).floatValue();
        float fFloatValue2 = ((Float) this.f58970h.mo65219h()).floatValue();
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f58963a.set(this.f58971i.m65275g(i11 + fFloatValue2));
            this.f58964b.addPath(path, this.f58963a);
        }
        return this.f58964b;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        this.f58965c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, this);
        for (int i12 = 0; i12 < this.f58972j.m64397e().size(); i12++) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) this.f58972j.m64397e().get(i12);
            if (interfaceC20068c instanceof InterfaceC20076k) {
                AbstractC22416i.m71518k(keyPath, i11, list, keyPath2, (InterfaceC20076k) interfaceC20068c);
            }
        }
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
        this.f58972j.setContents(list, list2);
    }
}
