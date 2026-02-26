package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC8316d;
import com.bumptech.glide.load.data.InterfaceC8317e;
import com.bumptech.glide.load.engine.InterfaceC8351e;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import p197ev.InterfaceC14297a;
import p197ev.InterfaceC14298b;
import p249gv.InterfaceC14963a;
import p315j$.util.Objects;
import tv.AbstractC21941g;

/* renamed from: com.bumptech.glide.load.engine.w */
/* loaded from: classes.dex */
public class C8369w implements InterfaceC8351e, InterfaceC8351e.a {

    /* renamed from: a */
    public final C8352f f25882a;

    /* renamed from: b */
    public final InterfaceC8351e.a f25883b;

    /* renamed from: c */
    public volatile int f25884c;

    /* renamed from: d */
    public volatile C8335b f25885d;

    /* renamed from: e */
    public volatile Object f25886e;

    /* renamed from: f */
    public volatile ModelLoader.LoadData f25887f;

    /* renamed from: g */
    public volatile C8349c f25888g;

    /* renamed from: com.bumptech.glide.load.engine.w$a */
    public class a implements InterfaceC8316d.a {

        /* renamed from: a */
        public final /* synthetic */ ModelLoader.LoadData f25889a;

        public a(ModelLoader.LoadData loadData) {
            this.f25889a = loadData;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
        public void onDataReady(Object obj) {
            if (C8369w.this.m31610f(this.f25889a)) {
                C8369w.this.m31611g(this.f25889a, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
        public void onLoadFailed(Exception exc) {
            if (C8369w.this.m31610f(this.f25889a)) {
                C8369w.this.m31612h(this.f25889a, exc);
            }
        }
    }

    public C8369w(C8352f c8352f, InterfaceC8351e.a aVar) {
        this.f25882a = c8352f;
        this.f25883b = aVar;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e.a
    /* renamed from: a */
    public void mo31399a(InterfaceC14298b interfaceC14298b, Object obj, InterfaceC8316d interfaceC8316d, DataSource dataSource, InterfaceC14298b interfaceC14298b2) {
        this.f25883b.mo31399a(interfaceC14298b, obj, interfaceC8316d, this.f25887f.fetcher.getDataSource(), interfaceC14298b);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e
    /* renamed from: b */
    public boolean mo31444b() {
        if (this.f25886e != null) {
            Object obj = this.f25886e;
            this.f25886e = null;
            try {
                if (!m31608d(obj)) {
                    return true;
                }
            } catch (IOException unused) {
                Log.isLoggable("SourceGenerator", 3);
            }
        }
        if (this.f25885d != null && this.f25885d.mo31444b()) {
            return true;
        }
        this.f25885d = null;
        this.f25887f = null;
        boolean z11 = false;
        while (!z11 && m31609e()) {
            List listM31521g = this.f25882a.m31521g();
            int i11 = this.f25884c;
            this.f25884c = i11 + 1;
            this.f25887f = (ModelLoader.LoadData) listM31521g.get(i11);
            if (this.f25887f != null && (this.f25882a.m31519e().mo31545c(this.f25887f.fetcher.getDataSource()) || this.f25882a.m31535u(this.f25887f.fetcher.getDataClass()))) {
                m31613j(this.f25887f);
                z11 = true;
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e.a
    /* renamed from: c */
    public void mo31401c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e
    public void cancel() {
        ModelLoader.LoadData loadData = this.f25887f;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    /* renamed from: d */
    public final boolean m31608d(Object obj) throws Throwable {
        Throwable th2;
        long jM70045b = AbstractC21941g.m70045b();
        boolean z11 = false;
        try {
            InterfaceC8317e interfaceC8317eM31529o = this.f25882a.m31529o(obj);
            Object objMo31356a = interfaceC8317eM31529o.mo31356a();
            InterfaceC14297a interfaceC14297aM31531q = this.f25882a.m31531q(objMo31356a);
            C8350d c8350d = new C8350d(interfaceC14297aM31531q, objMo31356a, this.f25882a.m31525k());
            C8349c c8349c = new C8349c(this.f25887f.sourceKey, this.f25882a.m31530p());
            InterfaceC14963a interfaceC14963aM31518d = this.f25882a.m31518d();
            interfaceC14963aM31518d.mo52360b(c8349c, c8350d);
            if (Log.isLoggable("SourceGenerator", 2)) {
                c8349c.toString();
                Objects.toString(obj);
                Objects.toString(interfaceC14297aM31531q);
                AbstractC21941g.m70044a(jM70045b);
            }
            if (interfaceC14963aM31518d.mo52359a(c8349c) != null) {
                this.f25888g = c8349c;
                this.f25885d = new C8335b(Collections.singletonList(this.f25887f.sourceKey), this.f25882a, this);
                this.f25887f.fetcher.cleanup();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f25888g);
                Objects.toString(obj);
            }
            try {
                this.f25883b.mo31399a(this.f25887f.sourceKey, interfaceC8317eM31529o.mo31356a(), this.f25887f.fetcher, this.f25887f.fetcher.getDataSource(), this.f25887f.sourceKey);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z11 = true;
                if (z11) {
                    throw th2;
                }
                this.f25887f.fetcher.cleanup();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: e */
    public final boolean m31609e() {
        return this.f25884c < this.f25882a.m31521g().size();
    }

    /* renamed from: f */
    public boolean m31610f(ModelLoader.LoadData loadData) {
        ModelLoader.LoadData loadData2 = this.f25887f;
        return loadData2 != null && loadData2 == loadData;
    }

    /* renamed from: g */
    public void m31611g(ModelLoader.LoadData loadData, Object obj) {
        AbstractC8354h abstractC8354hM31519e = this.f25882a.m31519e();
        if (obj != null && abstractC8354hM31519e.mo31545c(loadData.fetcher.getDataSource())) {
            this.f25886e = obj;
            this.f25883b.mo31401c();
        } else {
            InterfaceC8351e.a aVar = this.f25883b;
            InterfaceC14298b interfaceC14298b = loadData.sourceKey;
            InterfaceC8316d interfaceC8316d = loadData.fetcher;
            aVar.mo31399a(interfaceC14298b, obj, interfaceC8316d, interfaceC8316d.getDataSource(), this.f25888g);
        }
    }

    /* renamed from: h */
    public void m31612h(ModelLoader.LoadData loadData, Exception exc) {
        InterfaceC8351e.a aVar = this.f25883b;
        C8349c c8349c = this.f25888g;
        InterfaceC8316d interfaceC8316d = loadData.fetcher;
        aVar.mo31403i(c8349c, exc, interfaceC8316d, interfaceC8316d.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e.a
    /* renamed from: i */
    public void mo31403i(InterfaceC14298b interfaceC14298b, Exception exc, InterfaceC8316d interfaceC8316d, DataSource dataSource) {
        this.f25883b.mo31403i(interfaceC14298b, exc, interfaceC8316d, this.f25887f.fetcher.getDataSource());
    }

    /* renamed from: j */
    public final void m31613j(ModelLoader.LoadData loadData) {
        this.f25887f.fetcher.loadData(this.f25882a.m31526l(), new a(loadData));
    }
}
