package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.C1392h0;
import androidx.collection.C1399m;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22416i;
import p669v6.AbstractC22418k;

/* renamed from: com.airbnb.lottie.i */
/* loaded from: classes3.dex */
public class C3983i {

    /* renamed from: c */
    public Map f13445c;

    /* renamed from: d */
    public Map f13446d;

    /* renamed from: e */
    public float f13447e;

    /* renamed from: f */
    public Map f13448f;

    /* renamed from: g */
    public List f13449g;

    /* renamed from: h */
    public C1392h0 f13450h;

    /* renamed from: i */
    public C1399m f13451i;

    /* renamed from: j */
    public List f13452j;

    /* renamed from: k */
    public Rect f13453k;

    /* renamed from: l */
    public float f13454l;

    /* renamed from: m */
    public float f13455m;

    /* renamed from: n */
    public float f13456n;

    /* renamed from: o */
    public boolean f13457o;

    /* renamed from: q */
    public int f13459q;

    /* renamed from: r */
    public int f13460r;

    /* renamed from: a */
    public final C4016q0 f13443a = new C4016q0();

    /* renamed from: b */
    public final HashSet f13444b = new HashSet();

    /* renamed from: p */
    public int f13458p = 0;

    /* renamed from: a */
    public void m16684a(String str) {
        AbstractC22411d.m71478c(str);
        this.f13444b.add(str);
    }

    /* renamed from: b */
    public Rect m16685b() {
        return this.f13453k;
    }

    /* renamed from: c */
    public C1392h0 m16686c() {
        return this.f13450h;
    }

    /* renamed from: d */
    public float m16687d() {
        return (long) ((m16688e() / this.f13456n) * 1000.0f);
    }

    /* renamed from: e */
    public float m16688e() {
        return this.f13455m - this.f13454l;
    }

    /* renamed from: f */
    public float m16689f() {
        return this.f13455m;
    }

    /* renamed from: g */
    public Map m16690g() {
        return this.f13448f;
    }

    /* renamed from: h */
    public float m16691h(float f11) {
        return AbstractC22416i.m71516i(this.f13454l, this.f13455m, f11);
    }

    /* renamed from: i */
    public float m16692i() {
        return this.f13456n;
    }

    /* renamed from: j */
    public Map m16693j() {
        float fM71524e = AbstractC22418k.m71524e();
        if (fM71524e != this.f13447e) {
            for (Map.Entry entry : this.f13446d.entrySet()) {
                this.f13446d.put((String) entry.getKey(), ((C3984i0) entry.getValue()).m16706a(this.f13447e / fM71524e));
            }
        }
        this.f13447e = fM71524e;
        return this.f13446d;
    }

    /* renamed from: k */
    public List m16694k() {
        return this.f13452j;
    }

    /* renamed from: l */
    public Marker m16695l(String str) {
        int size = this.f13449g.size();
        for (int i11 = 0; i11 < size; i11++) {
            Marker marker = (Marker) this.f13449g.get(i11);
            if (marker.matchesName(str)) {
                return marker;
            }
        }
        return null;
    }

    /* renamed from: m */
    public int m16696m() {
        return this.f13458p;
    }

    /* renamed from: n */
    public C4016q0 m16697n() {
        return this.f13443a;
    }

    /* renamed from: o */
    public List m16698o(String str) {
        return (List) this.f13445c.get(str);
    }

    /* renamed from: p */
    public float m16699p() {
        return this.f13454l;
    }

    /* renamed from: q */
    public boolean m16700q() {
        return this.f13457o;
    }

    /* renamed from: r */
    public void m16701r(int i11) {
        this.f13458p += i11;
    }

    /* renamed from: s */
    public void m16702s(Rect rect, float f11, float f12, float f13, List list, C1399m c1399m, Map map, Map map2, float f14, C1392h0 c1392h0, Map map3, List list2, int i11, int i12) {
        this.f13453k = rect;
        this.f13454l = f11;
        this.f13455m = f12;
        this.f13456n = f13;
        this.f13452j = list;
        this.f13451i = c1399m;
        this.f13445c = map;
        this.f13446d = map2;
        this.f13447e = f14;
        this.f13450h = c1392h0;
        this.f13448f = map3;
        this.f13449g = list2;
        this.f13459q = i11;
        this.f13460r = i12;
    }

    /* renamed from: t */
    public Layer m16703t(long j11) {
        return (Layer) this.f13451i.m5562f(j11);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f13452j.iterator();
        while (it.hasNext()) {
            sb2.append(((Layer) it.next()).toString("\t"));
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public void m16704u(boolean z11) {
        this.f13457o = z11;
    }

    /* renamed from: v */
    public void m16705v(boolean z11) {
        this.f13443a.m16812b(z11);
    }
}
