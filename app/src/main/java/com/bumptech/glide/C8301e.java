package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.engine.C8355i;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.request.C8448g;
import java.util.List;
import java.util.Map;
import p533qv.AbstractC20535j;
import p533qv.C20532g;
import tv.AbstractC21940f;

/* renamed from: com.bumptech.glide.e */
/* loaded from: classes.dex */
public class C8301e extends ContextWrapper {

    /* renamed from: k */
    public static final AbstractC8309k f25523k = new C8298b();

    /* renamed from: a */
    public final InterfaceC8337b f25524a;

    /* renamed from: b */
    public final AbstractC21940f.b f25525b;

    /* renamed from: c */
    public final C20532g f25526c;

    /* renamed from: d */
    public final ComponentCallbacks2C8299c.a f25527d;

    /* renamed from: e */
    public final List f25528e;

    /* renamed from: f */
    public final Map f25529f;

    /* renamed from: g */
    public final C8355i f25530g;

    /* renamed from: h */
    public final C8302f f25531h;

    /* renamed from: i */
    public final int f25532i;

    /* renamed from: j */
    public C8448g f25533j;

    public C8301e(Context context, InterfaceC8337b interfaceC8337b, AbstractC21940f.b bVar, C20532g c20532g, ComponentCallbacks2C8299c.a aVar, Map map, List list, C8355i c8355i, C8302f c8302f, int i11) {
        super(context.getApplicationContext());
        this.f25524a = interfaceC8337b;
        this.f25526c = c20532g;
        this.f25527d = aVar;
        this.f25528e = list;
        this.f25529f = map;
        this.f25530g = c8355i;
        this.f25531h = c8302f;
        this.f25532i = i11;
        this.f25525b = AbstractC21940f.m70043a(bVar);
    }

    /* renamed from: a */
    public AbstractC20535j m31235a(ImageView imageView, Class cls) {
        return this.f25526c.m65604a(imageView, cls);
    }

    /* renamed from: b */
    public InterfaceC8337b m31236b() {
        return this.f25524a;
    }

    /* renamed from: c */
    public List m31237c() {
        return this.f25528e;
    }

    /* renamed from: d */
    public synchronized C8448g m31238d() {
        try {
            if (this.f25533j == null) {
                this.f25533j = (C8448g) this.f25527d.build().mo31860Y();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f25533j;
    }

    /* renamed from: e */
    public AbstractC8309k m31239e(Class cls) {
        AbstractC8309k abstractC8309k = (AbstractC8309k) this.f25529f.get(cls);
        if (abstractC8309k == null) {
            for (Map.Entry entry : this.f25529f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    abstractC8309k = (AbstractC8309k) entry.getValue();
                }
            }
        }
        return abstractC8309k == null ? f25523k : abstractC8309k;
    }

    /* renamed from: f */
    public C8355i m31240f() {
        return this.f25530g;
    }

    /* renamed from: g */
    public C8302f m31241g() {
        return this.f25531h;
    }

    /* renamed from: h */
    public int m31242h() {
        return this.f25532i;
    }

    /* renamed from: i */
    public Registry m31243i() {
        return (Registry) this.f25525b.get();
    }
}
