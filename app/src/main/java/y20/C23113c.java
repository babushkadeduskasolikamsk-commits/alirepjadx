package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import f30.C14417i;
import j30.C17402d;
import j30.C17404e;
import j30.C17406f;
import j30.C17408g;
import j30.C17410h;
import j30.C17423u;
import j30.C17424v;
import j30.C17425w;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k30.AbstractC17672r;
import k30.C17662h;
import k30.InterfaceC17666l;
import x20.InterfaceC22878a;
import x20.InterfaceC22893p;

/* renamed from: y20.c */
/* loaded from: classes.dex */
public final class C23113c extends AbstractC14128d {

    /* renamed from: y20.c$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17402d c17402d) {
            return new C17662h((InterfaceC17666l) new C23114d().m50011e(c17402d.m56692L(), InterfaceC17666l.class), (InterfaceC22893p) new C14417i().m50011e(c17402d.m56693M(), InterfaceC22893p.class), c17402d.m56693M().m56889N().m56914M());
        }
    }

    /* renamed from: y20.c$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("AES128_CTR_HMAC_SHA256", C23113c.m73118l(16, 16, 32, 16, hashType, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("AES128_CTR_HMAC_SHA256_RAW", C23113c.m73118l(16, 16, 32, 16, hashType, outputPrefixType2));
            map.put("AES256_CTR_HMAC_SHA256", C23113c.m73118l(32, 16, 32, 32, hashType, outputPrefixType));
            map.put("AES256_CTR_HMAC_SHA256_RAW", C23113c.m73118l(32, 16, 32, 32, hashType, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17402d mo15667a(C17404e c17404e) {
            C17406f c17406f = (C17406f) new C23114d().mo15658f().mo15667a(c17404e.m56711K());
            return (C17402d) C17402d.m56689O().m56698y(c17406f).m56699z((C17423u) new C14417i().mo15658f().mo15667a(c17404e.m56712L())).m56697A(C23113c.this.m73121n()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17404e mo15669d(ByteString byteString) {
            return C17404e.m56710N(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17404e c17404e) throws InvalidAlgorithmParameterException {
            new C23114d().mo15658f().mo15670e(c17404e.m56711K());
            new C14417i().mo15658f().mo15670e(c17404e.m56712L());
            AbstractC17672r.m57578a(c17404e.m56711K().m56754L());
        }
    }

    public C23113c() {
        super(C17402d.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: l */
    public static AbstractC14128d.a.C23707a m73118l(int i11, int i12, int i13, int i14, HashType hashType, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new AbstractC14128d.a.C23707a(m73119m(i11, i12, i13, i14, hashType), outputPrefixType);
    }

    /* renamed from: m */
    public static C17404e m73119m(int i11, int i12, int i13, int i14, HashType hashType) {
        C17408g c17408g = (C17408g) C17408g.m56750N().m56757z((C17410h) C17410h.m56764L().m56767y(i12).m42182m()).m56756y(i11).m42182m();
        return (C17404e) C17404e.m56709M().m56715y(c17408g).m56716z((C17424v) C17424v.m56899N().m56906z((C17425w) C17425w.m56911N().m56916y(hashType).m56917z(i14).m42182m()).m56905y(i13).m42182m()).m42182m();
    }

    /* renamed from: p */
    public static void m73120p(boolean z11) {
        AbstractC11786d.m41995k(new C23113c(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: a */
    public TinkFipsUtil.AlgorithmFipsCompatibility mo50008a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17404e.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: n */
    public int m73121n() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C17402d mo15660h(ByteString byteString) {
        return C17402d.m56690P(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17402d c17402d) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17402d.m56694N(), m73121n());
        new C23114d().mo15661j(c17402d.m56692L());
        new C14417i().mo15661j(c17402d.m56693M());
    }
}
