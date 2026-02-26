package c30;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17418p;
import j30.C17419q;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17658d;
import x20.InterfaceC22881d;

/* renamed from: c30.a */
/* loaded from: classes.dex */
public final class C3588a extends AbstractC14128d {

    /* renamed from: c30.a$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22881d mo15665a(C17418p c17418p) {
            return new C17658d(c17418p.m56844K().toByteArray());
        }
    }

    /* renamed from: c30.a$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            map.put("AES256_SIV", new AbstractC14128d.a.C23707a((C17419q) C17419q.m56850K().m56854y(64).m42182m(), KeyTemplate.OutputPrefixType.TINK));
            map.put("AES256_SIV_RAW", new AbstractC14128d.a.C23707a((C17419q) C17419q.m56850K().m56854y(64).m42182m(), KeyTemplate.OutputPrefixType.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17418p mo15667a(C17419q c17419q) {
            return (C17418p) C17418p.m56840M().m56846y(ByteString.copyFrom(AbstractC17670p.m57574c(c17419q.m56853J()))).m56847z(C3588a.this.m15662k()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17419q mo15669d(ByteString byteString) {
            return C17419q.m56851L(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17419q c17419q) throws InvalidAlgorithmParameterException {
            if (c17419q.m56853J() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + c17419q.m56853J() + ". Valid keys must have 64 bytes.");
        }
    }

    public C3588a() {
        super(C17418p.class, new a(InterfaceC22881d.class));
    }

    /* renamed from: m */
    public static void m15656m(boolean z11) {
        AbstractC11786d.m41995k(new C3588a(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17419q.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: k */
    public int m15662k() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C17418p mo15660h(ByteString byteString) {
        return C17418p.m56841N(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17418p c17418p) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17418p.m56845L(), m15662k());
        if (c17418p.m56844K().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + c17418p.m56844K().size() + ". Valid keys must have 64 bytes.");
    }
}
