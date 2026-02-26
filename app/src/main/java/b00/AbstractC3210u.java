package b00;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C8907a;
import d00.AbstractC13910m;
import i10.C15270j;

/* renamed from: b00.u */
/* loaded from: classes.dex */
public abstract class AbstractC3210u {

    /* renamed from: a */
    public final Feature[] f11565a;

    /* renamed from: b */
    public final boolean f11566b;

    /* renamed from: c */
    public final int f11567c;

    /* renamed from: b00.u$a */
    public static class a {

        /* renamed from: a */
        public InterfaceC3190p f11568a;

        /* renamed from: c */
        public Feature[] f11570c;

        /* renamed from: b */
        public boolean f11569b = true;

        /* renamed from: d */
        public int f11571d = 0;

        public /* synthetic */ a(byte[] bArr) {
        }

        /* renamed from: a */
        public AbstractC3210u m14838a() {
            AbstractC13910m.m49325b(this.f11568a != null, "execute parameter required");
            return new C3131a2(this, this.f11570c, this.f11569b, this.f11571d);
        }

        /* renamed from: b */
        public a m14839b(InterfaceC3190p interfaceC3190p) {
            this.f11568a = interfaceC3190p;
            return this;
        }

        /* renamed from: c */
        public a m14840c(boolean z11) {
            this.f11569b = z11;
            return this;
        }

        /* renamed from: d */
        public a m14841d(Feature... featureArr) {
            this.f11570c = featureArr;
            return this;
        }

        /* renamed from: e */
        public a m14842e(int i11) {
            this.f11571d = i11;
            return this;
        }

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3190p m14843f() {
            return this.f11568a;
        }
    }

    public AbstractC3210u(Feature[] featureArr, boolean z11, int i11) {
        this.f11565a = featureArr;
        boolean z12 = false;
        if (featureArr != null && z11) {
            z12 = true;
        }
        this.f11566b = z12;
        this.f11567c = i11;
    }

    /* renamed from: a */
    public static a m14834a() {
        return new a(null);
    }

    /* renamed from: b */
    public abstract void mo14585b(C8907a.b bVar, C15270j c15270j);

    /* renamed from: c */
    public boolean m14835c() {
        return this.f11566b;
    }

    /* renamed from: d */
    public final Feature[] m14836d() {
        return this.f11565a;
    }

    /* renamed from: e */
    public final int m14837e() {
        return this.f11567c;
    }
}
