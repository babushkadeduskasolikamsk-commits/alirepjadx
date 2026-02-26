package b00;

import android.os.Looper;
import d00.AbstractC13910m;
import java.util.concurrent.Executor;
import o00.ExecutorC19535a;

/* renamed from: b00.k */
/* loaded from: classes5.dex */
public final class C3170k {

    /* renamed from: a */
    public final Executor f11458a;

    /* renamed from: b */
    public volatile Object f11459b;

    /* renamed from: c */
    public volatile a f11460c;

    /* renamed from: b00.k$a */
    public static final class a {

        /* renamed from: a */
        public final Object f11461a;

        /* renamed from: b */
        public final String f11462b;

        public a(Object obj, String str) {
            this.f11461a = obj;
            this.f11462b = str;
        }

        /* renamed from: a */
        public String m14738a() {
            int iIdentityHashCode = System.identityHashCode(this.f11461a);
            String str = this.f11462b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iIdentityHashCode).length());
            sb2.append(str);
            sb2.append("@");
            sb2.append(iIdentityHashCode);
            return sb2.toString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11461a == aVar.f11461a && this.f11462b.equals(aVar.f11462b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f11461a) * 31) + this.f11462b.hashCode();
        }
    }

    /* renamed from: b00.k$b */
    public interface b {
        /* renamed from: a */
        void mo14739a(Object obj);

        /* renamed from: b */
        void mo14740b();
    }

    public C3170k(Looper looper, Object obj, String str) {
        this.f11458a = new ExecutorC19535a(looper);
        this.f11459b = AbstractC13910m.m49336m(obj, "Listener must not be null");
        this.f11460c = new a(obj, AbstractC13910m.m49329f(str));
    }

    /* renamed from: a */
    public void m14734a() {
        this.f11459b = null;
        this.f11460c = null;
    }

    /* renamed from: b */
    public a m14735b() {
        return this.f11460c;
    }

    /* renamed from: c */
    public void m14736c(final b bVar) {
        AbstractC13910m.m49336m(bVar, "Notifier must not be null");
        this.f11458a.execute(new Runnable() { // from class: b00.n1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f11497a.m14737d(bVar);
            }
        });
    }

    /* renamed from: d */
    public final /* synthetic */ void m14737d(b bVar) {
        Object obj = this.f11459b;
        if (obj == null) {
            bVar.mo14740b();
            return;
        }
        try {
            bVar.mo14739a(obj);
        } catch (RuntimeException e11) {
            bVar.mo14740b();
            throw e11;
        }
    }
}
