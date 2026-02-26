package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17407f0;
import j30.C17409g0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17673s;
import x20.InterfaceC22878a;

/* renamed from: y20.l */
/* loaded from: classes.dex */
public class C23122l extends AbstractC14128d {

    /* renamed from: y20.l$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17407f0 c17407f0) {
            return new C17673s(c17407f0.m56742K().toByteArray());
        }
    }

    public C23122l() {
        super(C17407f0.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: m */
    public static void m73193m(boolean z11) {
        AbstractC11786d.m41995k(new C23122l(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17409g0.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: k */
    public int m73194k() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C17407f0 mo15660h(ByteString byteString) {
        return C17407f0.m56739N(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17407f0 c17407f0) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17407f0.m56743L(), m73194k());
        if (c17407f0.m56742K().size() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* renamed from: y20.l$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            map.put("XCHACHA20_POLY1305", new AbstractC14128d.a.C23707a(C17409g0.m56759I(), KeyTemplate.OutputPrefixType.TINK));
            map.put("XCHACHA20_POLY1305_RAW", new AbstractC14128d.a.C23707a(C17409g0.m56759I(), KeyTemplate.OutputPrefixType.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17407f0 mo15667a(C17409g0 c17409g0) {
            return (C17407f0) C17407f0.m56738M().m56745z(C23122l.this.m73194k()).m56744y(ByteString.copyFrom(AbstractC17670p.m57574c(32))).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17409g0 mo15669d(ByteString byteString) {
            return C17409g0.m56760J(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17409g0 c17409g0) {
        }
    }
}
