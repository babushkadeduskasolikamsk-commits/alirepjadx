package com.google.firebase.remoteconfig.internal;

import com.google.firebase.remoteconfig.C12259m;
import com.google.firebase.remoteconfig.InterfaceC12258l;

/* renamed from: com.google.firebase.remoteconfig.internal.e */
/* loaded from: classes5.dex */
public class C12252e implements InterfaceC12258l {

    /* renamed from: a */
    public final long f36832a;

    /* renamed from: b */
    public final int f36833b;

    /* renamed from: c */
    public final C12259m f36834c;

    /* renamed from: com.google.firebase.remoteconfig.internal.e$b */
    public static class b {

        /* renamed from: a */
        public long f36835a;

        /* renamed from: b */
        public int f36836b;

        /* renamed from: c */
        public C12259m f36837c;

        /* renamed from: a */
        public C12252e m44271a() {
            return new C12252e(this.f36835a, this.f36836b, this.f36837c);
        }

        /* renamed from: b */
        public b m44272b(C12259m c12259m) {
            this.f36837c = c12259m;
            return this;
        }

        /* renamed from: c */
        public b m44273c(int i11) {
            this.f36836b = i11;
            return this;
        }

        /* renamed from: d */
        public b m44274d(long j11) {
            this.f36835a = j11;
            return this;
        }

        public b() {
        }
    }

    /* renamed from: b */
    public static b m44269b() {
        return new b();
    }

    @Override // com.google.firebase.remoteconfig.InterfaceC12258l
    /* renamed from: a */
    public int mo44270a() {
        return this.f36833b;
    }

    public C12252e(long j11, int i11, C12259m c12259m) {
        this.f36832a = j11;
        this.f36833b = i11;
        this.f36834c = c12259m;
    }
}
