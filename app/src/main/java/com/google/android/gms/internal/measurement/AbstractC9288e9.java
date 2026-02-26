package com.google.android.gms.internal.measurement;

import com.google.common.base.AbstractC11267o;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.e9 */
/* loaded from: classes5.dex */
public abstract class AbstractC9288e9 {

    /* renamed from: g */
    public static final Object f29009g = new Object();

    /* renamed from: h */
    public static volatile AbstractC9638z8 f29010h;

    /* renamed from: i */
    public static final AtomicInteger f29011i;

    /* renamed from: a */
    public final C9622y8 f29012a;

    /* renamed from: b */
    public final String f29013b;

    /* renamed from: c */
    public Object f29014c;

    /* renamed from: d */
    public volatile int f29015d = -1;

    /* renamed from: e */
    public volatile Object f29016e;

    /* renamed from: f */
    public volatile boolean f29017f;

    static {
        new AtomicReference();
        AbstractC11267o.m40616q(new Object() { // from class: com.google.android.gms.internal.measurement.c9
        }, "BuildInfo must be non-null");
        f29011i = new AtomicInteger();
    }

    public /* synthetic */ AbstractC9288e9(C9622y8 c9622y8, String str, Object obj, boolean z11, byte[] bArr) {
        if (c9622y8.f29467a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f29012a = c9622y8;
        this.f29013b = str;
        this.f29014c = obj;
        this.f29017f = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        throw r3;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m34891b(final android.content.Context r3) {
        /*
            com.google.android.gms.internal.measurement.z8 r0 = com.google.android.gms.internal.measurement.AbstractC9288e9.f29010h
            if (r0 != 0) goto L4d
            if (r3 != 0) goto L7
            goto L4d
        L7:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.AbstractC9288e9.f29009g
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.z8 r1 = com.google.android.gms.internal.measurement.AbstractC9288e9.f29010h     // Catch: java.lang.Throwable -> L47
            if (r1 != 0) goto L49
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.z8 r1 = com.google.android.gms.internal.measurement.AbstractC9288e9.f29010h     // Catch: java.lang.Throwable -> L21
            android.content.Context r2 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L18
            r3 = r2
        L18:
            if (r1 == 0) goto L23
            android.content.Context r2 = r1.mo34934a()     // Catch: java.lang.Throwable -> L21
            if (r2 == r3) goto L43
            goto L23
        L21:
            r3 = move-exception
            goto L45
        L23:
            if (r1 == 0) goto L2e
            com.google.android.gms.internal.measurement.C9355i8.m35031e()     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.C9322g9.m34956c()     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.C9473p8.m35395d()     // Catch: java.lang.Throwable -> L21
        L2e:
            com.google.android.gms.internal.measurement.d9 r1 = new com.google.android.gms.internal.measurement.d9     // Catch: java.lang.Throwable -> L21
            r1.<init>()     // Catch: java.lang.Throwable -> L21
            com.google.common.base.s r1 = com.google.common.base.Suppliers.m40550a(r1)     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.f8 r2 = new com.google.android.gms.internal.measurement.f8     // Catch: java.lang.Throwable -> L21
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.AbstractC9288e9.f29010h = r2     // Catch: java.lang.Throwable -> L21
            java.util.concurrent.atomic.AtomicInteger r3 = com.google.android.gms.internal.measurement.AbstractC9288e9.f29011i     // Catch: java.lang.Throwable -> L21
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L21
        L43:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            goto L49
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r3     // Catch: java.lang.Throwable -> L47
        L47:
            r3 = move-exception
            goto L4b
        L49:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r3
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC9288e9.m34891b(android.content.Context):void");
    }

    /* renamed from: c */
    public static void m34892c() {
        f29011i.incrementAndGet();
    }

    /* renamed from: a */
    public abstract Object mo34893a(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[PHI: r2
  0x004a: PHI (r2v1 com.google.common.base.Optional) = (r2v0 com.google.common.base.Optional), (r2v0 com.google.common.base.Optional), (r2v7 com.google.common.base.Optional) binds: [B:8:0x0016, B:10:0x001c, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:20:0x0050, B:22:0x005b, B:24:0x0065, B:28:0x0088, B:30:0x0090, B:42:0x00b7, B:45:0x00bf, B:46:0x00c2, B:47:0x00c6, B:34:0x0099, B:36:0x009d, B:38:0x00ad, B:40:0x00b3, B:26:0x0076, B:48:0x00ca), top: B:54:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:20:0x0050, B:22:0x005b, B:24:0x0065, B:28:0x0088, B:30:0x0090, B:42:0x00b7, B:45:0x00bf, B:46:0x00c2, B:47:0x00c6, B:34:0x0099, B:36:0x009d, B:38:0x00ad, B:40:0x00b3, B:26:0x0076, B:48:0x00ca), top: B:54:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:20:0x0050, B:22:0x005b, B:24:0x0065, B:28:0x0088, B:30:0x0090, B:42:0x00b7, B:45:0x00bf, B:46:0x00c2, B:47:0x00c6, B:34:0x0099, B:36:0x009d, B:38:0x00ad, B:40:0x00b3, B:26:0x0076, B:48:0x00ca), top: B:54:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m34894d() {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.measurement.AbstractC9288e9.f29011i
            int r0 = r0.get()
            int r1 = r9.f29015d
            if (r1 >= r0) goto Lce
            monitor-enter(r9)
            int r1 = r9.f29015d     // Catch: java.lang.Throwable -> L47
            if (r1 >= r0) goto Lca
            com.google.android.gms.internal.measurement.z8 r1 = com.google.android.gms.internal.measurement.AbstractC9288e9.f29010h     // Catch: java.lang.Throwable -> L47
            com.google.common.base.Optional r2 = com.google.common.base.Optional.absent()     // Catch: java.lang.Throwable -> L47
            r3 = 0
            if (r1 == 0) goto L4a
            com.google.common.base.s r4 = r1.mo34935b()     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L4a
            com.google.common.base.s r2 = r1.mo34935b()     // Catch: java.lang.Throwable -> L47
            java.lang.Object r2 = com.google.common.base.AbstractC11267o.m40615p(r2)     // Catch: java.lang.Throwable -> L47
            com.google.common.base.s r2 = (com.google.common.base.InterfaceC11271s) r2     // Catch: java.lang.Throwable -> L47
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L47
            com.google.common.base.Optional r2 = (com.google.common.base.Optional) r2     // Catch: java.lang.Throwable -> L47
            boolean r4 = r2.isPresent()     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r2.get()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.j8 r4 = (com.google.android.gms.internal.measurement.C9371j8) r4     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.y8 r5 = r9.f29012a     // Catch: java.lang.Throwable -> L47
            android.net.Uri r6 = r5.f29467a     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = r5.f29469c     // Catch: java.lang.Throwable -> L47
            java.lang.String r7 = r9.f29013b     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = r4.m35058a(r6, r3, r5, r7)     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r0 = move-exception
            goto Lcc
        L4a:
            r4 = r3
        L4b:
            if (r1 == 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = 0
        L50:
            java.lang.String r6 = "Must call PhenotypeFlagInitializer.maybeInit() first"
            com.google.common.base.AbstractC11267o.m40621v(r5, r6)     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.y8 r5 = r9.f29012a     // Catch: java.lang.Throwable -> L47
            android.net.Uri r6 = r5.f29467a     // Catch: java.lang.Throwable -> L47
            if (r6 == 0) goto L76
            android.content.Context r7 = r1.mo34934a()     // Catch: java.lang.Throwable -> L47
            boolean r7 = com.google.android.gms.internal.measurement.AbstractC9507r8.m35533a(r7, r6)     // Catch: java.lang.Throwable -> L47
            if (r7 == 0) goto L74
            android.content.Context r7 = r1.mo34934a()     // Catch: java.lang.Throwable -> L47
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.b9 r8 = new java.lang.Runnable() { // from class: com.google.android.gms.internal.measurement.b9
                static {
                    /*
                        com.google.android.gms.internal.measurement.b9 r0 = new com.google.android.gms.internal.measurement.b9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.google.android.gms.internal.measurement.b9) com.google.android.gms.internal.measurement.b9.a com.google.android.gms.internal.measurement.b9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.RunnableC9237b9.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.RunnableC9237b9.<init>():void");
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    /*
                        r0 = this;
                        com.google.android.gms.internal.measurement.AbstractC9288e9.m34892c()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.RunnableC9237b9.run():void");
                }
            }     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.i8 r6 = com.google.android.gms.internal.measurement.C9355i8.m35030b(r7, r6, r8)     // Catch: java.lang.Throwable -> L47
            goto L86
        L74:
            r6 = r3
            goto L86
        L76:
            android.content.Context r6 = r1.mo34934a()     // Catch: java.lang.Throwable -> L47
            java.lang.Object r7 = com.google.common.base.AbstractC11267o.m40615p(r3)     // Catch: java.lang.Throwable -> L47
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.a9 r8 = new java.lang.Runnable() { // from class: com.google.android.gms.internal.measurement.a9
                static {
                    /*
                        com.google.android.gms.internal.measurement.a9 r0 = new com.google.android.gms.internal.measurement.a9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.google.android.gms.internal.measurement.a9) com.google.android.gms.internal.measurement.a9.a com.google.android.gms.internal.measurement.a9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.RunnableC9220a9.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.RunnableC9220a9.<init>():void");
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    /*
                        r0 = this;
                        com.google.android.gms.internal.measurement.AbstractC9288e9.m34892c()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.RunnableC9220a9.run():void");
                }
            }     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.g9 r6 = com.google.android.gms.internal.measurement.C9322g9.m34955b(r6, r7, r8)     // Catch: java.lang.Throwable -> L47
        L86:
            if (r6 == 0) goto L95
            java.lang.String r7 = r9.f29013b     // Catch: java.lang.Throwable -> L47
            java.lang.Object r6 = r6.mo34957a(r7)     // Catch: java.lang.Throwable -> L47
            if (r6 == 0) goto L95
            java.lang.Object r6 = r9.mo34893a(r6)     // Catch: java.lang.Throwable -> L47
            goto L96
        L95:
            r6 = r3
        L96:
            if (r6 == 0) goto L99
            goto Lb7
        L99:
            boolean r5 = r5.f29470d     // Catch: java.lang.Throwable -> L47
            if (r5 != 0) goto Lb1
            android.content.Context r1 = r1.mo34934a()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.p8 r1 = com.google.android.gms.internal.measurement.C9473p8.m35394b(r1)     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = r9.f29013b     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = r1.mo34957a(r5)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto Lb1
            java.lang.Object r3 = r9.mo34893a(r1)     // Catch: java.lang.Throwable -> L47
        Lb1:
            if (r3 != 0) goto Lb6
            java.lang.Object r6 = r9.f29014c     // Catch: java.lang.Throwable -> L47
            goto Lb7
        Lb6:
            r6 = r3
        Lb7:
            boolean r1 = r2.isPresent()     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto Lc6
            if (r4 != 0) goto Lc2
            java.lang.Object r6 = r9.f29014c     // Catch: java.lang.Throwable -> L47
            goto Lc6
        Lc2:
            java.lang.Object r6 = r9.mo34893a(r4)     // Catch: java.lang.Throwable -> L47
        Lc6:
            r9.f29016e = r6     // Catch: java.lang.Throwable -> L47
            r9.f29015d = r0     // Catch: java.lang.Throwable -> L47
        Lca:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L47
            goto Lce
        Lcc:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L47
            throw r0
        Lce:
            java.lang.Object r0 = r9.f29016e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC9288e9.m34894d():java.lang.Object");
    }
}
