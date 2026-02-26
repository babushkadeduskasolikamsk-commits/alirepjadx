package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.InterfaceC3730b;
import coil.decode.BitmapFactoryDecoder;
import coil.fetch.C3766a;
import coil.fetch.C3767b;
import coil.fetch.C3768c;
import coil.fetch.C3769d;
import coil.fetch.C3770e;
import coil.fetch.C3774i;
import coil.fetch.C3775j;
import coil.fetch.HttpUriFetcher;
import coil.intercept.EngineInterceptor;
import coil.memory.MemoryCache;
import coil.request.C3789a;
import coil.request.C3795g;
import coil.request.C3798j;
import coil.request.C3801m;
import coil.request.InterfaceC3791c;
import coil.util.AbstractC3826j;
import coil.util.C3831o;
import coil.util.ComponentCallbacks2C3836t;
import coil.util.InterfaceC3834r;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18432j0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18468s0;
import okhttp3.C19730t;
import p323j6.C17437a;
import p323j6.C17439c;
import p356k6.C17682a;
import p356k6.C17683b;
import p356k6.C17684c;
import p356k6.C17686e;
import p356k6.C17687f;
import p356k6.C17688g;
import p410m6.InterfaceC19042b;

/* loaded from: classes3.dex */
public final class RealImageLoader implements ImageLoader {

    /* renamed from: q */
    public static final C3727a f12712q = new C3727a(null);

    /* renamed from: a */
    public final Context f12713a;

    /* renamed from: b */
    public final C3789a f12714b;

    /* renamed from: c */
    public final Lazy f12715c;

    /* renamed from: d */
    public final Lazy f12716d;

    /* renamed from: e */
    public final Lazy f12717e;

    /* renamed from: f */
    public final InterfaceC3730b.d f12718f;

    /* renamed from: g */
    public final C3729a f12719g;

    /* renamed from: h */
    public final C3831o f12720h;

