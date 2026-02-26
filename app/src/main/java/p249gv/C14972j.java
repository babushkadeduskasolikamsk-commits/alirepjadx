package p249gv;

import androidx.core.util.InterfaceC1611f;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p197ev.InterfaceC14298b;
import p659uv.AbstractC22287a;
import p659uv.AbstractC22289c;
import tv.AbstractC21945k;
import tv.AbstractC21946l;
import tv.C21942h;

/* renamed from: gv.j */
/* loaded from: classes.dex */
public class C14972j {

    /* renamed from: a */
    public final C21942h f44254a = new C21942h(1000);

    /* renamed from: b */
    public final InterfaceC1611f f44255b = AbstractC22287a.m70962d(10, new a());

    /* renamed from: gv.j$a */
    public class a implements AbstractC22287a.d {
        public a() {
        }

        @Override // p659uv.AbstractC22287a.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b mo31560a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* renamed from: gv.j$b */
    public static final class b implements AbstractC22287a.f {

        /* renamed from: a */
        public final MessageDigest f44257a;

        /* renamed from: b */
        public final AbstractC22289c f44258b = AbstractC22289c.m70974a();

        public b(MessageDigest messageDigest) {
            this.f44257a = messageDigest;
        }

        @Override // p659uv.AbstractC22287a.f
        /* renamed from: e */
        public AbstractC22289c mo31402e() {
            return this.f44258b;
        }
    }

    /* renamed from: a */
    public final String m52383a(InterfaceC14298b interfaceC14298b) {
        b bVar = (b) AbstractC21945k.m70053d(this.f44255b.mo7160b());
        try {
            interfaceC14298b.updateDiskCacheKey(bVar.f44257a);
            return AbstractC21946l.m70079y(bVar.f44257a.digest());
        } finally {
            this.f44255b.mo7159a(bVar);
        }
    }

    /* renamed from: b */
    public String m52384b(InterfaceC14298b interfaceC14298b) {
        String strM52383a;
        synchronized (this.f44254a) {
            strM52383a = (String) this.f44254a.get(interfaceC14298b);
        }
        if (strM52383a == null) {
            strM52383a = m52383a(interfaceC14298b);
        }
        synchronized (this.f44254a) {
            this.f44254a.put(interfaceC14298b, strM52383a);
        }
        return strM52383a;
    }
}
