package f30;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17423u;
import j30.C17424v;
import j30.C17425w;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17668n;
import k30.C17669o;
import x20.InterfaceC22893p;

/* renamed from: f30.i */
/* loaded from: classes.dex */
public final class C14417i extends AbstractC14128d {

    /* renamed from: f30.i$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22893p mo15665a(C17423u c17423u) throws GeneralSecurityException {
            HashType hashTypeM56913L = c17423u.m56889N().m56913L();
            SecretKeySpec secretKeySpec = new SecretKeySpec(c17423u.m56888M().toByteArray(), "HMAC");
            int iM56914M = c17423u.m56889N().m56914M();
            int i11 = c.f42664a[hashTypeM56913L.ordinal()];
            if (i11 == 1) {
                return new C17669o(new C17668n("HMACSHA1", secretKeySpec), iM56914M);
            }
            if (i11 == 2) {
                return new C17669o(new C17668n("HMACSHA224", secretKeySpec), iM56914M);
            }
            if (i11 == 3) {
                return new C17669o(new C17668n("HMACSHA256", secretKeySpec), iM56914M);
            }
            if (i11 == 4) {
                return new C17669o(new C17668n("HMACSHA384", secretKeySpec), iM56914M);
            }
            if (i11 == 5) {
                return new C17669o(new C17668n("HMACSHA512", secretKeySpec), iM56914M);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* renamed from: f30.i$b */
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
            map.put("HMAC_SHA256_128BITTAG", C14417i.m50807m(32, 16, hashType, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("HMAC_SHA256_128BITTAG_RAW", C14417i.m50807m(32, 16, hashType, outputPrefixType2));
            map.put("HMAC_SHA256_256BITTAG", C14417i.m50807m(32, 32, hashType, outputPrefixType));
            map.put("HMAC_SHA256_256BITTAG_RAW", C14417i.m50807m(32, 32, hashType, outputPrefixType2));
            HashType hashType2 = HashType.SHA512;
            map.put("HMAC_SHA512_128BITTAG", C14417i.m50807m(64, 16, hashType2, outputPrefixType));
            map.put("HMAC_SHA512_128BITTAG_RAW", C14417i.m50807m(64, 16, hashType2, outputPrefixType2));
            map.put("HMAC_SHA512_256BITTAG", C14417i.m50807m(64, 32, hashType2, outputPrefixType));
            map.put("HMAC_SHA512_256BITTAG_RAW", C14417i.m50807m(64, 32, hashType2, outputPrefixType2));
            map.put("HMAC_SHA512_512BITTAG", C14417i.m50807m(64, 64, hashType2, outputPrefixType));
            map.put("HMAC_SHA512_512BITTAG_RAW", C14417i.m50807m(64, 64, hashType2, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17423u mo15667a(C17424v c17424v) {
            return (C17423u) C17423u.m56884P().m56892A(C14417i.this.m50810n()).m56894z(c17424v.m56904M()).m56893y(ByteString.copyFrom(AbstractC17670p.m57574c(c17424v.m56903L()))).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17424v mo15669d(ByteString byteString) {
            return C17424v.m56900O(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17424v c17424v) throws GeneralSecurityException {
            if (c17424v.m56903L() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            C14417i.m50809r(c17424v.m56904M());
        }
    }

    /* renamed from: f30.i$c */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42664a;

        static {
            int[] iArr = new int[HashType.values().length];
            f42664a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42664a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42664a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42664a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42664a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C14417i() {
        super(C17423u.class, new a(InterfaceC22893p.class));
    }

    /* renamed from: m */
    public static AbstractC14128d.a.C23707a m50807m(int i11, int i12, HashType hashType, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new AbstractC14128d.a.C23707a((C17424v) C17424v.m56899N().m56906z((C17425w) C17425w.m56911N().m56916y(hashType).m56917z(i12).m42182m()).m56905y(i11).m42182m(), outputPrefixType);
    }

    /* renamed from: p */
    public static void m50808p(boolean z11) {
        AbstractC11786d.m41995k(new C14417i(), z11);
    }

    /* renamed from: r */
    public static void m50809r(C17425w c17425w) throws GeneralSecurityException {
        if (c17425w.m56914M() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i11 = c.f42664a[c17425w.m56913L().ordinal()];
        if (i11 == 1) {
            if (c17425w.m56914M() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i11 == 2) {
            if (c17425w.m56914M() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i11 == 3) {
            if (c17425w.m56914M() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i11 == 4) {
            if (c17425w.m56914M() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i11 != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (c17425w.m56914M() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // e30.AbstractC14128d
    /* renamed from: a */
    public TinkFipsUtil.AlgorithmFipsCompatibility mo50008a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17424v.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: n */
    public int m50810n() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C17423u mo15660h(ByteString byteString) {
        return C17423u.m56885Q(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17423u c17423u) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17423u.m56890O(), m50810n());
        if (c17423u.m56888M().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        m50809r(c17423u.m56889N());
    }
}
