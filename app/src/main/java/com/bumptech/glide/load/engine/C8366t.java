package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC8316d;
import com.bumptech.glide.load.engine.InterfaceC8351e;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;
import p197ev.InterfaceC14298b;
import p659uv.AbstractC22288b;

/* renamed from: com.bumptech.glide.load.engine.t */
/* loaded from: classes.dex */
public class C8366t implements InterfaceC8351e, InterfaceC8316d.a {

    /* renamed from: a */
    public final InterfaceC8351e.a f25861a;

    /* renamed from: b */
    public final C8352f f25862b;

    /* renamed from: c */
    public int f25863c;

    /* renamed from: d */
    public int f25864d = -1;

    /* renamed from: e */
    public InterfaceC14298b f25865e;

    /* renamed from: f */
    public List f25866f;

    /* renamed from: g */
    public int f25867g;

    /* renamed from: h */
    public volatile ModelLoader.LoadData f25868h;

    /* renamed from: i */
    public File f25869i;

    /* renamed from: j */
    public C8367u f25870j;

    public C8366t(C8352f c8352f, InterfaceC8351e.a aVar) {
        this.f25862b = c8352f;
        this.f25861a = aVar;
    }

    /* renamed from: a */
    private boolean m31605a() {
        return this.f25867g < this.f25866f.size();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e
    /* renamed from: b */
    public boolean mo31444b() {
        AbstractC22288b.m70968a("ResourceCacheGenerator.startNext");
        try {
            List listM31517c = this.f25862b.m31517c();
            boolean z11 = false;
            if (listM31517c.isEmpty()) {
                AbstractC22288b.m70972e();
                return false;
            }
            List listM31527m = this.f25862b.m31527m();
            if (listM31527m.isEmpty()) {
                if (File.class.equals(this.f25862b.m31532r())) {
                    AbstractC22288b.m70972e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f25862b.m31523i() + " to " + this.f25862b.m31532r());
            }
            while (true) {
                if (this.f25866f != null && m31605a()) {
                    this.f25868h = null;
                    while (!z11 && m31605a()) {
                        List list = this.f25866f;
                        int i11 = this.f25867g;
                        this.f25867g = i11 + 1;
                        this.f25868h = ((ModelLoader) list.get(i11)).buildLoadData(this.f25869i, this.f25862b.m31534t(), this.f25862b.m31520f(), this.f25862b.m31525k());
                        if (this.f25868h != null && this.f25862b.m31535u(this.f25868h.fetcher.getDataClass())) {
                            this.f25868h.fetcher.loadData(this.f25862b.m31526l(), this);
                            z11 = true;
                        }
                    }
                    AbstractC22288b.m70972e();
                    return z11;
                }
                int i12 = this.f25864d + 1;
                this.f25864d = i12;
                if (i12 >= listM31527m.size()) {
                    int i13 = this.f25863c + 1;
                    this.f25863c = i13;
                    if (i13 >= listM31517c.size()) {
                        AbstractC22288b.m70972e();
                        return false;
                    }
                    this.f25864d = 0;
                }
                InterfaceC14298b interfaceC14298b = (InterfaceC14298b) listM31517c.get(this.f25863c);
                Class cls = (Class) listM31527m.get(this.f25864d);
                this.f25870j = new C8367u(this.f25862b.m31516b(), interfaceC14298b, this.f25862b.m31530p(), this.f25862b.m31534t(), this.f25862b.m31520f(), this.f25862b.m31533s(cls), cls, this.f25862b.m31525k());
                File fileMo52359a = this.f25862b.m31518d().mo52359a(this.f25870j);
                this.f25869i = fileMo52359a;
                if (fileMo52359a != null) {
                    this.f25865e = interfaceC14298b;
                    this.f25866f = this.f25862b.m31524j(fileMo52359a);
                    this.f25867g = 0;
                }
            }
        } catch (Throwable th2) {
            AbstractC22288b.m70972e();
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e
    public void cancel() {
        ModelLoader.LoadData loadData = this.f25868h;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
    public void onDataReady(Object obj) {
        this.f25861a.mo31399a(this.f25865e, obj, this.f25868h.fetcher, DataSource.RESOURCE_DISK_CACHE, this.f25870j);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
    public void onLoadFailed(Exception exc) {
        this.f25861a.mo31403i(this.f25870j, exc, this.f25868h.fetcher, DataSource.RESOURCE_DISK_CACHE);
    }
}
