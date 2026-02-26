package p374ku;

import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.utils.Pack;

/* renamed from: ku.c */
/* loaded from: classes.dex */
public class C18778c implements IAppConfig {

    /* renamed from: a */
    public boolean f54386a;

    /* renamed from: b */
    public boolean f54387b;

    /* renamed from: c */
    public boolean f54388c;

    /* renamed from: d */
    public boolean f54389d;

    /* renamed from: e */
    public boolean f54390e;

    /* renamed from: f */
    public boolean f54391f;

    /* renamed from: g */
    public boolean f54392g;

    /* renamed from: h */
    public boolean f54393h;

    /* renamed from: i */
    public boolean f54394i;

    /* renamed from: j */
    public boolean f54395j;

    /* renamed from: k */
    public String f54396k;

    /* renamed from: l */
    public Pack f54397l;

    /* renamed from: ku.c$a */
    public static class a {

        /* renamed from: a */
        public boolean f54398a;

        /* renamed from: b */
        public boolean f54399b;

        /* renamed from: c */
        public boolean f54400c;

        /* renamed from: d */
        public boolean f54401d;

        /* renamed from: e */
        public boolean f54402e;

        /* renamed from: f */
        public boolean f54403f;

        /* renamed from: g */
        public boolean f54404g;

        /* renamed from: h */
        public boolean f54405h;

        /* renamed from: i */
        public boolean f54406i;

        /* renamed from: j */
        public boolean f54407j;

        /* renamed from: k */
        public String f54408k;

        /* renamed from: a */
        public C18778c m60428a() {
            return new C18778c(this);
        }

        public a() {
        }
    }

    public C18778c(a aVar) {
        this.f54386a = aVar.f54398a;
        this.f54387b = aVar.f54399b;
        this.f54388c = aVar.f54400c;
        this.f54389d = aVar.f54401d;
        this.f54390e = aVar.f54402e;
        this.f54391f = aVar.f54403f;
        this.f54392g = aVar.f54404g;
        this.f54393h = aVar.f54405h;
        this.f54394i = aVar.f54406i;
        this.f54395j = aVar.f54407j;
        this.f54396k = aVar.f54408k;
    }

    /* renamed from: g */
    public static a m60427g() {
        return new a();
    }

    @Override // com.aliexpress.service.config.IAppConfig
    /* renamed from: a */
    public boolean mo30723a() {
        return this.f54394i;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    /* renamed from: b */
    public boolean mo30724b() {
        return this.f54387b;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    /* renamed from: c */
    public Pack mo30725c() {
        if (this.f54397l == null) {
            this.f54397l = new Pack();
        }
        return this.f54397l;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    /* renamed from: d */
    public boolean mo30726d() {
        return this.f54395j;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    /* renamed from: e */
    public boolean mo30727e() {
        return this.f54391f;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    /* renamed from: f */
    public boolean mo30728f() {
        return this.f54386a;
    }
}
