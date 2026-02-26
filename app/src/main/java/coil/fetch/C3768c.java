package coil.fetch;

import coil.ImageLoader;
import coil.decode.AbstractC3752p;
import coil.decode.DataSource;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import okio.C19781e;

/* renamed from: coil.fetch.c */
/* loaded from: classes3.dex */
public final class C3768c implements InterfaceC3773h {

    /* renamed from: a */
    public final ByteBuffer f12859a;

    /* renamed from: b */
    public final C3799k f12860b;

    /* renamed from: coil.fetch.c$a */
    public static final class a implements InterfaceC3773h.a {
        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(ByteBuffer byteBuffer, C3799k c3799k, ImageLoader imageLoader) {
            return new C3768c(byteBuffer, c3799k);
        }
    }

    public C3768c(ByteBuffer byteBuffer, C3799k c3799k) {
        this.f12859a = byteBuffer;
        this.f12860b = c3799k;
    }

    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    public Object mo16249a(Continuation continuation) {
        try {
            C19781e c19781e = new C19781e();
            c19781e.write(this.f12859a);
            this.f12859a.position(0);
            return new C3776k(AbstractC3752p.m16169a(c19781e, this.f12860b.m16449g()), null, DataSource.MEMORY);
        } catch (Throwable th2) {
            this.f12859a.position(0);
            throw th2;
        }
    }
}
