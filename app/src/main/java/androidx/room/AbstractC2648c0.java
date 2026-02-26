package androidx.room;

import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;

/* renamed from: androidx.room.c0 */
/* loaded from: classes3.dex */
public abstract class AbstractC2648c0 implements InterfaceC2664d0 {

    /* renamed from: a */
    public final int f9697a;

    /* renamed from: b */
    public final String f9698b;

    /* renamed from: c */
    public final String f9699c;

    /* renamed from: androidx.room.c0$a */
    public static final class a {

        /* renamed from: a */
        public final boolean f9700a;

        /* renamed from: b */
        public final String f9701b;

        public a(boolean z11, String str) {
            this.f9700a = z11;
            this.f9701b = str;
        }
    }

    public AbstractC2648c0(int i11, String identityHash, String legacyIdentityHash) {
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyIdentityHash, "legacyIdentityHash");
        this.f9697a = i11;
        this.f9698b = identityHash;
        this.f9699c = legacyIdentityHash;
    }

    /* renamed from: a */
    public abstract void mo12762a(InterfaceC3283b interfaceC3283b);

    /* renamed from: b */
    public abstract void mo12763b(InterfaceC3283b interfaceC3283b);

    /* renamed from: c */
    public final String m12764c() {
        return this.f9698b;
    }

    /* renamed from: d */
    public final String m12765d() {
        return this.f9699c;
    }

    /* renamed from: e */
    public final int m12766e() {
        return this.f9697a;
    }

    /* renamed from: f */
    public abstract void mo12767f(InterfaceC3283b interfaceC3283b);

    /* renamed from: g */
    public abstract void mo12768g(InterfaceC3283b interfaceC3283b);

    /* renamed from: h */
    public abstract void mo12769h(InterfaceC3283b interfaceC3283b);

    /* renamed from: i */
    public abstract void mo12770i(InterfaceC3283b interfaceC3283b);

    /* renamed from: j */
    public abstract a mo12771j(InterfaceC3283b interfaceC3283b);
}
