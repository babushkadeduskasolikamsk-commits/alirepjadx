package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;

/* renamed from: androidx.core.app.u */
/* loaded from: classes3.dex */
public class C1547u {

    /* renamed from: a */
    public CharSequence f6126a;

    /* renamed from: b */
    public IconCompat f6127b;

    /* renamed from: c */
    public String f6128c;

    /* renamed from: d */
    public String f6129d;

    /* renamed from: e */
    public boolean f6130e;

    /* renamed from: f */
    public boolean f6131f;

    /* renamed from: androidx.core.app.u$a */
    public static class a {
        /* renamed from: a */
        public static PersistableBundle m6874a(C1547u c1547u) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = c1547u.f6126a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", c1547u.f6128c);
            persistableBundle.putString(ExperimentGroupDO.COLUMN_KEY, c1547u.f6129d);
            persistableBundle.putBoolean("isBot", c1547u.f6130e);
            persistableBundle.putBoolean("isImportant", c1547u.f6131f);
            return persistableBundle;
        }
    }

    /* renamed from: androidx.core.app.u$b */
    public static class b {
        /* renamed from: a */
        public static Person m6875a(C1547u c1547u) {
            return new Person.Builder().setName(c1547u.m6866c()).setIcon(c1547u.m6864a() != null ? c1547u.m6864a().m7040n() : null).setUri(c1547u.m6867d()).setKey(c1547u.m6865b()).setBot(c1547u.m6868e()).setImportant(c1547u.m6869f()).build();
        }
    }

    /* renamed from: androidx.core.app.u$c */
    public static class c {

        /* renamed from: a */
        public CharSequence f6132a;

        /* renamed from: b */
        public IconCompat f6133b;

        /* renamed from: c */
        public String f6134c;

        /* renamed from: d */
        public String f6135d;

        /* renamed from: e */
        public boolean f6136e;

        /* renamed from: f */
        public boolean f6137f;

        /* renamed from: a */
        public C1547u m6876a() {
            return new C1547u(this);
        }

        /* renamed from: b */
        public c m6877b(IconCompat iconCompat) {
            this.f6133b = iconCompat;
            return this;
        }

        /* renamed from: c */
        public c m6878c(CharSequence charSequence) {
            this.f6132a = charSequence;
            return this;
        }
    }

    public C1547u(c cVar) {
        this.f6126a = cVar.f6132a;
        this.f6127b = cVar.f6133b;
        this.f6128c = cVar.f6134c;
        this.f6129d = cVar.f6135d;
        this.f6130e = cVar.f6136e;
        this.f6131f = cVar.f6137f;
    }

    /* renamed from: a */
    public IconCompat m6864a() {
        return this.f6127b;
    }

    /* renamed from: b */
    public String m6865b() {
        return this.f6129d;
    }

    /* renamed from: c */
    public CharSequence m6866c() {
        return this.f6126a;
    }

    /* renamed from: d */
    public String m6867d() {
        return this.f6128c;
    }

    /* renamed from: e */
    public boolean m6868e() {
        return this.f6130e;
    }

    /* renamed from: f */
    public boolean m6869f() {
        return this.f6131f;
    }

    /* renamed from: g */
    public String m6870g() {
        String str = this.f6128c;
        if (str != null) {
            return str;
        }
        if (this.f6126a == null) {
            return "";
        }
        return "name:" + ((Object) this.f6126a);
    }

    /* renamed from: h */
    public Person m6871h() {
        return b.m6875a(this);
    }

    /* renamed from: i */
    public Bundle m6872i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f6126a);
        IconCompat iconCompat = this.f6127b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m7039m() : null);
        bundle.putString("uri", this.f6128c);
        bundle.putString(ExperimentGroupDO.COLUMN_KEY, this.f6129d);
        bundle.putBoolean("isBot", this.f6130e);
        bundle.putBoolean("isImportant", this.f6131f);
        return bundle;
    }

    /* renamed from: j */
    public PersistableBundle m6873j() {
        return a.m6874a(this);
    }
}
