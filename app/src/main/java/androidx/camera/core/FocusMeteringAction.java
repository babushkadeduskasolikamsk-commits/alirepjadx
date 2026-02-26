package androidx.camera.core;

import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class FocusMeteringAction {

    /* renamed from: a */
    public final List f3314a;

    /* renamed from: b */
    public final List f3315b;

    /* renamed from: c */
    public final List f3316c;

    /* renamed from: d */
    public final long f3317d;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface MeteringMode {
    }

    /* renamed from: androidx.camera.core.FocusMeteringAction$a */
    public static class C0931a {

        /* renamed from: a */
        public final List f3318a;

        /* renamed from: b */
        public final List f3319b;

        /* renamed from: c */
        public final List f3320c;

        /* renamed from: d */
        public long f3321d;

        public C0931a(C0983g1 c0983g1) {
            this(c0983g1, 7);
        }

        /* renamed from: a */
        public C0931a m3529a(C0983g1 c0983g1, int i11) {
            boolean z11 = false;
            AbstractC1614i.m7163b(c0983g1 != null, "Point cannot be null.");
            if (i11 >= 1 && i11 <= 7) {
                z11 = true;
            }
            AbstractC1614i.m7163b(z11, "Invalid metering mode " + i11);
            if ((i11 & 1) != 0) {
                this.f3318a.add(c0983g1);
            }
            if ((i11 & 2) != 0) {
                this.f3319b.add(c0983g1);
            }
            if ((i11 & 4) != 0) {
                this.f3320c.add(c0983g1);
            }
            return this;
        }

        /* renamed from: b */
        public FocusMeteringAction m3530b() {
            return new FocusMeteringAction(this);
        }

        /* renamed from: c */
        public C0931a m3531c(int i11) {
            if ((i11 & 1) != 0) {
                this.f3318a.clear();
            }
            if ((i11 & 2) != 0) {
                this.f3319b.clear();
            }
            if ((i11 & 4) != 0) {
                this.f3320c.clear();
            }
            return this;
        }

        public C0931a(C0983g1 c0983g1, int i11) {
            this.f3318a = new ArrayList();
            this.f3319b = new ArrayList();
            this.f3320c = new ArrayList();
            this.f3321d = 5000L;
            m3529a(c0983g1, i11);
        }

        public C0931a(FocusMeteringAction focusMeteringAction) {
            ArrayList arrayList = new ArrayList();
            this.f3318a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f3319b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f3320c = arrayList3;
            this.f3321d = 5000L;
            arrayList.addAll(focusMeteringAction.m3526c());
            arrayList2.addAll(focusMeteringAction.m3525b());
            arrayList3.addAll(focusMeteringAction.m3527d());
            this.f3321d = focusMeteringAction.m3524a();
        }
    }

    public FocusMeteringAction(C0931a c0931a) {
        this.f3314a = Collections.unmodifiableList(c0931a.f3318a);
        this.f3315b = Collections.unmodifiableList(c0931a.f3319b);
        this.f3316c = Collections.unmodifiableList(c0931a.f3320c);
        this.f3317d = c0931a.f3321d;
    }

    /* renamed from: a */
    public long m3524a() {
        return this.f3317d;
    }

    /* renamed from: b */
    public List m3525b() {
        return this.f3315b;
    }

    /* renamed from: c */
    public List m3526c() {
        return this.f3314a;
    }

    /* renamed from: d */
    public List m3527d() {
        return this.f3316c;
    }

    /* renamed from: e */
    public boolean m3528e() {
        return this.f3317d > 0;
    }
}
