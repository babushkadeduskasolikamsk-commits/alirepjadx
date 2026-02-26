package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.ImageLoader;
import coil.InterfaceC3730b;
import coil.decode.DataSource;
import coil.request.C3795g;
import coil.request.C3799k;
import coil.request.C3801m;
import coil.util.AbstractC3817a;
import coil.util.AbstractC3826j;
import coil.util.C3828l;
import coil.util.InterfaceC3834r;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AbstractC18380h;
import p384l6.C18875c;

/* loaded from: classes3.dex */
public final class EngineInterceptor implements InterfaceC3779a {

    /* renamed from: d */
    public static final C3777a f12875d = new C3777a(null);

    /* renamed from: a */
    public final ImageLoader f12876a;

    /* renamed from: b */
    public final C3801m f12877b;

    /* renamed from: c */
    public final C18875c f12878c;

    /* renamed from: coil.intercept.EngineInterceptor$a */
    public static final class C3777a {
        public /* synthetic */ C3777a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C3777a() {
        }
    }

    /* renamed from: coil.intercept.EngineInterceptor$b */
    public static final class C3778b {

        /* renamed from: a */
        public final Drawable f12879a;

        /* renamed from: b */
        public final boolean f12880b;

        /* renamed from: c */
        public final DataSource f12881c;

        /* renamed from: d */
        public final String f12882d;

        public C3778b(Drawable drawable, boolean z11, DataSource dataSource, String str) {
            this.f12879a = drawable;
            this.f12880b = z11;
            this.f12881c = dataSource;
            this.f12882d = str;
        }

        /* renamed from: b */
        public static /* synthetic */ C3778b m16296b(C3778b c3778b, Drawable drawable, boolean z11, DataSource dataSource, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                drawable = c3778b.f12879a;
            }
            if ((i11 & 2) != 0) {
                z11 = c3778b.f12880b;
            }
            if ((i11 & 4) != 0) {
                dataSource = c3778b.f12881c;
            }
            if ((i11 & 8) != 0) {
                str = c3778b.f12882d;
            }
            return c3778b.m16297a(drawable, z11, dataSource, str);
        }

        /* renamed from: a */
        public final C3778b m16297a(Drawable drawable, boolean z11, DataSource dataSource, String str) {
            return new C3778b(drawable, z11, dataSource, str);
        }

        /* renamed from: c */
        public final DataSource m16298c() {
            return this.f12881c;
        }

        /* renamed from: d */
        public final String m16299d() {
            return this.f12882d;
        }

        /* renamed from: e */
        public final Drawable m16300e() {
            return this.f12879a;
        }

