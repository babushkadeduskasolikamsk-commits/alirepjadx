package cz;

import android.content.Context;
import p402lz.InterfaceC19001a;

/* renamed from: cz.b */
/* loaded from: classes.dex */
public final class C13856b extends AbstractC13860f {

    /* renamed from: a */
    public final Context f41197a;

    /* renamed from: b */
    public final InterfaceC19001a f41198b;

    /* renamed from: c */
    public final InterfaceC19001a f41199c;

    /* renamed from: d */
    public final String f41200d;

    public C13856b(Context context, InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f41197a = context;
        if (interfaceC19001a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f41198b = interfaceC19001a;
        if (interfaceC19001a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f41199c = interfaceC19001a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f41200d = str;
    }

    @Override // cz.AbstractC13860f
    /* renamed from: b */
    public Context mo49155b() {
        return this.f41197a;
    }

    @Override // cz.AbstractC13860f
    /* renamed from: c */
    public String mo49156c() {
        return this.f41200d;
    }

    @Override // cz.AbstractC13860f
    /* renamed from: d */
    public InterfaceC19001a mo49157d() {
        return this.f41199c;
    }

    @Override // cz.AbstractC13860f
    /* renamed from: e */
    public InterfaceC19001a mo49158e() {
        return this.f41198b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13860f) {
            AbstractC13860f abstractC13860f = (AbstractC13860f) obj;
            if (this.f41197a.equals(abstractC13860f.mo49155b()) && this.f41198b.equals(abstractC13860f.mo49158e()) && this.f41199c.equals(abstractC13860f.mo49157d()) && this.f41200d.equals(abstractC13860f.mo49156c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f41197a.hashCode() ^ 1000003) * 1000003) ^ this.f41198b.hashCode()) * 1000003) ^ this.f41199c.hashCode()) * 1000003) ^ this.f41200d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f41197a + ", wallClock=" + this.f41198b + ", monotonicClock=" + this.f41199c + ", backendName=" + this.f41200d + "}";
    }
}
