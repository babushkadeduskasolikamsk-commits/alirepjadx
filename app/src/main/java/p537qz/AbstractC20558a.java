package p537qz;

import android.os.Bundle;
import com.google.android.gms.common.api.C8907a;
import d00.AbstractC13904k;
import p691vz.InterfaceC22599a;
import p726wz.InterfaceC22845a;
import p763xz.C23059g;
import sz.InterfaceC21647a;
import w00.C22614e;

/* renamed from: qz.a */
/* loaded from: classes5.dex */
public abstract class AbstractC20558a {

    /* renamed from: a */
    public static final C8907a f60540a;

    /* renamed from: b */
    public static final C8907a f60541b;

    /* renamed from: c */
    public static final C8907a f60542c;

    /* renamed from: d */
    public static final InterfaceC22599a f60543d;

    /* renamed from: e */
    public static final InterfaceC21647a f60544e;

    /* renamed from: f */
    public static final InterfaceC22845a f60545f;

    /* renamed from: g */
    public static final C8907a.g f60546g;

    /* renamed from: h */
    public static final C8907a.g f60547h;

    /* renamed from: i */
    public static final C8907a.a f60548i;

    /* renamed from: j */
    public static final C8907a.a f60549j;

    /* renamed from: qz.a$a */
    public static class a implements C8907a.d {

        /* renamed from: d */
        public static final a f60550d = new a(new C23819a());

        /* renamed from: a */
        public final String f60551a = null;

        /* renamed from: b */
        public final boolean f60552b;

        /* renamed from: c */
        public final String f60553c;

        /* renamed from: qz.a$a$a, reason: collision with other inner class name */
        public static class C23819a {

            /* renamed from: a */
            public Boolean f60554a;

            /* renamed from: b */
            public String f60555b;

            public C23819a() {
                this.f60554a = Boolean.FALSE;
            }

            /* renamed from: a */
            public final C23819a m65748a(String str) {
                this.f60555b = str;
                return this;
            }

            public C23819a(a aVar) {
                this.f60554a = Boolean.FALSE;
                a.m65744b(aVar);
                this.f60554a = Boolean.valueOf(aVar.f60552b);
                this.f60555b = aVar.f60553c;
            }
        }

        public a(C23819a c23819a) {
            this.f60552b = c23819a.f60554a.booleanValue();
            this.f60553c = c23819a.f60555b;
        }

        /* renamed from: b */
        public static /* bridge */ /* synthetic */ String m65744b(a aVar) {
            String str = aVar.f60551a;
            return null;
        }

        /* renamed from: a */
        public final Bundle m65747a() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", null);
            bundle.putBoolean("force_save_dialog", this.f60552b);
            bundle.putString("log_session_id", this.f60553c);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return AbstractC13904k.m49313a(null, null) && this.f60552b == aVar.f60552b && AbstractC13904k.m49313a(this.f60553c, aVar.f60553c);
        }

        public int hashCode() {
            return AbstractC13904k.m49314b(null, Boolean.valueOf(this.f60552b), this.f60553c);
        }
    }

    static {
        C8907a.g gVar = new C8907a.g();
        f60546g = gVar;
        C8907a.g gVar2 = new C8907a.g();
        f60547h = gVar2;
        C20561d c20561d = new C20561d();
        f60548i = c20561d;
        C20562e c20562e = new C20562e();
        f60549j = c20562e;
        f60540a = AbstractC20559b.f60556a;
        f60541b = new C8907a("Auth.CREDENTIALS_API", c20561d, gVar);
        f60542c = new C8907a("Auth.GOOGLE_SIGN_IN_API", c20562e, gVar2);
        f60543d = AbstractC20559b.f60557b;
        f60544e = new C22614e();
        f60545f = new C23059g();
    }
}