        /* renamed from: f */
        public final boolean m16301f() {
            return this.f12880b;
        }
    }

    public EngineInterceptor(ImageLoader imageLoader, C3801m c3801m, InterfaceC3834r interfaceC3834r) {
        this.f12876a = imageLoader;
        this.f12877b = c3801m;
        this.f12878c = new C18875c(imageLoader, c3801m, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil.intercept.InterfaceC3779a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo16290a(coil.intercept.InterfaceC3779a.a r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r15 instanceof coil.intercept.EngineInterceptor$intercept$1
            if (r0 == 0) goto L13
            r0 = r15
            coil.intercept.EngineInterceptor$intercept$1 r0 = (coil.intercept.EngineInterceptor$intercept$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.intercept.EngineInterceptor$intercept$1 r0 = new coil.intercept.EngineInterceptor$intercept$1
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r14 = r0.L$1
            coil.intercept.a$a r14 = (coil.intercept.InterfaceC3779a.a) r14
            java.lang.Object r0 = r0.L$0
            r1 = r0
            coil.intercept.EngineInterceptor r1 = (coil.intercept.EngineInterceptor) r1
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L32
            return r15
        L32:
            r0 = move-exception
            r15 = r0
            r5 = r13
            goto Lae
        L37:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L3f:
            kotlin.ResultKt.throwOnFailure(r15)
            coil.request.g r6 = r14.mo16303a()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r15 = r6.m16418m()     // Catch: java.lang.Throwable -> La9
            coil.size.g r2 = r14.getSize()     // Catch: java.lang.Throwable -> La9
            coil.b r9 = coil.util.AbstractC3826j.m16535f(r14)     // Catch: java.lang.Throwable -> La9
            coil.request.m r4 = r13.f12877b     // Catch: java.lang.Throwable -> La9
            coil.request.k r8 = r4.m16469f(r6, r2)     // Catch: java.lang.Throwable -> La9
            coil.size.Scale r4 = r8.m16456n()     // Catch: java.lang.Throwable -> La9
            r9.mo16101i(r6, r15)     // Catch: java.lang.Throwable -> La9
            coil.ImageLoader r5 = r13.f12876a     // Catch: java.lang.Throwable -> La9
            coil.a r5 = r5.getComponents()     // Catch: java.lang.Throwable -> La9
            java.lang.Object r7 = r5.m16082g(r15, r8)     // Catch: java.lang.Throwable -> La9
            r9.mo16099g(r6, r7)     // Catch: java.lang.Throwable -> La9
            l6.c r15 = r13.f12878c     // Catch: java.lang.Throwable -> La9
            coil.memory.MemoryCache$Key r10 = r15.m60691f(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> La9
            if (r10 == 0) goto L80
            l6.c r15 = r13.f12878c     // Catch: java.lang.Throwable -> L7b
            coil.memory.MemoryCache$b r15 = r15.m60686a(r6, r10, r2, r4)     // Catch: java.lang.Throwable -> L7b
            goto L81
        L7b:
            r0 = move-exception
            r15 = r0
            r1 = r13
            r5 = r1
            goto Lae
        L80:
            r15 = 0
        L81:
            if (r15 == 0) goto L8a
            l6.c r0 = r13.f12878c     // Catch: java.lang.Throwable -> L7b
            coil.request.n r14 = r0.m60692g(r14, r6, r10, r15)     // Catch: java.lang.Throwable -> L7b
            return r14
        L8a:
            kotlinx.coroutines.i0 r15 = r6.m16427v()     // Catch: java.lang.Throwable -> La9
            coil.intercept.EngineInterceptor$intercept$2 r4 = new coil.intercept.EngineInterceptor$intercept$2     // Catch: java.lang.Throwable -> La9
            r12 = 0
            r5 = r13
            r11 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> La4
            r0.L$0 = r5     // Catch: java.lang.Throwable -> La4
            r0.L$1 = r11     // Catch: java.lang.Throwable -> La4
            r0.label = r3     // Catch: java.lang.Throwable -> La4
            java.lang.Object r14 = kotlinx.coroutines.AbstractC18380h.m58946g(r15, r4, r0)     // Catch: java.lang.Throwable -> La4
            if (r14 != r1) goto La3
            return r1
        La3:
            return r14
        La4:
            r0 = move-exception
            r15 = r0
            r1 = r5
            r14 = r11
            goto Lae
        La9:
            r0 = move-exception
            r5 = r13
            r11 = r14
            r15 = r0
            r1 = r5
        Lae:
            boolean r0 = r15 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto Lbd
            coil.request.m r0 = r1.f12877b
            coil.request.g r14 = r14.mo16303a()
            coil.request.d r14 = r0.m16465b(r14, r15)
            return r14
        Lbd:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor.mo16290a(coil.intercept.a$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g */
    public final Bitmap m16291g(Drawable drawable, C3799k c3799k, List list) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (ArraysKt.contains(AbstractC3826j.m16543n(), AbstractC3817a.m16508c(bitmap))) {
                return bitmap;
            }
        }
        return C3828l.f13118a.m16556a(drawable, c3799k.m16448f(), c3799k.m16457o(), c3799k.m16456n(), c3799k.m16445c());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0097 -> B:21:0x009e). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m16292h(coil.fetch.C3776k r8, coil.C3729a r9, coil.request.C3795g r10, java.lang.Object r11, coil.request.C3799k r12, coil.InterfaceC3730b r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor.m16292h(coil.fetch.k, coil.a, coil.request.g, java.lang.Object, coil.request.k, coil.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ff, code lost:
    
        if (r0 == r9) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022c  */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, coil.a] */
    /* JADX WARN: Type inference failed for: r2v23, types: [T, coil.request.k] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, coil.a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m16293i(coil.request.C3795g r33, java.lang.Object r34, coil.request.C3799k r35, coil.InterfaceC3730b r36, kotlin.coroutines.Continuation r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor.m16293i(coil.request.g, java.lang.Object, coil.request.k, coil.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0091 -> B:21:0x0095). Please report as a decompilation issue!!! */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m16294j(coil.C3729a r8, coil.request.C3795g r9, java.lang.Object r10, coil.request.C3799k r11, coil.InterfaceC3730b r12, kotlin.coroutines.Continuation r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor.m16294j(coil.a, coil.request.g, java.lang.Object, coil.request.k, coil.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final Object m16295k(C3778b c3778b, C3795g c3795g, C3799k c3799k, InterfaceC3730b interfaceC3730b, Continuation continuation) {
        List listM16409O = c3795g.m16409O();
        return listM16409O.isEmpty() ? c3778b : ((c3778b.m16300e() instanceof BitmapDrawable) || c3795g.m16412g()) ? AbstractC18380h.m58946g(c3795g.m16408N(), new EngineInterceptor$transform$3(this, c3778b, c3799k, listM16409O, interfaceC3730b, c3795g, null), continuation) : c3778b;
    }
}
