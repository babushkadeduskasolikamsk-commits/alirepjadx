package y20;

import com.google.crypto.tink.AbstractC11786d;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17401c0;
import j30.C17403d0;
import java.security.GeneralSecurityException;
import k30.AbstractC17672r;
import x20.AbstractC22892o;
import x20.InterfaceC22878a;

/* renamed from: y20.k */
/* loaded from: classes.dex */
public class C23121k extends AbstractC14128d {

    /* renamed from: y20.k$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC22878a mo15665a(C17401c0 c17401c0) {
            String strM56704K = c17401c0.m56680K().m56704K();
            return new C23120j(c17401c0.m56680K().m56703J(), AbstractC22892o.m72546a(strM56704K).mo49455b(strM56704K));
        }
    }

    /* renamed from: y20.k$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17401c0 mo15667a(C17403d0 c17403d0) {
            return (C17401c0) C17401c0.m56677M().m56683y(c17403d0).m56684z(C23121k.this.m73186k()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17403d0 mo15669d(ByteString byteString) {
            return C17403d0.m56702M(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17403d0 c17403d0) throws GeneralSecurityException {
            if (c17403d0.m56704K().isEmpty() || !c17403d0.m56705L()) {
                throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
            }
        }
    }

    public C23121k() {
        super(C17401c0.class, new a(InterfaceC22878a.class));
    }

    /* renamed from: m */
    public static void m73185m(boolean z11) {
        AbstractC11786d.m41995k(new C23121k(), z11);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17403d0.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.REMOTE;
    }

    /* renamed from: k */
    public int m73186k() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C17401c0 mo15660h(ByteString byteString) {
        return C17401c0.m56678N(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17401c0 c17401c0) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17401c0.m56681L(), m73186k());
    }
}
