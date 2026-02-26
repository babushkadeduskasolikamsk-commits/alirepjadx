package gg0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import hh0.AbstractC15131a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ru.mail.libverify.p583q.EnumC21233c;
import ru.mail.libverify.p585r.C21236a;
import tg0.C21858a;
import tg0.C21860c;
import wg0.C22755a;
import xf0.InterfaceC22983a;

/* renamed from: gg0.h */
/* loaded from: classes6.dex */
public final class C14845h {

    /* renamed from: f */
    public static final TimeUnit f43894f = TimeUnit.MINUTES;

    /* renamed from: a */
    public final C21236a f43895a;

    /* renamed from: b */
    public final C21860c f43896b;

    /* renamed from: c */
    public final C22755a f43897c;

    /* renamed from: d */
    public final InterfaceC22983a f43898d;

    /* renamed from: e */
    public final ExecutorService f43899e;

    /* renamed from: gg0.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43900a;

        static {
            int[] iArr = new int[EnumC21233c.values().length];
            f43900a = iArr;
            try {
                iArr[EnumC21233c.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43900a[EnumC21233c.NOT_MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: gg0.h$b */
    public abstract class b {

        /* renamed from: a */
        public final AtomicReference f43901a = new AtomicReference();

        /* renamed from: b */
        public C14838a f43902b;

        /* renamed from: c */
        public final C14842e f43903c;

        /* renamed from: d */
        public final String f43904d;

        public b(C14842e c14842e) {
            this.f43903c = c14842e;
            this.f43904d = c14842e.f43876b;
        }

        /* renamed from: b */
        public final C14838a m52076b() {
            if (this.f43902b != null) {
                return (C14838a) this.f43901a.get();
            }
            throw new IllegalStateException("init() must be called before any access to logic");
        }

        /* renamed from: c */
        public final void m52077c() {
            C14838a c14838aMo52078d = mo52078d();
            this.f43902b = c14838aMo52078d;
            this.f43901a.set(c14838aMo52078d);
        }

        /* renamed from: d */
        public abstract C14838a mo52078d();

        /* renamed from: e */
        public final void m52079e() {
            C14845h.this.f43897c.m72407a(this.f43904d);
        }
    }

    /* renamed from: gg0.h$c */
    public class c extends b {

        /* renamed from: f */
        public final ExecutorService f43906f;

        public c(C14842e c14842e) {
            super(c14842e);
            this.f43906f = C14845h.this.f43899e;
        }

        @Override // gg0.C14845h.b
        /* renamed from: d */
        public final C14838a mo52078d() {
            final C21858a c21858aM69862l;
            C14838a c14838aM68302a = C14845h.this.f43895a.m68302a(this.f43904d);
            if (c14838aM68302a == null) {
                c14838aM68302a = C14838a.m52031f().m52044h();
                c21858aM69862l = new C21858a.a().m69857g(this.f43903c.f43880f).m69863m(this.f43903c.f43881g).m69860j(this.f43903c.f43877c).m69862l();
                AbstractC14840c abstractC14840c = this.f43903c.f43878d;
                String str = this.f43904d;
                abstractC14840c.getClass();
                AbstractC15131a.m52853b("Omicron", "onCacheMiss " + str);
            } else {
                c21858aM69862l = new C21858a.a().m69858h(c14838aM68302a.m52036e()).m69859i(c14838aM68302a.m52034c()).m69861k(c14838aM68302a.m52035d()).m69857g(this.f43903c.f43880f).m69863m(this.f43903c.f43881g).m69860j(this.f43903c.f43877c).m69862l();
                AbstractC14840c abstractC14840c2 = this.f43903c.f43878d;
                String str2 = this.f43904d;
                boolean zM72409c = C14845h.this.f43897c.m72409c(str2, r3.f43879e, C14845h.f43894f);
                abstractC14840c2.getClass();
                AbstractC15131a.m52853b("Omicron", "onCacheHit " + str2 + AVFSCacheConstants.COMMA_SEP + zM72409c);
            }
            this.f43906f.execute(new Runnable() { // from class: gg0.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f43908a.m52081g(c21858aM69862l);
                }
            });
            return c14838aM68302a;
        }

        /* renamed from: g */
        public final void m52081g(C21858a c21858a) {
            if (C14845h.this.f43897c.m72409c(this.f43904d, this.f43903c.f43879e, C14845h.f43894f)) {
                int i11 = a.f43900a[C14845h.this.f43896b.m69865b(this.f43904d, c21858a).ordinal()];
                if (i11 == 1) {
                    C14845h c14845h = C14845h.this;
                    c14845h.f43895a.m68304c(this.f43904d, c14845h.f43896b.m69864a());
                    this.f43901a.set(C14845h.this.f43896b.m69864a());
                    AbstractC14840c abstractC14840c = this.f43903c.f43878d;
                    String str = this.f43904d;
                    abstractC14840c.getClass();
                    AbstractC15131a.m52853b("Omicron", "onCacheUpdated " + str);
                } else if (i11 != 2) {
                    return;
                }
                C14845h c14845h2 = C14845h.this;
                c14845h2.f43897c.m72408b(this.f43904d, Long.valueOf(c14845h2.f43898d.mo72843b()));
            }
        }
    }

    public C14845h(C21236a c21236a, C21860c c21860c, C22755a c22755a, InterfaceC22983a interfaceC22983a, ExecutorService executorService) {
        this.f43895a = c21236a;
        this.f43896b = c21860c;
        this.f43897c = c22755a;
        this.f43898d = interfaceC22983a;
        this.f43899e = executorService;
    }
}
