package com.airbnb.lottie.utils;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.airbnb.lottie.utils.OffscreenLayer;
import kotlin.KotlinVersion;
import p669v6.AbstractC22416i;
import p669v6.AbstractC22418k;

/* renamed from: com.airbnb.lottie.utils.a */
/* loaded from: classes3.dex */
public class C4025a {

    /* renamed from: a */
    public float f13657a;

    /* renamed from: b */
    public float f13658b;

    /* renamed from: c */
    public float f13659c;

    /* renamed from: d */
    public int f13660d;

    /* renamed from: e */
    public float[] f13661e = null;

    public C4025a(float f11, float f12, float f13, int i11) {
        this.f13657a = f11;
        this.f13658b = f12;
        this.f13659c = f13;
        this.f13660d = i11;
    }

    /* renamed from: a */
    public void m16832a(Paint paint) {
        if (Color.alpha(this.f13660d) > 0) {
            paint.setShadowLayer(Math.max(this.f13657a, Float.MIN_VALUE), this.f13658b, this.f13659c, this.f13660d);
        } else {
            paint.clearShadowLayer();
        }
    }

    /* renamed from: b */
    public void m16833b(OffscreenLayer.C4024a c4024a) {
        if (Color.alpha(this.f13660d) > 0) {
            c4024a.f13656d = this;
        } else {
            c4024a.f13656d = null;
        }
    }

    /* renamed from: c */
    public void m16834c(int i11, Paint paint) {
        int iM71531l = AbstractC22418k.m71531l(Color.alpha(this.f13660d), AbstractC22416i.m71510c(i11, 0, KotlinVersion.MAX_COMPONENT_VALUE));
        if (iM71531l <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f13657a, Float.MIN_VALUE), this.f13658b, this.f13659c, Color.argb(iM71531l, Color.red(this.f13660d), Color.green(this.f13660d), Color.blue(this.f13660d)));
        }
    }

    /* renamed from: d */
    public void m16835d(int i11, OffscreenLayer.C4024a c4024a) {
        C4025a c4025a = new C4025a(this);
        c4024a.f13656d = c4025a;
        c4025a.m16840i(i11);
    }

    /* renamed from: e */
    public int m16836e() {
        return this.f13660d;
    }

    /* renamed from: f */
    public float m16837f() {
        return this.f13658b;
    }

    /* renamed from: g */
    public float m16838g() {
        return this.f13659c;
    }

    /* renamed from: h */
    public float m16839h() {
        return this.f13657a;
    }

    /* renamed from: i */
    public void m16840i(int i11) {
        this.f13660d = Color.argb(Math.round((Color.alpha(this.f13660d) * AbstractC22416i.m71510c(i11, 0, KotlinVersion.MAX_COMPONENT_VALUE)) / 255.0f), Color.red(this.f13660d), Color.green(this.f13660d), Color.blue(this.f13660d));
    }

    /* renamed from: j */
    public boolean m16841j(C4025a c4025a) {
        return this.f13657a == c4025a.f13657a && this.f13658b == c4025a.f13658b && this.f13659c == c4025a.f13659c && this.f13660d == c4025a.f13660d;
    }

    /* renamed from: k */
    public void m16842k(Matrix matrix) {
        if (this.f13661e == null) {
            this.f13661e = new float[2];
        }
        float[] fArr = this.f13661e;
        fArr[0] = this.f13658b;
        fArr[1] = this.f13659c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f13661e;
        this.f13658b = fArr2[0];
        this.f13659c = fArr2[1];
        this.f13657a = matrix.mapRadius(this.f13657a);
    }

    public C4025a(C4025a c4025a) {
        this.f13657a = 0.0f;
        this.f13658b = 0.0f;
        this.f13659c = 0.0f;
        this.f13660d = 0;
        this.f13657a = c4025a.f13657a;
        this.f13658b = c4025a.f13658b;
        this.f13659c = c4025a.f13659c;
        this.f13660d = c4025a.f13660d;
    }
}
