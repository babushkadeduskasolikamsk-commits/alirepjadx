package y20;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import e30.AbstractC14128d;
import e30.AbstractC14135k;
import j30.C17406f;
import j30.C17408g;
import j30.C17410h;
import java.security.GeneralSecurityException;
import k30.AbstractC17670p;
import k30.AbstractC17672r;
import k30.C17655a;
import k30.InterfaceC17666l;

/* renamed from: y20.d */
/* loaded from: classes5.dex */
public class C23114d extends AbstractC14128d {

    /* renamed from: y20.d$a */
    public class a extends AbstractC14135k {
        public a(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14135k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC17666l mo15665a(C17406f c17406f) {
            return new C17655a(c17406f.m56728M().toByteArray(), c17406f.m56729N().m56765K());
        }
    }

    /* renamed from: y20.d$b */
    public class b extends AbstractC14128d.a {
        public b(Class cls) {
            super(cls);
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C17406f mo15667a(C17408g c17408g) {
            return (C17406f) C17406f.m56724P().m56734z(c17408g.m56755M()).m56733y(ByteString.copyFrom(AbstractC17670p.m57574c(c17408g.m56754L()))).m56732A(C23114d.this.m73129l()).m42182m();
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C17408g mo15669d(ByteString byteString) {
            return C17408g.m56751O(byteString, C11893o.m42790b());
        }

        @Override // e30.AbstractC14128d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo15670e(C17408g c17408g) throws GeneralSecurityException {
            AbstractC17672r.m57578a(c17408g.m56754L());
            C23114d.this.m73132o(c17408g.m56755M());
        }
    }

    public C23114d() {
        super(C17406f.class, new a(InterfaceC17666l.class));
    }

    @Override // e30.AbstractC14128d
    /* renamed from: d */
    public String mo15657d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // e30.AbstractC14128d
    /* renamed from: f */
    public AbstractC14128d.a mo15658f() {
        return new b(C17408g.class);
    }

    @Override // e30.AbstractC14128d
    /* renamed from: g */
    public KeyData.KeyMaterialType mo15659g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    /* renamed from: l */
    public int m73129l() {
        return 0;
    }

    @Override // e30.AbstractC14128d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C17406f mo15660h(ByteString byteString) {
        return C17406f.m56725Q(byteString, C11893o.m42790b());
    }

    @Override // e30.AbstractC14128d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo15661j(C17406f c17406f) throws GeneralSecurityException {
        AbstractC17672r.m57580c(c17406f.m56730O(), m73129l());
        AbstractC17672r.m57578a(c17406f.m56728M().size());
        m73132o(c17406f.m56729N());
    }

    /* renamed from: o */
    public final void m73132o(C17410h c17410h) throws GeneralSecurityException {
        if (c17410h.m56765K() < 12 || c17410h.m56765K() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }
}
