package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17411i;
import j30.C17412j;
import j30.C17413k;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17656b;
import x20.InterfaceC22878a;

/* renamed from: y20.e */
/* loaded from: classes.dex */
public final class C23115e extends AbstractC14128d {

    /* renamed from: y20.e$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17411i c17411i) {
            return new C17656b(c17411i.m56776L().toByteArray(), c17411i.m56777M().m56799K());
        }
    }

    /* renamed from: y20.e$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: c */
        public Map mo15668c() {
            HashMap map = new HashMap();
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("AES128_EAX", C23115e.m73138l(16, 16, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("AES128_EAX_RAW", C23115e.m73138l(16, 16, outputPrefixType2));
            map.put("AES256_EAX", C23115e.m73138l(32, 16, outputPrefixType));
            map.put("AES256_EAX_RAW", C23115e.m73138l(32, 16, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17411i mo15667a(C17412j c17412j) {
            return (C17411i) C17411i.m56772O().m56781y(ByteString.copyFrom(AbstractC17670p.m57574c(c17412j.m56790K()))).m56782z(c17412j.m56791L()).m56780A(C23115e.this.m73140m()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17412j mo15669d(ByteString byteString) {
            return C17412j.m56787N(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17412j c17412j) throws GeneralSecurityException {
            AbstractC17672r.m57578a(c17412j.m56790K());
            if (c17412j.m56791L().m56799K() != 12 && c17412j.m56791L().m56799K() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    public C23115e() {
        super(C17411i.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: l */
    public static AbstractC14128d.a.C23707a m73138l(int i11, int i12, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new AbstractC14128d.a.C23707a((C17412j) C17412j.m56786M().m56792y(i11).m56793z((C17413k) C17413k.m56797L().m56800y(i12).m42182m()).m42182m(), outputPrefixType);
    }

    /* renamed from: o */
    public static void m73139o(boolean z11) {
        AbstractC11786d.m41995k(new C23115e(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17412j.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: m */
    public int m73140m() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C17411i mo15660h(ByteString byteString) {
        return C17411i.m56773P(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17411i c17411i) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17411i.m56778N(), m73140m());
        AbstractC17672r.m57578a(c17411i.m56776L().size());
        if (c17411i.m56777M().m56799K() != 12 && c17411i.m56777M().m56799K() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
