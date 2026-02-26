package ci;

import kotlin.jvm.internal.Intrinsics;
import p745xh.C22991a;

/* renamed from: ci.b */
/* loaded from: classes.dex */
public class C3698b implements InterfaceC3699c {

    /* renamed from: a */
    public final String f12625a;

    /* renamed from: b */
    public final String f12626b;

    public C3698b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f12625a = key;
        this.f12626b = "firebase";
    }

    @Override // ci.InterfaceC3699c
    public String getKey() {
        return this.f12625a;
    }

    @Override // ci.InterfaceC3699c
    public String getTypeName() {
        return this.f12626b;
    }

    @Override // ci.InterfaceC3699c
    public String getValue() {
        String strM72855n = C22991a.f68269m.m72855n(getKey());
        if (strM72855n.length() > 0) {
            return strM72855n;
        }
        return null;
    }
}
