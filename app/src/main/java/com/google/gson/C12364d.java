package com.google.gson;

import com.google.gson.internal.AbstractC12380a;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.AbstractC12443a;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.gson.d */
/* loaded from: classes.dex */
public final class C12364d {

    /* renamed from: a */
    public Excluder f37145a = Excluder.f37180g;

    /* renamed from: b */
    public LongSerializationPolicy f37146b = LongSerializationPolicy.DEFAULT;

    /* renamed from: c */
    public InterfaceC12363c f37147c = FieldNamingPolicy.IDENTITY;

    /* renamed from: d */
    public final Map f37148d = new HashMap();

    /* renamed from: e */
    public final List f37149e = new ArrayList();

    /* renamed from: f */
    public final List f37150f = new ArrayList();

    /* renamed from: g */
    public boolean f37151g = false;

    /* renamed from: h */
    public String f37152h = Gson.f37112z;

    /* renamed from: i */
    public int f37153i = 2;

    /* renamed from: j */
    public int f37154j = 2;

    /* renamed from: k */
    public boolean f37155k = false;

    /* renamed from: l */
    public boolean f37156l = false;

    /* renamed from: m */
    public boolean f37157m = true;

    /* renamed from: n */
    public boolean f37158n = false;

    /* renamed from: o */
    public boolean f37159o = false;

    /* renamed from: p */
    public boolean f37160p = false;

    /* renamed from: q */
    public boolean f37161q = true;

    /* renamed from: r */
    public InterfaceC12449o f37162r = Gson.f37110B;

    /* renamed from: s */
    public InterfaceC12449o f37163s = Gson.f37111C;

    /* renamed from: t */
    public final LinkedList f37164t = new LinkedList();

    /* renamed from: a */
    public C12364d m44616a(InterfaceC12361a interfaceC12361a) {
        Objects.requireNonNull(interfaceC12361a);
        this.f37145a = this.f37145a.m44681r(interfaceC12361a, true, false);
        return this;
    }

    /* renamed from: b */
    public final void m44617b(String str, int i11, int i12, List list) {
        InterfaceC12450p interfaceC12450pM44705b;
        InterfaceC12450p interfaceC12450pM44705b2;
        boolean z11 = AbstractC12443a.f37403a;
        InterfaceC12450p interfaceC12450pM44704a = null;
        if (str != null && !str.trim().isEmpty()) {
            interfaceC12450pM44705b = DefaultDateTypeAdapter.AbstractC12385b.f37242b.m44705b(str);
            if (z11) {
                interfaceC12450pM44704a = AbstractC12443a.f37405c.m44705b(str);
                interfaceC12450pM44705b2 = AbstractC12443a.f37404b.m44705b(str);
            } else {
                interfaceC12450pM44705b2 = null;
            }
        } else {
            if (i11 == 2 || i12 == 2) {
                return;
            }
            InterfaceC12450p interfaceC12450pM44704a2 = DefaultDateTypeAdapter.AbstractC12385b.f37242b.m44704a(i11, i12);
            if (z11) {
                interfaceC12450pM44704a = AbstractC12443a.f37405c.m44704a(i11, i12);
                InterfaceC12450p interfaceC12450pM44704a3 = AbstractC12443a.f37404b.m44704a(i11, i12);
                interfaceC12450pM44705b = interfaceC12450pM44704a2;
                interfaceC12450pM44705b2 = interfaceC12450pM44704a3;
            } else {
                interfaceC12450pM44705b = interfaceC12450pM44704a2;
                interfaceC12450pM44705b2 = null;
            }
        }
        list.add(interfaceC12450pM44705b);
        if (z11) {
            list.add(interfaceC12450pM44704a);
            list.add(interfaceC12450pM44705b2);
        }
    }

    /* renamed from: c */
    public Gson m44618c() {
        ArrayList arrayList = new ArrayList(this.f37149e.size() + this.f37150f.size() + 3);
        arrayList.addAll(this.f37149e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f37150f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m44617b(this.f37152h, this.f37153i, this.f37154j, arrayList);
        return new Gson(this.f37145a, this.f37147c, new HashMap(this.f37148d), this.f37151g, this.f37155k, this.f37159o, this.f37157m, this.f37158n, this.f37160p, this.f37156l, this.f37161q, this.f37146b, this.f37152h, this.f37153i, this.f37154j, new ArrayList(this.f37149e), new ArrayList(this.f37150f), arrayList, this.f37162r, this.f37163s, new ArrayList(this.f37164t));
    }

    /* renamed from: d */
    public C12364d m44619d() {
        this.f37145a = this.f37145a.m44674j();
        return this;
    }

    /* renamed from: e */
    public C12364d m44620e(Type type, Object obj) {
        Objects.requireNonNull(type);
        boolean z11 = obj instanceof InterfaceC12448n;
        AbstractC12380a.m44688a(z11 || (obj instanceof InterfaceC12372h) || (obj instanceof InterfaceC12365e) || (obj instanceof TypeAdapter));
        if (obj instanceof InterfaceC12365e) {
            this.f37148d.put(type, (InterfaceC12365e) obj);
        }
        if (z11 || (obj instanceof InterfaceC12372h)) {
            this.f37149e.add(TreeTypeAdapter.m44738h(TypeToken.m44861b(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f37149e.add(TypeAdapters.m44741a(TypeToken.m44861b(type), (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: f */
    public C12364d m44621f(InterfaceC12450p interfaceC12450p) {
        Objects.requireNonNull(interfaceC12450p);
        this.f37149e.add(interfaceC12450p);
        return this;
    }

    /* renamed from: g */
    public C12364d m44622g(InterfaceC12361a... interfaceC12361aArr) {
        Objects.requireNonNull(interfaceC12361aArr);
        for (InterfaceC12361a interfaceC12361a : interfaceC12361aArr) {
            this.f37145a = this.f37145a.m44681r(interfaceC12361a, true, true);
        }
        return this;
    }

    /* renamed from: h */
    public C12364d m44623h(InterfaceC12449o interfaceC12449o) {
        Objects.requireNonNull(interfaceC12449o);
        this.f37162r = interfaceC12449o;
        return this;
    }
}
