package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC8316d;
import com.bumptech.glide.load.engine.InterfaceC8351e;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;
import p197ev.InterfaceC14298b;

/* renamed from: com.bumptech.glide.load.engine.b */
/* loaded from: classes.dex */
public class C8335b implements InterfaceC8351e, InterfaceC8316d.a {

    /* renamed from: a */
    public final List f25694a;

    /* renamed from: b */
    public final C8352f f25695b;

    /* renamed from: c */
    public final InterfaceC8351e.a f25696c;

    /* renamed from: d */
    public int f25697d;

    /* renamed from: e */
    public InterfaceC14298b f25698e;

    /* renamed from: f */
    public List f25699f;

    /* renamed from: g */
    public int f25700g;

    /* renamed from: h */
    public volatile ModelLoader.LoadData f25701h;

    /* renamed from: i */
    public File f25702i;

    public C8335b(C8352f c8352f, InterfaceC8351e.a aVar) {
        this(c8352f.m31517c(), c8352f, aVar);
    }

    /* renamed from: a */
    private boolean m31443a() {
        return this.f25700g < this.f25699f.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (m31443a() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.f25699f;
        r3 = r7.f25700g;
        r7.f25700g = r3 + 1;
        r7.f25701h = ((com.bumptech.glide.load.model.ModelLoader) r0.get(r3)).buildLoadData(r7.f25702i, r7.f25695b.m31534t(), r7.f25695b.m31520f(), r7.f25695b.m31525k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.f25701h == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.f25695b.m31535u(r7.f25701h.fetcher.getDataClass()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.f25701h.fetcher.loadData(r7.f25695b.m31526l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.f25701h = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r2 != false) goto L40;
     */
    @Override // com.bumptech.glide.load.engine.InterfaceC8351e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo31444b() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            p659uv.AbstractC22288b.m70968a(r0)
        L5:
            java.util.List r0 = r7.f25699f     // Catch: java.lang.Throwable -> L68
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L6e
            boolean r0 = r7.m31443a()     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L12
            goto L6e
        L12:
            r0 = 0
            r7.f25701h = r0     // Catch: java.lang.Throwable -> L68
        L15:
            if (r2 != 0) goto L6a
            boolean r0 = r7.m31443a()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L6a
            java.util.List r0 = r7.f25699f     // Catch: java.lang.Throwable -> L68
            int r3 = r7.f25700g     // Catch: java.lang.Throwable -> L68
            int r4 = r3 + 1
            r7.f25700g = r4     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.ModelLoader r0 = (com.bumptech.glide.load.model.ModelLoader) r0     // Catch: java.lang.Throwable -> L68
            java.io.File r3 = r7.f25702i     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r4 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            int r4 = r4.m31534t()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r5 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            int r5 = r5.m31520f()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r6 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            ev.e r6 = r6.m31525k()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.ModelLoader$LoadData r0 = r0.buildLoadData(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L68
            r7.f25701h = r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.ModelLoader$LoadData r0 = r7.f25701h     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            com.bumptech.glide.load.engine.f r0 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.model.ModelLoader$LoadData r3 = r7.f25701h     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.d r3 = r3.fetcher     // Catch: java.lang.Throwable -> L68
            java.lang.Class r3 = r3.getDataClass()     // Catch: java.lang.Throwable -> L68
            boolean r0 = r0.m31535u(r3)     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            com.bumptech.glide.load.model.ModelLoader$LoadData r0 = r7.f25701h     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.d r0 = r0.fetcher     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r2 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.Priority r2 = r2.m31526l()     // Catch: java.lang.Throwable -> L68
            r0.loadData(r2, r7)     // Catch: java.lang.Throwable -> L68
            r2 = 1
            goto L15
        L68:
            r0 = move-exception
            goto Lb0
        L6a:
            p659uv.AbstractC22288b.m70972e()
            return r2
        L6e:
            int r0 = r7.f25697d     // Catch: java.lang.Throwable -> L68
            int r0 = r0 + r1
            r7.f25697d = r0     // Catch: java.lang.Throwable -> L68
            java.util.List r1 = r7.f25694a     // Catch: java.lang.Throwable -> L68
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L68
            if (r0 < r1) goto L7f
            p659uv.AbstractC22288b.m70972e()
            return r2
        L7f:
            java.util.List r0 = r7.f25694a     // Catch: java.lang.Throwable -> L68
            int r1 = r7.f25697d     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L68
            ev.b r0 = (p197ev.InterfaceC14298b) r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.c r1 = new com.bumptech.glide.load.engine.c     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r3 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            ev.b r3 = r3.m31530p()     // Catch: java.lang.Throwable -> L68
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r3 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            gv.a r3 = r3.m31518d()     // Catch: java.lang.Throwable -> L68
            java.io.File r1 = r3.mo52359a(r1)     // Catch: java.lang.Throwable -> L68
            r7.f25702i = r1     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L5
            r7.f25698e = r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.f r0 = r7.f25695b     // Catch: java.lang.Throwable -> L68
            java.util.List r0 = r0.m31524j(r1)     // Catch: java.lang.Throwable -> L68
            r7.f25699f = r0     // Catch: java.lang.Throwable -> L68
            r7.f25700g = r2     // Catch: java.lang.Throwable -> L68
            goto L5
        Lb0:
            p659uv.AbstractC22288b.m70972e()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.C8335b.mo31444b():boolean");
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8351e
    public void cancel() {
        ModelLoader.LoadData loadData = this.f25701h;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
    public void onDataReady(Object obj) {
        this.f25696c.mo31399a(this.f25698e, obj, this.f25701h.fetcher, DataSource.DATA_DISK_CACHE, this.f25698e);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
    public void onLoadFailed(Exception exc) {
        this.f25696c.mo31403i(this.f25698e, exc, this.f25701h.fetcher, DataSource.DATA_DISK_CACHE);
    }

    public C8335b(List list, C8352f c8352f, InterfaceC8351e.a aVar) {
        this.f25697d = -1;
        this.f25694a = list;
        this.f25695b = c8352f;
        this.f25696c = aVar;
    }
}
