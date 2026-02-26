package p611t0;

import java.util.HashMap;
import java.util.Map;
import p611t0.C21657b;

/* renamed from: t0.a */
/* loaded from: classes.dex */
public class C21656a extends C21657b {

    /* renamed from: e */
    public HashMap f64029e = new HashMap();

    public boolean contains(Object obj) {
        return this.f64029e.containsKey(obj);
    }

    @Override // p611t0.C21657b
    /* renamed from: d */
    public C21657b.c mo69399d(Object obj) {
        return (C21657b.c) this.f64029e.get(obj);
    }

    @Override // p611t0.C21657b
    /* renamed from: l */
    public Object mo69400l(Object obj, Object obj2) {
        C21657b.c cVarMo69399d = mo69399d(obj);
        if (cVarMo69399d != null) {
            return cVarMo69399d.f64035b;
        }
        this.f64029e.put(obj, m69406k(obj, obj2));
        return null;
    }

    @Override // p611t0.C21657b
    /* renamed from: o */
    public Object mo69401o(Object obj) {
        Object objMo69401o = super.mo69401o(obj);
        this.f64029e.remove(obj);
        return objMo69401o;
    }

    /* renamed from: p */
    public Map.Entry m69402p(Object obj) {
        if (contains(obj)) {
            return ((C21657b.c) this.f64029e.get(obj)).f64037d;
        }
        return null;
    }
}
