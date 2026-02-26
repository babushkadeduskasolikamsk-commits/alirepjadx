package f30;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17396a;
import j30.C17398b;
import j30.C17400c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17667m;
import k30.C17669o;
import x20.InterfaceC22893p;

/* renamed from: f30.b */
/* loaded from: classes.dex */
public final class C14410b extends AbstractC14128d {

    /* renamed from: f30.b$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22893p mo15665a(C17396a c17396a) {
            return new C17669o(new C17667m(c17396a.m56632L().toByteArray()), c17396a.m56633M().m56671K());
        }
    }

    /* renamed from: f30.b$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            C17398b c17398b = (C17398b) C17398b.m56655M().m56661y(32).m56662z((C17400c) C17400c.m56670L().m56673y(16).m42182m()).m42182m();
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("AES_CMAC", new AbstractC14128d.a.C23707a(c17398b, outputPrefixType));
            map.put("AES256_CMAC", new AbstractC14128d.a.C23707a((C17398b) C17398b.m56655M().m56661y(32).m56662z((C17400c) C17400c.m56670L().m56673y(16).m42182m()).m42182m(), outputPrefixType));
            map.put("AES256_CMAC_RAW", new AbstractC14128d.a.C23707a((C17398b) C17398b.m56655M().m56661y(32).m56662z((C17400c) C17400c.m56670L().m56673y(16).m42182m()).m42182m(), KeyTemplate.OutputPrefixType.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17396a mo15667a(C17398b c17398b) {
            return (C17396a) C17396a.m56630O().m56638A(0).m56639y(ByteString.copyFrom(AbstractC17670p.m57574c(c17398b.m56658K()))).m56640z(c17398b.m56659L()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17398b mo15669d(ByteString byteString) {
            return C17398b.m56656N(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17398b c17398b) throws GeneralSecurityException {
            C14410b.m50785q(c17398b.m56659L());
            C14410b.m50786r(c17398b.m56658K());
        }
    }

    public C14410b() {
        super(C17396a.class, new a(InterfaceC22893p.class));
    }

    /* renamed from: o */
    public static void m50784o(boolean z11) {
        AbstractC11786d.m41995k(new C14410b(), z11);
        AbstractC14416h.m50802d();
    }

    /* renamed from: q */
    public static void m50785q(C17400c c17400c) throws GeneralSecurityException {
        if (c17400c.m56671K() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c17400c.m56671K() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* renamed from: r */
    public static void m50786r(int i11) throws GeneralSecurityException {
        if (i11 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17398b.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: m */
    public int m50787m() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C17396a mo15660h(ByteString byteString) {
        return C17396a.m56631P(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17396a c17396a) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17396a.m56634N(), m50787m());
        m50786r(c17396a.m56632L().size());
        m50785q(c17396a.m56633M());
    }
}
