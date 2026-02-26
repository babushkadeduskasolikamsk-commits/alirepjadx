package p204f1;

import android.graphics.Bitmap;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import java.util.concurrent.Executor;
import p204f1.C14340a0;
import p204f1.C14360i;
import p204f1.C14373o0;
import p204f1.C14388w;
import p315j$.util.Objects;
import p351k1.AbstractC17630b;
import p420n1.AbstractC19331v;
import p420n1.AbstractC19334y;
import p420n1.C19328t;
import p420n1.InterfaceC19333x;

/* renamed from: f1.o0 */
/* loaded from: classes3.dex */
public class C14373o0 {

    /* renamed from: a */
    public final Executor f42509a;

    /* renamed from: b */
    public final AbstractC19331v f42510b;

    /* renamed from: c */
    public a f42511c;

    /* renamed from: d */
    public InterfaceC19333x f42512d;

    /* renamed from: e */
    public InterfaceC19333x f42513e;

    /* renamed from: f */
    public InterfaceC19333x f42514f;

    /* renamed from: g */
    public InterfaceC19333x f42515g;

    /* renamed from: h */
    public InterfaceC19333x f42516h;

    /* renamed from: i */
    public InterfaceC19333x f42517i;

    /* renamed from: j */
    public InterfaceC19333x f42518j;

    /* renamed from: k */
    public InterfaceC19333x f42519k;

    /* renamed from: l */
    public InterfaceC19333x f42520l;

    /* renamed from: m */
    public final C1034g2 f42521m;

    /* renamed from: n */
    public final boolean f42522n;

    /* renamed from: f1.o0$a */
    public static abstract class a {
        /* renamed from: e */
        public static a m50668e(int i11, int i12) {
            return new C14351e(new C19328t(), new C19328t(), i11, i12);
        }

        /* renamed from: a */
        public abstract C19328t mo50603a();

        /* renamed from: b */
        public abstract int mo50604b();

        /* renamed from: c */
        public abstract int mo50605c();

        /* renamed from: d */
        public abstract C19328t mo50606d();
    }

    /* renamed from: f1.o0$b */
    public static abstract class b {
        /* renamed from: c */
        public static b m50669c(C14375p0 c14375p0, InterfaceC1197x0 interfaceC1197x0) {
            return new C14354f(c14375p0, interfaceC1197x0);
        }

        /* renamed from: a */
        public abstract InterfaceC1197x0 mo50634a();

        /* renamed from: b */
        public abstract C14375p0 mo50635b();
    }

    public C14373o0(Executor executor, AbstractC19331v abstractC19331v) {
        this(executor, abstractC19331v, AbstractC17630b.m57509c());
    }

    /* renamed from: b */
    public static /* synthetic */ void m50653b(final C14373o0 c14373o0, final b bVar) {
        c14373o0.getClass();
        if (bVar.mo50635b().m50679j()) {
            bVar.mo50634a().close();
        } else {
            c14373o0.f42509a.execute(new Runnable() { // from class: f1.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42494a.m50663k(bVar);
                }
            });
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m50655d(final C14373o0 c14373o0, final b bVar) {
        c14373o0.getClass();
        if (!bVar.mo50635b().m50679j()) {
            c14373o0.f42509a.execute(new Runnable() { // from class: f1.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42491a.m50665m(bVar);
                }
            });
        } else {
            AbstractC0967c1.m3817l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.mo50634a().close();
        }
    }

    /* renamed from: o */
    public static void m50660o(final C14375p0 c14375p0, final ImageCaptureException imageCaptureException) {
        AbstractC1101a.m4333d().execute(new Runnable() { // from class: f1.n0
            @Override // java.lang.Runnable
            public final void run() {
                c14375p0.m50688s(imageCaptureException);
            }
        });
    }

    /* renamed from: i */
    public final AbstractC19334y m50661i(AbstractC19334y abstractC19334y, int i11) {
        AbstractC1614i.m7170i(ImageUtil.m4574i(abstractC19334y.mo61963e()));
        AbstractC19334y abstractC19334y2 = (AbstractC19334y) this.f42516h.apply(abstractC19334y);
        InterfaceC19333x interfaceC19333x = this.f42520l;
        if (interfaceC19333x != null) {
            abstractC19334y2 = (AbstractC19334y) interfaceC19333x.apply(abstractC19334y2);
        }
        return (AbstractC19334y) this.f42514f.apply(C14360i.b.m50648c(abstractC19334y2, i11));
    }

    /* renamed from: j */
    public InterfaceC1197x0 m50662j(b bVar) {
        C14375p0 c14375p0Mo50635b = bVar.mo50635b();
        AbstractC19334y abstractC19334y = (AbstractC19334y) this.f42512d.apply(bVar);
        if ((abstractC19334y.mo61963e() == 35 || this.f42520l != null || this.f42522n) && this.f42511c.mo50605c() == 256) {
            AbstractC19334y abstractC19334yM50661i = (AbstractC19334y) this.f42513e.apply(C14388w.a.m50741c(abstractC19334y, c14375p0Mo50635b.m50672c()));
            if (this.f42520l != null) {
                abstractC19334yM50661i = m50661i(abstractC19334yM50661i, c14375p0Mo50635b.m50672c());
            }
            abstractC19334y = (AbstractC19334y) this.f42518j.apply(abstractC19334yM50661i);
        }
        return (InterfaceC1197x0) this.f42517i.apply(abstractC19334y);
    }

