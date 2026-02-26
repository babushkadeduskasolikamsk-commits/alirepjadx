package d00;

import android.accounts.Account;
import android.support.v4.media.AbstractC0272a;
import android.view.View;
import androidx.collection.C1379b;
import com.google.android.gms.common.api.C8907a;
import f10.C14396a;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: d00.d */
/* loaded from: classes.dex */
public final class C13883d {

    /* renamed from: a */
    public final Account f41276a;

    /* renamed from: b */
    public final Set f41277b;

    /* renamed from: c */
    public final Set f41278c;

    /* renamed from: d */
    public final Map f41279d;

    /* renamed from: e */
    public final int f41280e;

    /* renamed from: f */
    public final View f41281f;

    /* renamed from: g */
    public final String f41282g;

    /* renamed from: h */
    public final String f41283h;

    /* renamed from: i */
    public final C14396a f41284i;

    /* renamed from: j */
    public Integer f41285j;

    /* renamed from: d00.d$a */
    public static final class a {

        /* renamed from: a */
        public Account f41286a;

        /* renamed from: b */
        public C1379b f41287b;

        /* renamed from: c */
        public String f41288c;

        /* renamed from: d */
        public String f41289d;

        /* renamed from: e */
        public final C14396a f41290e = C14396a.f42597j;

        /* renamed from: a */
        public C13883d m49262a() {
            return new C13883d(this.f41286a, this.f41287b, null, 0, null, this.f41288c, this.f41289d, this.f41290e, false);
        }

        /* renamed from: b */
        public a m49263b(String str) {
            this.f41288c = str;
            return this;
        }

        /* renamed from: c */
        public final a m49264c(Account account) {
            this.f41286a = account;
            return this;
        }

        /* renamed from: d */
        public final a m49265d(Collection collection) {
            if (this.f41287b == null) {
                this.f41287b = new C1379b();
            }
            this.f41287b.addAll(collection);
            return this;
        }

        /* renamed from: e */
        public final a m49266e(String str) {
            this.f41289d = str;
            return this;
        }
    }

    public C13883d(Account account, Set set, Map map, int i11, View view, String str, String str2, C14396a c14396a, boolean z11) {
        this.f41276a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f41277b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f41279d = map;
        this.f41281f = view;
        this.f41280e = i11;
        this.f41282g = str;
        this.f41283h = str2;
        this.f41284i = c14396a == null ? C14396a.f42597j : c14396a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        this.f41278c = Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: a */
    public Account m49250a() {
        return this.f41276a;
    }

    /* renamed from: b */
    public String m49251b() {
        Account account = this.f41276a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    /* renamed from: c */
    public Account m49252c() {
        Account account = this.f41276a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    /* renamed from: d */
    public Set m49253d() {
        return this.f41278c;
    }

    /* renamed from: e */
    public Set m49254e(C8907a c8907a) {
        AbstractC0272a.m854a(this.f41279d.get(c8907a));
        return this.f41277b;
    }

    /* renamed from: f */
    public String m49255f() {
        return this.f41282g;
    }

    /* renamed from: g */
    public Set m49256g() {
        return this.f41277b;
    }

    /* renamed from: h */
    public final Map m49257h() {
        return this.f41279d;
    }

    /* renamed from: i */
    public final String m49258i() {
        return this.f41283h;
    }

    /* renamed from: j */
    public final C14396a m49259j() {
        return this.f41284i;
    }

    /* renamed from: k */
    public final Integer m49260k() {
        return this.f41285j;
    }

    /* renamed from: l */
    public final void m49261l(Integer num) {
        this.f41285j = num;
    }
}
