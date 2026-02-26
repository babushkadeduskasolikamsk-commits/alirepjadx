package com.bumptech.glide.load.engine;

import com.bumptech.glide.C8301e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.data.InterfaceC8317e;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p197ev.C14301e;
import p197ev.InterfaceC14297a;
import p197ev.InterfaceC14298b;
import p197ev.InterfaceC14303g;
import p197ev.InterfaceC14304h;
import p249gv.InterfaceC14963a;
import p309iv.C16872e;

/* renamed from: com.bumptech.glide.load.engine.f */
/* loaded from: classes.dex */
public final class C8352f {

    /* renamed from: a */
    public final List f25747a = new ArrayList();

    /* renamed from: b */
    public final List f25748b = new ArrayList();

    /* renamed from: c */
    public C8301e f25749c;

    /* renamed from: d */
    public Object f25750d;

    /* renamed from: e */
    public int f25751e;

    /* renamed from: f */
    public int f25752f;

    /* renamed from: g */
    public Class f25753g;

    /* renamed from: h */
    public DecodeJob.InterfaceC8331e f25754h;

    /* renamed from: i */
    public C14301e f25755i;

    /* renamed from: j */
    public Map f25756j;

    /* renamed from: k */
    public Class f25757k;

    /* renamed from: l */
    public boolean f25758l;

    /* renamed from: m */
    public boolean f25759m;

    /* renamed from: n */
    public InterfaceC14298b f25760n;

    /* renamed from: o */
    public Priority f25761o;

    /* renamed from: p */
    public AbstractC8354h f25762p;

    /* renamed from: q */
    public boolean f25763q;

    /* renamed from: r */
    public boolean f25764r;

    /* renamed from: a */
    public void m31515a() {
        this.f25749c = null;
        this.f25750d = null;
        this.f25760n = null;
        this.f25753g = null;
        this.f25757k = null;
        this.f25755i = null;
        this.f25761o = null;
        this.f25756j = null;
        this.f25762p = null;
        this.f25747a.clear();
        this.f25758l = false;
        this.f25748b.clear();
        this.f25759m = false;
    }

    /* renamed from: b */
    public InterfaceC8337b m31516b() {
        return this.f25749c.m31236b();
    }

    /* renamed from: c */
    public List m31517c() {
        if (!this.f25759m) {
            this.f25759m = true;
            this.f25748b.clear();
            List listM31521g = m31521g();
            int size = listM31521g.size();
            for (int i11 = 0; i11 < size; i11++) {
                ModelLoader.LoadData loadData = (ModelLoader.LoadData) listM31521g.get(i11);
                if (!this.f25748b.contains(loadData.sourceKey)) {
                    this.f25748b.add(loadData.sourceKey);
                }
                for (int i12 = 0; i12 < loadData.alternateKeys.size(); i12++) {
                    if (!this.f25748b.contains(loadData.alternateKeys.get(i12))) {
                        this.f25748b.add(loadData.alternateKeys.get(i12));
                    }
                }
            }
        }
        return this.f25748b;
    }

    /* renamed from: d */
    public InterfaceC14963a m31518d() {
        return this.f25754h.mo31429a();
    }

    /* renamed from: e */
    public AbstractC8354h m31519e() {
        return this.f25762p;
    }

    /* renamed from: f */
    public int m31520f() {
        return this.f25752f;
    }

    /* renamed from: g */
    public List m31521g() {
        if (!this.f25758l) {
            this.f25758l = true;
            this.f25747a.clear();
            List listM31190i = this.f25749c.m31243i().m31190i(this.f25750d);
            int size = listM31190i.size();
            for (int i11 = 0; i11 < size; i11++) {
                ModelLoader.LoadData loadDataBuildLoadData = ((ModelLoader) listM31190i.get(i11)).buildLoadData(this.f25750d, this.f25751e, this.f25752f, this.f25755i);
                if (loadDataBuildLoadData != null) {
                    this.f25747a.add(loadDataBuildLoadData);
                }
            }
        }
        return this.f25747a;
    }

    /* renamed from: h */
    public C8363q m31522h(Class cls) {
        return this.f25749c.m31243i().m31189h(cls, this.f25753g, this.f25757k);
    }

    /* renamed from: i */
    public Class m31523i() {
        return this.f25750d.getClass();
    }

    /* renamed from: j */
    public List m31524j(File file) {
        return this.f25749c.m31243i().m31190i(file);
    }

    /* renamed from: k */
    public C14301e m31525k() {
        return this.f25755i;
    }

    /* renamed from: l */
    public Priority m31526l() {
        return this.f25761o;
    }

    /* renamed from: m */
    public List m31527m() {
        return this.f25749c.m31243i().m31191j(this.f25750d.getClass(), this.f25753g, this.f25757k);
    }

    /* renamed from: n */
    public InterfaceC14303g m31528n(InterfaceC8365s interfaceC8365s) {
        return this.f25749c.m31243i().m31192k(interfaceC8365s);
    }

    /* renamed from: o */
    public InterfaceC8317e m31529o(Object obj) {
        return this.f25749c.m31243i().m31193l(obj);
    }

    /* renamed from: p */
    public InterfaceC14298b m31530p() {
        return this.f25760n;
    }

    /* renamed from: q */
    public InterfaceC14297a m31531q(Object obj) {
        return this.f25749c.m31243i().m31194m(obj);
    }

    /* renamed from: r */
    public Class m31532r() {
        return this.f25757k;
    }

    /* renamed from: s */
    public InterfaceC14304h m31533s(Class cls) {
        InterfaceC14304h interfaceC14304h = (InterfaceC14304h) this.f25756j.get(cls);
        if (interfaceC14304h == null) {
            Iterator it = this.f25756j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    interfaceC14304h = (InterfaceC14304h) entry.getValue();
                    break;
                }
            }
        }
        if (interfaceC14304h != null) {
            return interfaceC14304h;
        }
        if (!this.f25756j.isEmpty() || !this.f25763q) {
            return C16872e.m55866b();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* renamed from: t */
    public int m31534t() {
        return this.f25751e;
    }

    /* renamed from: u */
    public boolean m31535u(Class cls) {
        return m31522h(cls) != null;
    }

    /* renamed from: v */
    public void m31536v(C8301e c8301e, Object obj, InterfaceC14298b interfaceC14298b, int i11, int i12, AbstractC8354h abstractC8354h, Class cls, Class cls2, Priority priority, C14301e c14301e, Map map, boolean z11, boolean z12, DecodeJob.InterfaceC8331e interfaceC8331e) {
        this.f25749c = c8301e;
        this.f25750d = obj;
        this.f25760n = interfaceC14298b;
        this.f25751e = i11;
        this.f25752f = i12;
        this.f25762p = abstractC8354h;
        this.f25753g = cls;
        this.f25754h = interfaceC8331e;
        this.f25757k = cls2;
        this.f25761o = priority;
        this.f25755i = c14301e;
        this.f25756j = map;
        this.f25763q = z11;
        this.f25764r = z12;
    }

    /* renamed from: w */
    public boolean m31537w(InterfaceC8365s interfaceC8365s) {
        return this.f25749c.m31243i().m31195n(interfaceC8365s);
    }

    /* renamed from: x */
    public boolean m31538x() {
        return this.f25764r;
    }

    /* renamed from: y */
    public boolean m31539y(InterfaceC14298b interfaceC14298b) {
        List listM31521g = m31521g();
        int size = listM31521g.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((ModelLoader.LoadData) listM31521g.get(i11)).sourceKey.equals(interfaceC14298b)) {
                return true;
            }
        }
        return false;
    }
}
