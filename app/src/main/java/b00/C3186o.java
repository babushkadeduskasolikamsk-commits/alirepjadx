package b00;

import b00.C3170k;
import com.google.android.gms.common.Feature;
import d00.AbstractC13910m;

/* renamed from: b00.o */
/* loaded from: classes5.dex */
public class C3186o {

    /* renamed from: a */
    public final AbstractC3182n f11501a;

    /* renamed from: b */
    public final AbstractC3218w f11502b;

    /* renamed from: c */
    public final Runnable f11503c;

    /* renamed from: b00.o$a */
    public static class a {

        /* renamed from: a */
        public InterfaceC3190p f11504a;

        /* renamed from: b */
        public InterfaceC3190p f11505b;

        /* renamed from: d */
        public C3170k f11507d;

        /* renamed from: e */
        public Feature[] f11508e;

        /* renamed from: g */
        public int f11510g;

        /* renamed from: c */
        public Runnable f11506c = new Runnable() { // from class: b00.v1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        };

        /* renamed from: f */
        public boolean f11509f = true;

        public /* synthetic */ a(byte[] bArr) {
        }

        /* renamed from: a */
        public C3186o m14799a() {
            AbstractC13910m.m49325b(this.f11504a != null, "Must set register function");
            AbstractC13910m.m49325b(this.f11505b != null, "Must set unregister function");
            AbstractC13910m.m49325b(this.f11507d != null, "Must set holder");
            return new C3186o(new C3208t1(this, this.f11507d, this.f11508e, this.f11509f, this.f11510g), new C3212u1(this, (C3170k.a) AbstractC13910m.m49336m(this.f11507d.m14735b(), "Key must not be null")), this.f11506c, null);
        }

        /* renamed from: b */
        public a m14800b(InterfaceC3190p interfaceC3190p) {
            this.f11504a = interfaceC3190p;
            return this;
        }

        /* renamed from: c */
        public a m14801c(int i11) {
            this.f11510g = i11;
            return this;
        }

        /* renamed from: d */
        public a m14802d(InterfaceC3190p interfaceC3190p) {
            this.f11505b = interfaceC3190p;
            return this;
        }

        /* renamed from: e */
        public a m14803e(C3170k c3170k) {
            this.f11507d = c3170k;
            return this;
        }

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3190p m14804f() {
            return this.f11504a;
        }

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3190p m14805g() {
            return this.f11505b;
        }
    }

    public /* synthetic */ C3186o(AbstractC3182n abstractC3182n, AbstractC3218w abstractC3218w, Runnable runnable, byte[] bArr) {
        this.f11501a = abstractC3182n;
        this.f11502b = abstractC3218w;
        this.f11503c = runnable;
    }

    /* renamed from: a */
    public static a m14798a() {
        return new a(null);
    }
}
