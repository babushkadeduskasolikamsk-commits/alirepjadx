package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.flexbox.b */
/* loaded from: classes4.dex */
public class C8892b {

    /* renamed from: e */
    public int f27817e;

    /* renamed from: f */
    public int f27818f;

    /* renamed from: g */
    public int f27819g;

    /* renamed from: h */
    public int f27820h;

    /* renamed from: i */
    public int f27821i;

    /* renamed from: j */
    public float f27822j;

    /* renamed from: k */
    public float f27823k;

    /* renamed from: l */
    public int f27824l;

    /* renamed from: m */
    public int f27825m;

    /* renamed from: o */
    public int f27827o;

    /* renamed from: p */
    public int f27828p;

    /* renamed from: a */
    public int f27813a = Integer.MAX_VALUE;

    /* renamed from: b */
    public int f27814b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f27815c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f27816d = Integer.MIN_VALUE;

    /* renamed from: n */
    public List f27826n = new ArrayList();

    /* renamed from: a */
    public int m33775a() {
        return this.f27819g;
    }

    /* renamed from: b */
    public int m33776b() {
        return this.f27820h;
    }

    /* renamed from: c */
    public int m33777c() {
        return this.f27820h - this.f27821i;
    }

    /* renamed from: d */
    public void m33778d(View view, int i11, int i12, int i13, int i14) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f27813a = Math.min(this.f27813a, (view.getLeft() - flexItem.mo33637n1()) - i11);
        this.f27814b = Math.min(this.f27814b, (view.getTop() - flexItem.mo33635i0()) - i12);
        this.f27815c = Math.max(this.f27815c, view.getRight() + flexItem.mo33631L1() + i13);
        this.f27816d = Math.max(this.f27816d, view.getBottom() + flexItem.mo33636k1() + i14);
    }
}
