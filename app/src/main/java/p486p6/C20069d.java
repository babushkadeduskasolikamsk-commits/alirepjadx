package p486p6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.C4025a;
import com.airbnb.lottie.utils.OffscreenLayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinVersion;
import p509q6.AbstractC20371a;
import p509q6.C20386p;
import p699w6.C22681c;

/* renamed from: p6.d */
/* loaded from: classes3.dex */
public class C20069d implements InterfaceC20070e, InterfaceC20078m, AbstractC20371a.b, KeyPathElement {

    /* renamed from: a */
    public final OffscreenLayer.C4024a f58863a;

    /* renamed from: b */
    public final RectF f58864b;

    /* renamed from: c */
    public final OffscreenLayer f58865c;

    /* renamed from: d */
    public final Matrix f58866d;

    /* renamed from: e */
    public final Path f58867e;

    /* renamed from: f */
    public final RectF f58868f;

    /* renamed from: g */
    public final String f58869g;

    /* renamed from: h */
    public final boolean f58870h;

    /* renamed from: i */
    public final List f58871i;

    /* renamed from: j */
    public final LottieDrawable f58872j;

    /* renamed from: k */
    public List f58873k;

    /* renamed from: l */
    public C20386p f58874l;

    public C20069d(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup, C3983i c3983i) {
        this(lottieDrawable, baseLayer, shapeGroup.getName(), shapeGroup.isHidden(), m64395c(lottieDrawable, c3983i, baseLayer, shapeGroup.getItems()), m64396d(shapeGroup.getItems()));
    }

