package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17397a0;
import j30.C17399b0;
import java.security.GeneralSecurityException;
import k30.AbstractC17672r;
import x20.AbstractC22892o;
import x20.InterfaceC22878a;

/* renamed from: y20.i */
/* loaded from: classes.dex */
public class C23119i extends AbstractC14128d {

    /* renamed from: y20.i$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17397a0 c17397a0) {
            String strM56666J = c17397a0.m56647K().m56666J();
            return AbstractC22892o.m72546a(strM56666J).mo49455b(strM56666J);
        }
    }

    public C23119i() {
        super(C17397a0.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: m */
    public static void m73176m(boolean z11) {
        AbstractC11786d.m41995k(new C23119i(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17399b0.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.REMOTE;
    }

    /* renamed from: k */
    public int m73177k() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C17397a0 mo15660h(ByteString byteString) {
        return C17397a0.m56645N(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17397a0 c17397a0) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17397a0.m56648L(), m73177k());
    }

    /* renamed from: y20.i$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17397a0 mo15667a(C17399b0 c17399b0) {
            return (C17397a0) C17397a0.m56644M().m56650y(c17399b0).m56651z(C23119i.this.m73177k()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17399b0 mo15669d(ByteString byteString) {
            return C17399b0.m56665K(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17399b0 c17399b0) {
        }
    }
}
