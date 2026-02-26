package d00;

import p315j$.util.Objects;

/* renamed from: d00.y0 */
/* loaded from: classes.dex */
public abstract class AbstractC13940y0 {

    /* renamed from: a */
    public Object f41365a;

    /* renamed from: b */
    public boolean f41366b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC13880c f41367c;

    public AbstractC13940y0(AbstractC13880c abstractC13880c, Object obj) {
        Objects.requireNonNull(abstractC13880c);
        this.f41367c = abstractC13880c;
        this.f41365a = obj;
        this.f41366b = false;
    }

    /* renamed from: a */
    public abstract void mo49350a(Object obj);

    /* renamed from: b */
    public final void m49382b() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f41365a;
                if (this.f41366b) {
                    new StringBuilder(toString().length() + 47);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj != null) {
            mo49350a(obj);
        }
        synchronized (this) {
            this.f41366b = true;
        }
        m49383c();
    }

    /* renamed from: c */
    public final void m49383c() {
        m49384d();
        AbstractC13880c abstractC13880c = this.f41367c;
        synchronized (abstractC13880c.m49225h0()) {
            abstractC13880c.m49225h0().remove(this);
        }
    }

    /* renamed from: d */
    public final void m49384d() {
        synchronized (this) {
            this.f41365a = null;
        }
    }
}
