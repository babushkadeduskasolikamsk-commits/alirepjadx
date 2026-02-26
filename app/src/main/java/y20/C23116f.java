package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17414l;
import j30.C17415m;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17657c;
import x20.InterfaceC22878a;

/* renamed from: y20.f */
/* loaded from: classes.dex */
public final class C23116f extends AbstractC14128d {

    /* renamed from: y20.f$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17414l c17414l) {
            return new C17657c(c17414l.m56808K().toByteArray());
        }
    }

    /* renamed from: y20.f$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("AES128_GCM", C23116f.m73148l(16, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("AES128_GCM_RAW", C23116f.m73148l(16, outputPrefixType2));
            map.put("AES256_GCM", C23116f.m73148l(32, outputPrefixType));
            map.put("AES256_GCM_RAW", C23116f.m73148l(32, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17414l mo15667a(C17415m c17415m) {
            return (C17414l) C17414l.m56804M().m56810y(ByteString.copyFrom(AbstractC17670p.m57574c(c17415m.m56817J()))).m56811z(C23116f.this.m73150m()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17415m mo15669d(ByteString byteString) {
            return C17415m.m56815L(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17415m c17415m) throws InvalidAlgorithmParameterException {
            AbstractC17672r.m57578a(c17415m.m56817J());
        }
    }

    public C23116f() {
        super(C17414l.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: l */
    public static AbstractC14128d.a.C23707a m73148l(int i11, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new AbstractC14128d.a.C23707a((C17415m) C17415m.m56814K().m56818y(i11).m42182m(), outputPrefixType);
    }

    /* renamed from: o */
    public static void m73149o(boolean z11) {
        AbstractC11786d.m41995k(new C23116f(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: a */
    public TinkFipsUtil.AlgorithmFipsCompatibility mo50008a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17415m.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: m */
    public int m73150m() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C17414l mo15660h(ByteString byteString) {
        return C17414l.m56805N(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17414l c17414l) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17414l.m56809L(), m73150m());
        AbstractC17672r.m57578a(c17414l.m56808K().size());
    }
}
