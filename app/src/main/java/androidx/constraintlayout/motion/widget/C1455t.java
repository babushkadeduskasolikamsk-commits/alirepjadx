package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;
import p352k2.AbstractC17649d;

/* renamed from: androidx.constraintlayout.motion.widget.t */
/* loaded from: classes3.dex */
public class C1455t {

    /* renamed from: v */
    public static final float[][] f5187v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: w */
    public static final float[][] f5188w = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: m */
    public float f5201m;

    /* renamed from: n */
    public float f5202n;

    /* renamed from: o */
    public final MotionLayout f5203o;

    /* renamed from: a */
    public int f5189a = 0;

    /* renamed from: b */
    public int f5190b = 0;

    /* renamed from: c */
    public int f5191c = 0;

    /* renamed from: d */
    public int f5192d = -1;

    /* renamed from: e */
    public int f5193e = -1;

    /* renamed from: f */
    public int f5194f = -1;

    /* renamed from: g */
    public float f5195g = 0.5f;

    /* renamed from: h */
    public float f5196h = 0.5f;

    /* renamed from: i */
    public float f5197i = 0.0f;

    /* renamed from: j */
    public float f5198j = 1.0f;

    /* renamed from: k */
    public boolean f5199k = false;

    /* renamed from: l */
    public float[] f5200l = new float[2];

    /* renamed from: p */
    public float f5204p = 4.0f;

    /* renamed from: q */
    public float f5205q = 1.2f;

    /* renamed from: r */
    public boolean f5206r = true;

    /* renamed from: s */
    public float f5207s = 1.0f;

    /* renamed from: t */
    public int f5208t = 0;

    /* renamed from: u */
    public float f5209u = 10.0f;

    /* renamed from: androidx.constraintlayout.motion.widget.t$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.t$b */
    public class b implements NestedScrollView.InterfaceC1716c {
        public b() {
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC1716c
        /* renamed from: a */
        public void mo1329a(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        }
    }

    public C1455t(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f5203o = motionLayout;
        m5910c(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* renamed from: a */
    public float m5908a(float f11, float f12) {
        return (f11 * this.f5197i) + (f12 * this.f5198j);
    }

    /* renamed from: b */
    public final void m5909b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArray.getIndex(i11);
            if (index == AbstractC17649d.f52059I5) {
                this.f5192d = typedArray.getResourceId(index, this.f5192d);
            } else if (index == AbstractC17649d.f52067J5) {
                int i12 = typedArray.getInt(index, this.f5189a);
                this.f5189a = i12;
                float[] fArr = f5187v[i12];
                this.f5196h = fArr[0];
                this.f5195g = fArr[1];
            } else if (index == AbstractC17649d.f52389z5) {
                int i13 = typedArray.getInt(index, this.f5190b);
                this.f5190b = i13;
                float[] fArr2 = f5188w[i13];
                this.f5197i = fArr2[0];
                this.f5198j = fArr2[1];
            } else if (index == AbstractC17649d.f52027E5) {
                this.f5204p = typedArray.getFloat(index, this.f5204p);
            } else if (index == AbstractC17649d.f52019D5) {
                this.f5205q = typedArray.getFloat(index, this.f5205q);
            } else if (index == AbstractC17649d.f52035F5) {
                this.f5206r = typedArray.getBoolean(index, this.f5206r);
            } else if (index == AbstractC17649d.f51995A5) {
                this.f5207s = typedArray.getFloat(index, this.f5207s);
            } else if (index == AbstractC17649d.f52003B5) {
                this.f5209u = typedArray.getFloat(index, this.f5209u);
            } else if (index == AbstractC17649d.f52075K5) {
                this.f5193e = typedArray.getResourceId(index, this.f5193e);
            } else if (index == AbstractC17649d.f52051H5) {
                this.f5191c = typedArray.getInt(index, this.f5191c);
            } else if (index == AbstractC17649d.f52043G5) {
                this.f5208t = typedArray.getInteger(index, 0);
            } else if (index == AbstractC17649d.f52011C5) {
                this.f5194f = typedArray.getResourceId(index, 0);
            }
        }
    }

