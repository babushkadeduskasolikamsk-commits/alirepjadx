package com.google.common.cache;

import com.google.common.base.AbstractC11253a;
import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.AbstractC11273u;
import com.google.common.base.Equivalence;
import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;
import com.google.common.cache.LocalCache;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes5.dex */
public final class CacheBuilder {

    /* renamed from: q */
    public static final InterfaceC11271s f34966q = Suppliers.m40551b(new C11274a());

    /* renamed from: r */
    public static final C11333d f34967r = new C11333d(0, 0, 0, 0, 0, 0);

    /* renamed from: s */
    public static final InterfaceC11271s f34968s = new C11275b();

    /* renamed from: t */
    public static final AbstractC11273u f34969t = new C11276c();

    /* renamed from: u */
    public static final Logger f34970u = Logger.getLogger(CacheBuilder.class.getName());

    /* renamed from: f */
    public InterfaceC11339j f34976f;

    /* renamed from: g */
    public LocalCache.Strength f34977g;

    /* renamed from: h */
    public LocalCache.Strength f34978h;

    /* renamed from: l */
    public Equivalence f34982l;

    /* renamed from: m */
    public Equivalence f34983m;

    /* renamed from: n */
    public InterfaceC11338i f34984n;

    /* renamed from: o */
    public AbstractC11273u f34985o;

    /* renamed from: a */
    public boolean f34971a = true;

    /* renamed from: b */
    public int f34972b = -1;

    /* renamed from: c */
    public int f34973c = -1;

    /* renamed from: d */
    public long f34974d = -1;

    /* renamed from: e */
    public long f34975e = -1;

    /* renamed from: i */
    public long f34979i = -1;

    /* renamed from: j */
    public long f34980j = -1;

    /* renamed from: k */
    public long f34981k = -1;

    /* renamed from: p */
    public InterfaceC11271s f34986p = f34966q;

    public enum NullListener implements InterfaceC11338i {
        INSTANCE;

        @Override // com.google.common.cache.InterfaceC11338i
        public void onRemoval(RemovalNotification<Object, Object> removalNotification) {
        }
    }

    public enum OneWeigher implements InterfaceC11339j {
        INSTANCE;

        @Override // com.google.common.cache.InterfaceC11339j
        public int weigh(Object obj, Object obj2) {
            return 1;
        }
    }

    /* renamed from: com.google.common.cache.CacheBuilder$a */
    public class C11274a implements InterfaceC11331b {
        @Override // com.google.common.cache.InterfaceC11331b
        /* renamed from: a */
        public void mo40675a(int i11) {
        }

        @Override // com.google.common.cache.InterfaceC11331b
        /* renamed from: b */
        public void mo40676b(int i11) {
        }

        @Override // com.google.common.cache.InterfaceC11331b
        /* renamed from: c */
        public void mo40677c() {
        }

        @Override // com.google.common.cache.InterfaceC11331b
        /* renamed from: d */
        public void mo40678d(long j11) {
        }

        @Override // com.google.common.cache.InterfaceC11331b
        /* renamed from: e */
        public void mo40679e(long j11) {
        }

        @Override // com.google.common.cache.InterfaceC11331b
        /* renamed from: f */
        public C11333d mo40680f() {
            return CacheBuilder.f34967r;
        }
    }

    /* renamed from: com.google.common.cache.CacheBuilder$b */
    public class C11275b implements InterfaceC11271s {
        @Override // com.google.common.base.InterfaceC11271s
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11331b get() {
            return new C11330a();
        }
    }

    /* renamed from: com.google.common.cache.CacheBuilder$c */
    public class C11276c extends AbstractC11273u {
        @Override // com.google.common.base.AbstractC11273u
        /* renamed from: a */
        public long mo40643a() {
            return 0L;
        }
    }

    /* renamed from: y */
    public static CacheBuilder m40644y() {
        return new CacheBuilder();
    }

    /* renamed from: A */
    public CacheBuilder m40645A(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.f34977g;
        AbstractC11267o.m40624y(strength2 == null, "Key strength was already set to %s", strength2);
        this.f34977g = (LocalCache.Strength) AbstractC11267o.m40615p(strength);
        return this;
    }

    /* renamed from: B */
    public CacheBuilder m40646B(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.f34978h;
        AbstractC11267o.m40624y(strength2 == null, "Value strength was already set to %s", strength2);
        this.f34978h = (LocalCache.Strength) AbstractC11267o.m40615p(strength);
        return this;
    }

    /* renamed from: C */
    public CacheBuilder m40647C(AbstractC11273u abstractC11273u) {
        AbstractC11267o.m40620u(this.f34985o == null);
        this.f34985o = (AbstractC11273u) AbstractC11267o.m40615p(abstractC11273u);
        return this;
    }

