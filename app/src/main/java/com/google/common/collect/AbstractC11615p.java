package com.google.common.collect;

/* renamed from: com.google.common.collect.p */
/* loaded from: classes5.dex */
public abstract class AbstractC11615p {

    /* renamed from: a */
    public static final AbstractC11615p f35566a = new a();

    /* renamed from: b */
    public static final AbstractC11615p f35567b = new b(-1);

    /* renamed from: c */
    public static final AbstractC11615p f35568c = new b(1);

    /* renamed from: com.google.common.collect.p$a */
    public class a extends AbstractC11615p {
        public a() {
            super(null);
        }

        @Override // com.google.common.collect.AbstractC11615p
        /* renamed from: d */
        public AbstractC11615p mo41519d(Comparable comparable, Comparable comparable2) {
            return m41521g(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.AbstractC11615p
        /* renamed from: e */
        public int mo41520e() {
            return 0;
        }

        /* renamed from: g */
        public AbstractC11615p m41521g(int i11) {
            return i11 < 0 ? AbstractC11615p.f35567b : i11 > 0 ? AbstractC11615p.f35568c : AbstractC11615p.f35566a;
        }
    }

    /* renamed from: com.google.common.collect.p$b */
    public static final class b extends AbstractC11615p {

        /* renamed from: d */
        public final int f35569d;

        public b(int i11) {
            super(null);
            this.f35569d = i11;
        }

        @Override // com.google.common.collect.AbstractC11615p
        /* renamed from: d */
        public AbstractC11615p mo41519d(Comparable comparable, Comparable comparable2) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC11615p
        /* renamed from: e */
        public int mo41520e() {
            return this.f35569d;
        }
    }

    public /* synthetic */ AbstractC11615p(a aVar) {
        this();
    }

    /* renamed from: f */
    public static AbstractC11615p m41518f() {
        return f35566a;
    }

    /* renamed from: d */
    public abstract AbstractC11615p mo41519d(Comparable comparable, Comparable comparable2);

    /* renamed from: e */
    public abstract int mo41520e();

    public AbstractC11615p() {
    }
}