    /* renamed from: c */
    public final void m5910c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17649d.f52381y5);
        m5909b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public int m5911d() {
        return this.f5208t;
    }

    /* renamed from: e */
    public RectF m5912e(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i11 = this.f5194f;
        if (i11 == -1 || (viewFindViewById = viewGroup.findViewById(i11)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* renamed from: f */
    public float m5913f() {
        return this.f5205q;
    }

    /* renamed from: g */
    public float m5914g() {
        return this.f5204p;
    }

    /* renamed from: h */
    public boolean m5915h() {
        return this.f5206r;
    }

    /* renamed from: i */
    public float m5916i(float f11, float f12) throws Resources.NotFoundException {
        this.f5203o.m5687e0(this.f5192d, this.f5203o.getProgress(), this.f5196h, this.f5195g, this.f5200l);
        float f13 = this.f5197i;
        if (f13 != 0.0f) {
            float[] fArr = this.f5200l;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f11 * f13) / fArr[0];
        }
        float[] fArr2 = this.f5200l;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f12 * this.f5198j) / fArr2[1];
    }

    /* renamed from: j */
    public RectF m5917j(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i11 = this.f5193e;
        if (i11 == -1 || (viewFindViewById = viewGroup.findViewById(i11)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* renamed from: k */
    public int m5918k() {
        return this.f5193e;
    }

    /* renamed from: l */
    public void m5919l(MotionEvent motionEvent, MotionLayout.InterfaceC1432f interfaceC1432f, int i11, C1452q c1452q) throws Resources.NotFoundException {
        int i12;
        interfaceC1432f.mo5731m(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f5201m = motionEvent.getRawX();
            this.f5202n = motionEvent.getRawY();
            this.f5199k = false;
            return;
        }
        if (action == 1) {
            this.f5199k = false;
            interfaceC1432f.mo5734p(1000);
            float fMo5733o = interfaceC1432f.mo5733o();
            float fMo5732n = interfaceC1432f.mo5732n();
            float progress = this.f5203o.getProgress();
            int i13 = this.f5192d;
            if (i13 != -1) {
                this.f5203o.m5687e0(i13, progress, this.f5196h, this.f5195g, this.f5200l);
            } else {
                float fMin = Math.min(this.f5203o.getWidth(), this.f5203o.getHeight());
                float[] fArr = this.f5200l;
                fArr[1] = this.f5198j * fMin;
                fArr[0] = fMin * this.f5197i;
            }
            float f11 = this.f5197i;
            float[] fArr2 = this.f5200l;
            float f12 = f11 != 0.0f ? fMo5733o / fArr2[0] : fMo5732n / fArr2[1];
            float f13 = !Float.isNaN(f12) ? (f12 / 3.0f) + progress : progress;
            if (f13 == 0.0f || f13 == 1.0f || (i12 = this.f5191c) == 3) {
                if (0.0f >= f13 || 1.0f <= f13) {
                    this.f5203o.setState(MotionLayout.TransitionState.FINISHED);
                    return;
                }
                return;
            }
            this.f5203o.m5701s0(i12, ((double) f13) < 0.5d ? 0.0f : 1.0f, f12);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f5203o.setState(MotionLayout.TransitionState.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f5202n;
        float rawX = motionEvent.getRawX() - this.f5201m;
        if (Math.abs((this.f5197i * rawX) + (this.f5198j * rawY)) > this.f5209u || this.f5199k) {
            float progress2 = this.f5203o.getProgress();
            if (!this.f5199k) {
                this.f5199k = true;
                this.f5203o.setProgress(progress2);
            }
            int i14 = this.f5192d;
            if (i14 != -1) {
                this.f5203o.m5687e0(i14, progress2, this.f5196h, this.f5195g, this.f5200l);
            } else {
                float fMin2 = Math.min(this.f5203o.getWidth(), this.f5203o.getHeight());
                float[] fArr3 = this.f5200l;
                fArr3[1] = this.f5198j * fMin2;
                fArr3[0] = fMin2 * this.f5197i;
            }
            float f14 = this.f5197i;
            float[] fArr4 = this.f5200l;
            if (Math.abs(((f14 * fArr4[0]) + (this.f5198j * fArr4[1])) * this.f5207s) < 0.01d) {
                float[] fArr5 = this.f5200l;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float fMax = Math.max(Math.min(progress2 + (this.f5197i != 0.0f ? rawX / this.f5200l[0] : rawY / this.f5200l[1]), 1.0f), 0.0f);
            if (fMax != this.f5203o.getProgress()) {
                this.f5203o.setProgress(fMax);
                interfaceC1432f.mo5734p(1000);
                this.f5203o.f4963z = this.f5197i != 0.0f ? interfaceC1432f.mo5733o() / this.f5200l[0] : interfaceC1432f.mo5732n() / this.f5200l[1];
            } else {
                this.f5203o.f4963z = 0.0f;
            }
            this.f5201m = motionEvent.getRawX();
            this.f5202n = motionEvent.getRawY();
        }
    }

    /* renamed from: m */
    public void m5920m(float f11, float f12) throws Resources.NotFoundException {
        float progress = this.f5203o.getProgress();
        if (!this.f5199k) {
            this.f5199k = true;
            this.f5203o.setProgress(progress);
        }
        this.f5203o.m5687e0(this.f5192d, progress, this.f5196h, this.f5195g, this.f5200l);
        float f13 = this.f5197i;
        float[] fArr = this.f5200l;
        if (Math.abs((f13 * fArr[0]) + (this.f5198j * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f5200l;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f14 = this.f5197i;
        float fMax = Math.max(Math.min(progress + (f14 != 0.0f ? (f11 * f14) / this.f5200l[0] : (f12 * this.f5198j) / this.f5200l[1]), 1.0f), 0.0f);
        if (fMax != this.f5203o.getProgress()) {
            this.f5203o.setProgress(fMax);
        }
    }

    /* renamed from: n */
    public void m5921n(float f11, float f12) throws Resources.NotFoundException {
        this.f5199k = false;
        float progress = this.f5203o.getProgress();
        this.f5203o.m5687e0(this.f5192d, progress, this.f5196h, this.f5195g, this.f5200l);
        float f13 = this.f5197i;
        float[] fArr = this.f5200l;
        float f14 = f13 != 0.0f ? (f11 * f13) / fArr[0] : (f12 * this.f5198j) / fArr[1];
        if (!Float.isNaN(f14)) {
            progress += f14 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z11 = progress != 1.0f;
            int i11 = this.f5191c;
            if ((i11 != 3) && z11) {
                this.f5203o.m5701s0(i11, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f14);
            }
        }
    }

    /* renamed from: o */
    public void m5922o(float f11, float f12) {
        this.f5201m = f11;
        this.f5202n = f12;
    }

    /* renamed from: p */
    public void m5923p(boolean z11) {
        if (z11) {
            float[][] fArr = f5188w;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f5187v;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f5188w;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f5187v;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = f5187v[this.f5189a];
        this.f5196h = fArr5[0];
        this.f5195g = fArr5[1];
        float[] fArr6 = f5188w[this.f5190b];
        this.f5197i = fArr6[0];
        this.f5198j = fArr6[1];
    }

    /* renamed from: q */
    public void m5924q(float f11, float f12) {
        this.f5201m = f11;
        this.f5202n = f12;
        this.f5199k = false;
    }

    /* renamed from: r */
    public void m5925r() {
        View viewFindViewById;
        int i11 = this.f5192d;
        if (i11 != -1) {
            viewFindViewById = this.f5203o.findViewById(i11);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + AbstractC1436a.m5745b(this.f5203o.getContext(), this.f5192d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.setOnScrollChangeListener(new b());
        }
    }

    public String toString() {
        return this.f5197i + " , " + this.f5198j;
    }
}