    /* renamed from: D */
    public CacheBuilder m40648D(Equivalence equivalence) {
        Equivalence equivalence2 = this.f34983m;
        AbstractC11267o.m40624y(equivalence2 == null, "value equivalence was already set to %s", equivalence2);
        this.f34983m = (Equivalence) AbstractC11267o.m40615p(equivalence);
        return this;
    }

    /* renamed from: E */
    public CacheBuilder m40649E(InterfaceC11339j interfaceC11339j) {
        AbstractC11267o.m40620u(this.f34976f == null);
        if (this.f34971a) {
            long j11 = this.f34974d;
            AbstractC11267o.m40623x(j11 == -1, "weigher can not be combined with maximum size", j11);
        }
        this.f34976f = (InterfaceC11339j) AbstractC11267o.m40615p(interfaceC11339j);
        return this;
    }

    /* renamed from: a */
    public InterfaceC11332c m40650a() {
        m40653d();
        m40652c();
        return new LocalCache.LocalManualCache(this);
    }

    /* renamed from: b */
    public InterfaceC11335f m40651b(CacheLoader cacheLoader) {
        m40653d();
        return new LocalCache.LocalLoadingCache(this, cacheLoader);
    }

    /* renamed from: c */
    public final void m40652c() {
        AbstractC11267o.m40621v(this.f34981k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    /* renamed from: d */
    public final void m40653d() {
        if (this.f34976f == null) {
            AbstractC11267o.m40621v(this.f34975e == -1, "maximumWeight requires weigher");
        } else if (this.f34971a) {
            AbstractC11267o.m40621v(this.f34975e != -1, "weigher requires maximumWeight");
        } else if (this.f34975e == -1) {
            f34970u.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    /* renamed from: e */
    public CacheBuilder m40654e(int i11) {
        int i12 = this.f34973c;
        AbstractC11267o.m40622w(i12 == -1, "concurrency level was already set to %s", i12);
        AbstractC11267o.m40603d(i11 > 0);
        this.f34973c = i11;
        return this;
    }

    /* renamed from: f */
    public CacheBuilder m40655f(long j11, TimeUnit timeUnit) {
        long j12 = this.f34980j;
        AbstractC11267o.m40623x(j12 == -1, "expireAfterAccess was already set to %s ns", j12);
        AbstractC11267o.m40609j(j11 >= 0, "duration cannot be negative: %s %s", j11, timeUnit);
        this.f34980j = timeUnit.toNanos(j11);
        return this;
    }

    /* renamed from: g */
    public CacheBuilder m40656g(long j11, TimeUnit timeUnit) {
        long j12 = this.f34979i;
        AbstractC11267o.m40623x(j12 == -1, "expireAfterWrite was already set to %s ns", j12);
        AbstractC11267o.m40609j(j11 >= 0, "duration cannot be negative: %s %s", j11, timeUnit);
        this.f34979i = timeUnit.toNanos(j11);
        return this;
    }

    /* renamed from: h */
    public int m40657h() {
        int i11 = this.f34973c;
        if (i11 == -1) {
            return 4;
        }
        return i11;
    }

    /* renamed from: i */
    public long m40658i() {
        long j11 = this.f34980j;
        if (j11 == -1) {
            return 0L;
        }
        return j11;
    }

    /* renamed from: j */
    public long m40659j() {
        long j11 = this.f34979i;
        if (j11 == -1) {
            return 0L;
        }
        return j11;
    }

    /* renamed from: k */
    public int m40660k() {
        int i11 = this.f34972b;
        if (i11 == -1) {
            return 16;
        }
        return i11;
    }

    /* renamed from: l */
    public Equivalence m40661l() {
        return (Equivalence) AbstractC11262j.m40575a(this.f34982l, m40662m().defaultEquivalence());
    }

    /* renamed from: m */
    public LocalCache.Strength m40662m() {
        return (LocalCache.Strength) AbstractC11262j.m40575a(this.f34977g, LocalCache.Strength.STRONG);
    }

    /* renamed from: n */
    public long m40663n() {
        if (this.f34979i == 0 || this.f34980j == 0) {
            return 0L;
        }
        return this.f34976f == null ? this.f34974d : this.f34975e;
    }

    /* renamed from: o */
    public long m40664o() {
        long j11 = this.f34981k;
        if (j11 == -1) {
            return 0L;
        }
        return j11;
    }

    /* renamed from: p */
    public InterfaceC11338i m40665p() {
        return (InterfaceC11338i) AbstractC11262j.m40575a(this.f34984n, NullListener.INSTANCE);
    }

    /* renamed from: q */
    public InterfaceC11271s m40666q() {
        return this.f34986p;
    }

    /* renamed from: r */
    public AbstractC11273u m40667r(boolean z11) {
        AbstractC11273u abstractC11273u = this.f34985o;
        return abstractC11273u != null ? abstractC11273u : z11 ? AbstractC11273u.m40642b() : f34969t;
    }

    /* renamed from: s */
    public Equivalence m40668s() {
        return (Equivalence) AbstractC11262j.m40575a(this.f34983m, m40669t().defaultEquivalence());
    }

    /* renamed from: t */
    public LocalCache.Strength m40669t() {
        return (LocalCache.Strength) AbstractC11262j.m40575a(this.f34978h, LocalCache.Strength.STRONG);
    }

    public String toString() {
        AbstractC11262j.b bVarM40576b = AbstractC11262j.m40576b(this);
        int i11 = this.f34972b;
        if (i11 != -1) {
            bVarM40576b.m40579b("initialCapacity", i11);
        }
        int i12 = this.f34973c;
        if (i12 != -1) {
            bVarM40576b.m40579b("concurrencyLevel", i12);
        }
        long j11 = this.f34974d;
        if (j11 != -1) {
            bVarM40576b.m40580c("maximumSize", j11);
        }
        long j12 = this.f34975e;
        if (j12 != -1) {
            bVarM40576b.m40580c("maximumWeight", j12);
        }
        long j13 = this.f34979i;
        if (j13 != -1) {
            StringBuilder sb2 = new StringBuilder(22);
            sb2.append(j13);
            sb2.append("ns");
            bVarM40576b.m40581d("expireAfterWrite", sb2.toString());
        }
        long j14 = this.f34980j;
        if (j14 != -1) {
            StringBuilder sb3 = new StringBuilder(22);
            sb3.append(j14);
            sb3.append("ns");
            bVarM40576b.m40581d("expireAfterAccess", sb3.toString());
        }
        LocalCache.Strength strength = this.f34977g;
        if (strength != null) {
            bVarM40576b.m40581d("keyStrength", AbstractC11253a.m40554c(strength.toString()));
        }
        LocalCache.Strength strength2 = this.f34978h;
        if (strength2 != null) {
            bVarM40576b.m40581d("valueStrength", AbstractC11253a.m40554c(strength2.toString()));
        }
        if (this.f34982l != null) {
            bVarM40576b.m40587j("keyEquivalence");
        }
        if (this.f34983m != null) {
            bVarM40576b.m40587j("valueEquivalence");
        }
        if (this.f34984n != null) {
            bVarM40576b.m40587j("removalListener");
        }
        return bVarM40576b.toString();
    }

    /* renamed from: u */
    public InterfaceC11339j m40670u() {
        return (InterfaceC11339j) AbstractC11262j.m40575a(this.f34976f, OneWeigher.INSTANCE);
    }

    /* renamed from: v */
    public CacheBuilder m40671v(Equivalence equivalence) {
        Equivalence equivalence2 = this.f34982l;
        AbstractC11267o.m40624y(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f34982l = (Equivalence) AbstractC11267o.m40615p(equivalence);
        return this;
    }

    /* renamed from: w */
    public CacheBuilder m40672w(long j11) {
        long j12 = this.f34974d;
        AbstractC11267o.m40623x(j12 == -1, "maximum size was already set to %s", j12);
        long j13 = this.f34975e;
        AbstractC11267o.m40623x(j13 == -1, "maximum weight was already set to %s", j13);
        AbstractC11267o.m40621v(this.f34976f == null, "maximum size can not be combined with weigher");
        AbstractC11267o.m40604e(j11 >= 0, "maximum size must not be negative");
        this.f34974d = j11;
        return this;
    }

    /* renamed from: x */
    public CacheBuilder m40673x(long j11) {
        long j12 = this.f34975e;
        AbstractC11267o.m40623x(j12 == -1, "maximum weight was already set to %s", j12);
        long j13 = this.f34974d;
        AbstractC11267o.m40623x(j13 == -1, "maximum size was already set to %s", j13);
        AbstractC11267o.m40604e(j11 >= 0, "maximum weight must not be negative");
        this.f34975e = j11;
        return this;
    }

    /* renamed from: z */
    public CacheBuilder m40674z(InterfaceC11338i interfaceC11338i) {
        AbstractC11267o.m40620u(this.f34984n == null);
        this.f34984n = (InterfaceC11338i) AbstractC11267o.m40615p(interfaceC11338i);
        return this;
    }
}