    /* renamed from: c */
    public static List m64395c(LottieDrawable lottieDrawable, C3983i c3983i, BaseLayer baseLayer, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC20068c content = ((ContentModel) list.get(i11)).toContent(lottieDrawable, c3983i, baseLayer);
            if (content != null) {
                arrayList.add(content);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static AnimatableTransform m64396d(List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ContentModel contentModel = (ContentModel) list.get(i11);
            if (contentModel instanceof AnimatableTransform) {
                return (AnimatableTransform) contentModel;
            }
        }
        return null;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(Object obj, C22681c c22681c) {
        C20386p c20386p = this.f58874l;
        if (c20386p != null) {
            c20386p.m65271c(obj, c22681c);
        }
    }

    @Override // p486p6.InterfaceC20070e
    public void draw(Canvas canvas, Matrix matrix, int i11, C4025a c4025a) {
        if (this.f58870h) {
            return;
        }
        this.f58866d.set(matrix);
        C20386p c20386p = this.f58874l;
        if (c20386p != null) {
            this.f58866d.preConcat(c20386p.m65274f());
            i11 = (int) (((((this.f58874l.m65276h() == null ? 100 : ((Integer) this.f58874l.m65276h().mo65219h()).intValue()) / 100.0f) * i11) / 255.0f) * 255.0f);
        }
        boolean zM16642K = this.f58872j.m16642K();
        int i12 = KotlinVersion.MAX_COMPONENT_VALUE;
        boolean z11 = (zM16642K && m64400h() && i11 != 255) || (c4025a != null && this.f58872j.m16643L() && m64400h());
        if (!z11) {
            i12 = i11;
        }
        if (z11) {
            this.f58864b.set(0.0f, 0.0f, 0.0f, 0.0f);
            getBounds(this.f58864b, matrix, true);
            OffscreenLayer.C4024a c4024a = this.f58863a;
            c4024a.f13653a = i11;
            if (c4025a != null) {
                c4025a.m16833b(c4024a);
                c4025a = null;
            } else {
                c4024a.f13656d = null;
            }
            canvas = this.f58865c.m16825i(canvas, this.f58864b, this.f58863a);
        } else if (c4025a != null) {
            C4025a c4025a2 = new C4025a(c4025a);
            c4025a2.m16840i(i12);
            c4025a = c4025a2;
        }
        for (int size = this.f58871i.size() - 1; size >= 0; size--) {
            Object obj = this.f58871i.get(size);
            if (obj instanceof InterfaceC20070e) {
                ((InterfaceC20070e) obj).draw(canvas, this.f58866d, i12, c4025a);
            }
        }
        if (z11) {
            this.f58865c.m16821e();
        }
    }

    /* renamed from: e */
    public List m64397e() {
        return this.f58871i;
    }

    /* renamed from: f */
    public List m64398f() {
        if (this.f58873k == null) {
            this.f58873k = new ArrayList();
            for (int i11 = 0; i11 < this.f58871i.size(); i11++) {
                InterfaceC20068c interfaceC20068c = (InterfaceC20068c) this.f58871i.get(i11);
                if (interfaceC20068c instanceof InterfaceC20078m) {
                    this.f58873k.add((InterfaceC20078m) interfaceC20068c);
                }
            }
        }
        return this.f58873k;
    }

    /* renamed from: g */
    public Matrix m64399g() {
        C20386p c20386p = this.f58874l;
        if (c20386p != null) {
            return c20386p.m65274f();
        }
        this.f58866d.reset();
        return this.f58866d;
    }

    @Override // p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        this.f58866d.set(matrix);
        C20386p c20386p = this.f58874l;
        if (c20386p != null) {
            this.f58866d.preConcat(c20386p.m65274f());
        }
        this.f58868f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f58871i.size() - 1; size >= 0; size--) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) this.f58871i.get(size);
            if (interfaceC20068c instanceof InterfaceC20070e) {
                ((InterfaceC20070e) interfaceC20068c).getBounds(this.f58868f, this.f58866d, z11);
                rectF.union(this.f58868f);
            }
        }
    }

    @Override // p486p6.InterfaceC20068c
    public String getName() {
        return this.f58869g;
    }

    @Override // p486p6.InterfaceC20078m
    public Path getPath() {
        this.f58866d.reset();
        C20386p c20386p = this.f58874l;
        if (c20386p != null) {
            this.f58866d.set(c20386p.m65274f());
        }
        this.f58867e.reset();
        if (this.f58870h) {
            return this.f58867e;
        }
        for (int size = this.f58871i.size() - 1; size >= 0; size--) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) this.f58871i.get(size);
            if (interfaceC20068c instanceof InterfaceC20078m) {
                this.f58867e.addPath(((InterfaceC20078m) interfaceC20068c).getPath(), this.f58866d);
            }
        }
        return this.f58867e;
    }

    /* renamed from: h */
    public final boolean m64400h() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f58871i.size(); i12++) {
            if ((this.f58871i.get(i12) instanceof InterfaceC20070e) && (i11 = i11 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // p509q6.AbstractC20371a.b
    public void onValueChanged() {
        this.f58872j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i11, List list, KeyPath keyPath2) {
        if (keyPath.matches(getName(), i11) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.addKey(getName());
                if (keyPath.fullyResolvesTo(getName(), i11)) {
                    list.add(keyPath2.resolve(this));
                }
            }
            if (keyPath.propagateToChildren(getName(), i11)) {
                int iIncrementDepthBy = i11 + keyPath.incrementDepthBy(getName(), i11);
                for (int i12 = 0; i12 < this.f58871i.size(); i12++) {
                    InterfaceC20068c interfaceC20068c = (InterfaceC20068c) this.f58871i.get(i12);
                    if (interfaceC20068c instanceof KeyPathElement) {
                        ((KeyPathElement) interfaceC20068c).resolveKeyPath(keyPath, iIncrementDepthBy, list, keyPath2);
                    }
                }
            }
        }
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f58871i.size());
        arrayList.addAll(list);
        for (int size = this.f58871i.size() - 1; size >= 0; size--) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) this.f58871i.get(size);
            interfaceC20068c.setContents(arrayList, this.f58871i.subList(0, size));
            arrayList.add(interfaceC20068c);
        }
    }

    public C20069d(LottieDrawable lottieDrawable, BaseLayer baseLayer, String str, boolean z11, List list, AnimatableTransform animatableTransform) {
        this.f58863a = new OffscreenLayer.C4024a();
        this.f58864b = new RectF();
        this.f58865c = new OffscreenLayer();
        this.f58866d = new Matrix();
        this.f58867e = new Path();
        this.f58868f = new RectF();
        this.f58869g = str;
        this.f58872j = lottieDrawable;
        this.f58870h = z11;
        this.f58871i = list;
        if (animatableTransform != null) {
            C20386p c20386pCreateAnimation = animatableTransform.createAnimation();
            this.f58874l = c20386pCreateAnimation;
            c20386pCreateAnimation.m65269a(baseLayer);
            this.f58874l.m65270b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) list.get(size);
            if (interfaceC20068c instanceof InterfaceC20075j) {
                arrayList.add((InterfaceC20075j) interfaceC20068c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC20075j) arrayList.get(size2)).mo64410c(list.listIterator(list.size()));
        }
    }
}
