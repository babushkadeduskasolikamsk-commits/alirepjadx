package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Function;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.hd */
/* loaded from: classes6.dex */
public final class C16306hd implements Function {

    /* renamed from: a */
    public final C16331id f47824a;

    /* renamed from: b */
    public final C16281gd f47825b;

    public C16306hd(@NotNull C16331id c16331id, @NotNull C16281gd c16281gd) {
        this.f47824a = c16331id;
        this.f47825b = c16281gd;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x0015, B:13:0x0020, B:21:0x002c, B:10:0x001a), top: B:25:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // io.appmetrica.analytics.coreapi.internal.backport.Function
    @org.jetbrains.annotations.Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String apply(@org.jetbrains.annotations.NotNull java.io.File r5) {
        /*
            r4 = this;
            r0 = 0
            java.lang.String r5 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L41
            if (r5 == 0) goto L1d
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L41
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L41
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L19
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L19
            byte[] r1 = kotlin.p369io.ByteStreamsKt.readBytes(r5)     // Catch: java.lang.Throwable -> L1a
            io.appmetrica.analytics.impl.AbstractC16391kn.m55071a(r5)     // Catch: java.lang.Throwable -> L41
            goto L1e
        L19:
            r5 = r0
        L1a:
            io.appmetrica.analytics.impl.AbstractC16391kn.m55071a(r5)     // Catch: java.lang.Throwable -> L41
        L1d:
            r1 = r0
        L1e:
            if (r1 == 0) goto L41
            int r5 = r1.length     // Catch: java.lang.Throwable -> L41
            if (r5 != 0) goto L25
            r5 = 1
            goto L26
        L25:
            r5 = 0
        L26:
            if (r5 != 0) goto L29
            goto L2a
        L29:
            r1 = r0
        L2a:
            if (r1 == 0) goto L41
            io.appmetrica.analytics.impl.gd r5 = r4.f47825b     // Catch: java.lang.Throwable -> L41
            io.appmetrica.analytics.impl.jd r2 = new io.appmetrica.analytics.impl.jd     // Catch: java.lang.Throwable -> L41
            io.appmetrica.analytics.impl.id r3 = r4.f47824a     // Catch: java.lang.Throwable -> L41
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L41
            io.appmetrica.analytics.impl.Z5 r5 = r5.fromModel(r2)     // Catch: java.lang.Throwable -> L41
            byte[] r5 = io.appmetrica.analytics.protobuf.nano.MessageNano.toByteArray(r5)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = io.appmetrica.analytics.coreutils.internal.p305io.Base64Utils.compressBase64(r5)     // Catch: java.lang.Throwable -> L41
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16306hd.apply(java.io.File):java.lang.String");
    }
}