    /* renamed from: k */
    public void m50663k(b bVar) {
        final C14375p0 c14375p0Mo50635b = bVar.mo50635b();
        try {
            if (bVar.mo50635b().m50680k()) {
                final InterfaceC1197x0 interfaceC1197x0M50662j = m50662j(bVar);
                AbstractC1101a.m4333d().execute(new Runnable() { // from class: f1.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c14375p0Mo50635b.m50685p(interfaceC1197x0M50662j);
                    }
                });
            } else {
                final ImageCapture.C0942h c0942hM50664l = m50664l(bVar);
                AbstractC1101a.m4333d().execute(new Runnable() { // from class: f1.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c14375p0Mo50635b.m50684o(c0942hM50664l);
                    }
                });
            }
        } catch (ImageCaptureException e11) {
            m50660o(c14375p0Mo50635b, e11);
        } catch (OutOfMemoryError e12) {
            m50660o(c14375p0Mo50635b, new ImageCaptureException(0, "Processing failed due to low memory.", e12));
        } catch (RuntimeException e13) {
            m50660o(c14375p0Mo50635b, new ImageCaptureException(0, "Processing failed.", e13));
        }
    }

    /* renamed from: l */
    public ImageCapture.C0942h m50664l(b bVar) {
        int iMo50605c = this.f42511c.mo50605c();
        AbstractC1614i.m7163b(ImageUtil.m4574i(iMo50605c), String.format("On-disk capture only support JPEG and JPEG/R output formats. Output format: %s", Integer.valueOf(iMo50605c)));
        C14375p0 c14375p0Mo50635b = bVar.mo50635b();
        AbstractC19334y abstractC19334yM50661i = (AbstractC19334y) this.f42513e.apply(C14388w.a.m50741c((AbstractC19334y) this.f42512d.apply(bVar), c14375p0Mo50635b.m50672c()));
        if (abstractC19334yM50661i.m62056i() || this.f42520l != null) {
            abstractC19334yM50661i = m50661i(abstractC19334yM50661i, c14375p0Mo50635b.m50672c());
        }
        InterfaceC19333x interfaceC19333x = this.f42515g;
        ImageCapture.C0941g c0941gM50673d = c14375p0Mo50635b.m50673d();
        Objects.requireNonNull(c0941gM50673d);
        return (ImageCapture.C0942h) interfaceC19333x.apply(C14340a0.a.m50587c(abstractC19334yM50661i, c0941gM50673d));
    }

    /* renamed from: m */
    public void m50665m(b bVar) {
        int iMo50605c = this.f42511c.mo50605c();
        AbstractC1614i.m7163b(iMo50605c == 35 || iMo50605c == 256, String.format("Postview only support YUV and JPEG output formats. Output format: %s", Integer.valueOf(iMo50605c)));
        final C14375p0 c14375p0Mo50635b = bVar.mo50635b();
        try {
            final Bitmap bitmap = (Bitmap) this.f42519k.apply((AbstractC19334y) this.f42512d.apply(bVar));
            AbstractC1101a.m4333d().execute(new Runnable() { // from class: f1.m0
                @Override // java.lang.Runnable
                public final void run() {
                    c14375p0Mo50635b.m50687r(bitmap);
                }
            });
        } catch (Exception e11) {
            bVar.mo50634a().close();
            AbstractC0967c1.m3809d("ProcessingNode", "process postview input packet failed.", e11);
        }
    }

    /* renamed from: p */
    public Void m50667p(a aVar) {
        this.f42511c = aVar;
        aVar.mo50603a().m62029a(new InterfaceC1607b() { // from class: f1.g0
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                C14373o0.m50653b(this.f42480a, (C14373o0.b) obj);
            }
        });
        aVar.mo50606d().m62029a(new InterfaceC1607b() { // from class: f1.h0
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                C14373o0.m50655d(this.f42490a, (C14373o0.b) obj);
            }
        });
        this.f42512d = new C14355f0();
        this.f42513e = new C14388w(this.f42521m);
        this.f42516h = new C14394z();
        this.f42514f = new C14360i();
        this.f42515g = new C14340a0();
        this.f42517i = new C14346c0();
        this.f42519k = new C14386v();
        if (aVar.mo50604b() != 35 && !this.f42522n) {
            return null;
        }
        this.f42518j = new C14343b0();
        return null;
    }

    public C14373o0(Executor executor, AbstractC19331v abstractC19331v, C1034g2 c1034g2) {
        if (AbstractC17630b.m57508b(LowMemoryQuirk.class) != null) {
            this.f42509a = AbstractC1101a.m4335f(executor);
        } else {
            this.f42509a = executor;
        }
        this.f42510b = abstractC19331v;
        this.f42521m = c1034g2;
        this.f42522n = c1034g2.m4099a(IncorrectJpegMetadataQuirk.class);
    }

    /* renamed from: n */
    public void m50666n() {
    }
}
