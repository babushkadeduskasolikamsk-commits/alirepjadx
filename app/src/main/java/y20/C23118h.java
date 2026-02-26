package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17420r;
import j30.C17421s;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17661g;
import x20.InterfaceC22878a;

/* renamed from: y20.h */
/* loaded from: classes.dex */
public class C23118h extends AbstractC14128d {

    /* renamed from: y20.h$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17420r c17420r) {
            return new C17661g(c17420r.m56862K().toByteArray());
        }
    }

    public C23118h() {
        super(C17420r.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: m */
    public static void m73168m(boolean z11) {
        AbstractC11786d.m41995k(new C23118h(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17421s.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: k */
    public int m73169k() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C17420r mo15660h(ByteString byteString) {
        return C17420r.m56859N(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17420r c17420r) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17420r.m56863L(), m73169k());
        if (c17420r.m56862K().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* renamed from: y20.h$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            map.put("CHACHA20_POLY1305", new AbstractC14128d.a.C23707a(C17421s.m56867I(), KeyTemplate.OutputPrefixType.TINK));
            map.put("CHACHA20_POLY1305_RAW", new AbstractC14128d.a.C23707a(C17421s.m56867I(), KeyTemplate.OutputPrefixType.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17420r mo15667a(C17421s c17421s) {
            return (C17420r) C17420r.m56858M().m56865z(C23118h.this.m73169k()).m56864y(ByteString.copyFrom(AbstractC17670p.m57574c(32))).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17421s mo15669d(ByteString byteString) {
            return C17421s.m56868J(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17421s c17421s) {
        }
    }
}