    /* renamed from: i */
    public final InterfaceC18448n0 f12721i = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59438c().mo57683w0()).plus(new C3728b(InterfaceC18432j0.f53654l0, this)));

    /* renamed from: j */
    public final ComponentCallbacks2C3836t f12722j;

    /* renamed from: k */
    public final C3801m f12723k;

    /* renamed from: l */
    public final Lazy f12724l;

    /* renamed from: m */
    public final Lazy f12725m;

    /* renamed from: n */
    public final C3729a f12726n;

    /* renamed from: o */
    public final List f12727o;

    /* renamed from: p */
    public final AtomicBoolean f12728p;

    /* renamed from: coil.RealImageLoader$a */
    public static final class C3727a {
        public /* synthetic */ C3727a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C3727a() {
        }
    }

    /* renamed from: coil.RealImageLoader$b */
    public static final class C3728b extends AbstractCoroutineContextElement implements InterfaceC18432j0 {

        /* renamed from: a */
        public final /* synthetic */ RealImageLoader f12729a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3728b(InterfaceC18432j0.a aVar, RealImageLoader realImageLoader) {
            super(aVar);
            this.f12729a = realImageLoader;
        }

        @Override // kotlinx.coroutines.InterfaceC18432j0
        /* renamed from: N */
        public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
            this.f12729a.m16070h();
        }
    }

    public RealImageLoader(Context context, C3789a c3789a, Lazy lazy, Lazy lazy2, Lazy lazy3, InterfaceC3730b.d dVar, C3729a c3729a, C3831o c3831o, InterfaceC3834r interfaceC3834r) {
        this.f12713a = context;
        this.f12714b = c3789a;
        this.f12715c = lazy;
        this.f12716d = lazy2;
        this.f12717e = lazy3;
        this.f12718f = dVar;
        this.f12719g = c3729a;
        this.f12720h = c3831o;
        ComponentCallbacks2C3836t componentCallbacks2C3836t = new ComponentCallbacks2C3836t(this, context, c3831o.m16566d());
        this.f12722j = componentCallbacks2C3836t;
        C3801m c3801m = new C3801m(this, componentCallbacks2C3836t, null);
        this.f12723k = c3801m;
        this.f12724l = lazy;
        this.f12725m = lazy2;
        this.f12726n = c3729a.m16083h().m16089d(new C17684c(), C19730t.class).m16089d(new C17688g(), String.class).m16089d(new C17683b(), Uri.class).m16089d(new C17687f(), Uri.class).m16089d(new C17686e(), Integer.class).m16089d(new C17682a(), byte[].class).m16088c(new C17439c(), Uri.class).m16088c(new C17437a(c3831o.m16563a()), File.class).m16087b(new HttpUriFetcher.C3765b(lazy3, lazy2, c3831o.m16567e()), Uri.class).m16087b(new C3774i.a(), File.class).m16087b(new C3766a.a(), Uri.class).m16087b(new C3769d.a(), Uri.class).m16087b(new C3775j.b(), Uri.class).m16087b(new C3770e.a(), Drawable.class).m16087b(new C3767b.a(), Bitmap.class).m16087b(new C3768c.a(), ByteBuffer.class).m16086a(new BitmapFactoryDecoder.C3734c(c3831o.m16565c(), c3831o.m16564b())).m16090e();
        this.f12727o = CollectionsKt.plus((Collection<? extends EngineInterceptor>) getComponents().m16078c(), new EngineInterceptor(this, c3801m, null));
        this.f12728p = new AtomicBoolean(false);
    }

    @Override // coil.ImageLoader
    /* renamed from: a */
    public InterfaceC3791c mo16060a(C3795g c3795g) {
        InterfaceC18468s0 interfaceC18468s0M59114b = AbstractC18431j.m59114b(this.f12721i, null, null, new RealImageLoader$enqueue$job$1(this, c3795g, null), 3, null);
        return c3795g.m16407M() instanceof InterfaceC19042b ? AbstractC3826j.m16540k(((InterfaceC19042b) c3795g.m16407M()).getView()).m16351b(interfaceC18468s0M59114b) : new C3798j(interfaceC18468s0M59114b);
    }

    @Override // coil.ImageLoader
    /* renamed from: b */
    public Object mo16061b(C3795g c3795g, Continuation continuation) {
        return AbstractC18452o0.m59185f(new RealImageLoader$execute$2(c3795g, this, null), continuation);
    }

    @Override // coil.ImageLoader
    /* renamed from: c */
    public MemoryCache mo16062c() {
        return (MemoryCache) this.f12724l.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(4:(1:(7:13|111|14|76|(1:78)(2:79|(1:81))|82|83)(2:18|19))(13:20|104|21|22|23|112|69|70|107|71|72|(5:75|76|(0)(0)|82|83)|74)|106|90|(3:92|93|94)(2:97|98))(4:26|102|27|41))(4:32|101|33|(2:35|(3:37|(2:40|41)|74)(1:44))(2:88|89))|109|45|(11:47|(1:49)(1:52)|(1:54)|(1:57)(1:58)|59|(1:61)|62|(1:64)|65|(9:68|23|112|69|70|107|71|72|(0))|74)|55|(0)(0)|59|(0)|62|(0)|65|(0)|74|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010b, code lost:
    
        r6 = r2;
        r4 = r5;
        r5 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011a A[Catch: all -> 0x010a, TryCatch #5 {all -> 0x010a, blocks: (B:45:0x00f9, B:47:0x00ff, B:49:0x0105, B:54:0x0112, B:57:0x011a, B:59:0x012c, B:61:0x0132, B:62:0x0135, B:64:0x013e, B:65:0x0141, B:58:0x0128), top: B:109:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128 A[Catch: all -> 0x010a, TryCatch #5 {all -> 0x010a, blocks: (B:45:0x00f9, B:47:0x00ff, B:49:0x0105, B:54:0x0112, B:57:0x011a, B:59:0x012c, B:61:0x0132, B:62:0x0135, B:64:0x013e, B:65:0x0141, B:58:0x0128), top: B:109:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0132 A[Catch: all -> 0x010a, TryCatch #5 {all -> 0x010a, blocks: (B:45:0x00f9, B:47:0x00ff, B:49:0x0105, B:54:0x0112, B:57:0x011a, B:59:0x012c, B:61:0x0132, B:62:0x0135, B:64:0x013e, B:65:0x0141, B:58:0x0128), top: B:109:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013e A[Catch: all -> 0x010a, TryCatch #5 {all -> 0x010a, blocks: (B:45:0x00f9, B:47:0x00ff, B:49:0x0105, B:54:0x0112, B:57:0x011a, B:59:0x012c, B:61:0x0132, B:62:0x0135, B:64:0x013e, B:65:0x0141, B:58:0x0128), top: B:109:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0191 A[Catch: all -> 0x004b, TryCatch #6 {all -> 0x004b, blocks: (B:14:0x0046, B:76:0x018b, B:78:0x0191, B:79:0x019c, B:81:0x01a0), top: B:111:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019c A[Catch: all -> 0x004b, TryCatch #6 {all -> 0x004b, blocks: (B:14:0x0046, B:76:0x018b, B:78:0x0191, B:79:0x019c, B:81:0x01a0), top: B:111:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c2 A[Catch: all -> 0x01d3, TRY_LEAVE, TryCatch #3 {all -> 0x01d3, blocks: (B:90:0x01be, B:92:0x01c2, B:97:0x01d5, B:98:0x01d8), top: B:106:0x01be }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d5 A[Catch: all -> 0x01d3, TRY_ENTER, TryCatch #3 {all -> 0x01d3, blocks: (B:90:0x01be, B:92:0x01c2, B:97:0x01d5, B:98:0x01d8), top: B:106:0x01be }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m16068f(coil.request.C3795g r20, int r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.RealImageLoader.m16068f(coil.request.g, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g */
    public C3789a m16069g() {
        return this.f12714b;
    }

    @Override // coil.ImageLoader
    public C3729a getComponents() {
        return this.f12726n;
    }

    /* renamed from: h */
    public final InterfaceC3834r m16070h() {
        return null;
    }

    /* renamed from: i */
    public final void m16071i(C3795g c3795g, InterfaceC3730b interfaceC3730b) {
        interfaceC3730b.mo16093a(c3795g);
        C3795g.b bVarM16395A = c3795g.m16395A();
        if (bVarM16395A != null) {
            bVarM16395A.mo16093a(c3795g);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m16072j(coil.request.C3792d r4, p410m6.InterfaceC19041a r5, coil.InterfaceC3730b r6) {
        /*
            r3 = this;
            coil.request.g r0 = r4.mo16385b()
            boolean r1 = r5 instanceof p425n6.InterfaceC19393c
            if (r1 != 0) goto Lb
            if (r5 == 0) goto L37
            goto L1e
        Lb:
            coil.request.g r1 = r4.mo16385b()
            n6.b$a r1 = r1.m16410P()
            r2 = r5
            n6.c r2 = (p425n6.InterfaceC19393c) r2
            n6.b r1 = r1.mo62147a(r2, r4)
            boolean r2 = r1 instanceof p425n6.C19391a
            if (r2 == 0) goto L26
        L1e:
            android.graphics.drawable.Drawable r1 = r4.mo16384a()
            r5.mo16497d(r1)
            goto L37
        L26:
            coil.request.g r5 = r4.mo16385b()
            r6.mo16102j(r5, r1)
            r1.mo62146a()
            coil.request.g r5 = r4.mo16385b()
            r6.mo16105m(r5, r1)
        L37:
            r6.mo16095c(r0, r4)
            coil.request.g$b r5 = r0.m16395A()
            if (r5 == 0) goto L43
            r5.mo16095c(r0, r4)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.RealImageLoader.m16072j(coil.request.d, m6.a, coil.b):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m16073k(coil.request.C3802n r4, p410m6.InterfaceC19041a r5, coil.InterfaceC3730b r6) {
        /*
            r3 = this;
            coil.request.g r0 = r4.mo16385b()
            r4.m16471c()
            boolean r1 = r5 instanceof p425n6.InterfaceC19393c
            if (r1 != 0) goto Le
            if (r5 == 0) goto L3a
            goto L21
        Le:
            coil.request.g r1 = r4.mo16385b()
            n6.b$a r1 = r1.m16410P()
            r2 = r5
            n6.c r2 = (p425n6.InterfaceC19393c) r2
            n6.b r1 = r1.mo62147a(r2, r4)
            boolean r2 = r1 instanceof p425n6.C19391a
            if (r2 == 0) goto L29
        L21:
            android.graphics.drawable.Drawable r1 = r4.mo16384a()
            r5.mo16495a(r1)
            goto L3a
        L29:
            coil.request.g r5 = r4.mo16385b()
            r6.mo16102j(r5, r1)
            r1.mo62146a()
            coil.request.g r5 = r4.mo16385b()
            r6.mo16105m(r5, r1)
        L3a:
            r6.mo16096d(r0, r4)
            coil.request.g$b r5 = r0.m16395A()
            if (r5 == 0) goto L46
            r5.mo16096d(r0, r4)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.RealImageLoader.m16073k(coil.request.n, m6.a, coil.b):void");
    }

    /* renamed from: l */
    public final void m16074l(int i11) {
        MemoryCache memoryCache;
        Lazy lazy = this.f12715c;
        if (lazy == null || (memoryCache = (MemoryCache) lazy.getValue()) == null) {
            return;
        }
        memoryCache.mo16309a(i11);
    }
}
