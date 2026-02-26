package y20;

import a30.C0107a;
import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17416n;
import j30.C17417o;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import x20.InterfaceC22878a;

/* renamed from: y20.g */
/* loaded from: classes.dex */
public final class C23117g extends AbstractC14128d {

    /* renamed from: y20.g$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17416n c17416n) {
            return new C0107a(c17416n.m56826K().toByteArray());
        }
    }

    /* renamed from: y20.g$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("AES128_GCM_SIV", C23117g.m73159m(16, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("AES128_GCM_SIV_RAW", C23117g.m73159m(16, outputPrefixType2));
            map.put("AES256_GCM_SIV", C23117g.m73159m(32, outputPrefixType));
            map.put("AES256_GCM_SIV_RAW", C23117g.m73159m(32, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17416n mo15667a(C17417o c17417o) {
            return (C17416n) C17416n.m56822M().m56828y(ByteString.copyFrom(AbstractC17670p.m57574c(c17417o.m56835J()))).m56829z(C23117g.this.m73161n()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17417o mo15669d(ByteString byteString) {
            return C17417o.m56833L(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17417o c17417o) throws InvalidAlgorithmParameterException {
            AbstractC17672r.m57578a(c17417o.m56835J());
        }
    }

    public C23117g() {
        super(C17416n.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: l */
    public static boolean m73158l() throws NoSuchPaddingException, NoSuchAlgorithmException {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static AbstractC14128d.a.C23707a m73159m(int i11, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new AbstractC14128d.a.C23707a((C17417o) C17417o.m56832K().m56836y(i11).m42182m(), outputPrefixType);
    }

    /* renamed from: p */
    public static void m73160p(boolean z11) {
        if (m73158l()) {
            AbstractC11786d.m41995k(new C23117g(), z11);
        }
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17417o.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: n */
    public int m73161n() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C17416n mo15660h(ByteString byteString) {
        return C17416n.m56823N(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17416n c17416n) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17416n.m56827L(), m73161n());
        AbstractC17672r.m57578a(c17416n.m56826K().size());
    }
}
