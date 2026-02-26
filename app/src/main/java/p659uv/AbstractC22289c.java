package p659uv;

/* renamed from: uv.c */
/* loaded from: classes.dex */
public abstract class AbstractC22289c {

    /* renamed from: uv.c$b */
    public static class b extends AbstractC22289c {

        /* renamed from: a */
        public volatile boolean f66134a;

        public b() {
            super();
        }

        @Override // p659uv.AbstractC22289c
        /* renamed from: b */
        public void mo70975b(boolean z11) {
            this.f66134a = z11;
        }

        @Override // p659uv.AbstractC22289c
        /* renamed from: c */
        public void mo70976c() {
            if (this.f66134a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    /* renamed from: a */
    public static AbstractC22289c m70974a() {
        return new b();
    }

    /* renamed from: b */
    public abstract void mo70975b(boolean z11);

    /* renamed from: c */
    public abstract void mo70976c();

    public AbstractC22289c() {
    }
}
