package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import p197ev.C14300d;
import p197ev.C14301e;
import p197ev.InterfaceC14303g;

/* renamed from: com.bumptech.glide.load.resource.bitmap.c */
/* loaded from: classes.dex */
public class C8397c implements InterfaceC14303g {

    /* renamed from: b */
    public static final C14300d f25930b = C14300d.m50443f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: c */
    public static final C14300d f25931c = C14300d.m50442e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: a */
    public final InterfaceC8337b f25932a;

    public C8397c(InterfaceC8337b interfaceC8337b) {
        this.f25932a = interfaceC8337b;
    }

    @Override // p197ev.InterfaceC14303g
    /* renamed from: a */
    public EncodeStrategy mo31665a(C14301e c14301e) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #4 {all -> 0x0054, blocks: (B:3:0x0021, B:15:0x0050, B:28:0x0065, B:30:0x006b, B:34:0x0086, B:35:0x0089, B:25:0x0060), top: B:46:0x0021 }] */
    @Override // p197ev.InterfaceC14297a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean encode(com.bumptech.glide.load.engine.InterfaceC8365s r8, java.io.File r9, p197ev.C14301e r10) {
        /*
            r7 = this;
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r8 = r8.get()
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            android.graphics.Bitmap$CompressFormat r1 = r7.m31668c(r8, r10)
            int r2 = r8.getWidth()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r8.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "encode: [%dx%d] %s"
            p659uv.AbstractC22288b.m70971d(r4, r2, r3, r1)
            long r2 = tv.AbstractC21941g.m70045b()     // Catch: java.lang.Throwable -> L54
            ev.d r4 = com.bumptech.glide.load.resource.bitmap.C8397c.f25930b     // Catch: java.lang.Throwable -> L54
            java.lang.Object r4 = r10.m50448b(r4)     // Catch: java.lang.Throwable -> L54
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L54
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L54
            r5 = 0
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            com.bumptech.glide.load.engine.bitmap_recycle.b r9 = r7.f25932a     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L47
            if (r9 == 0) goto L49
            com.bumptech.glide.load.data.c r9 = new com.bumptech.glide.load.data.c     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L47
            com.bumptech.glide.load.engine.bitmap_recycle.b r5 = r7.f25932a     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L47
            r9.<init>(r6, r5)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L47
            r5 = r9
            goto L4a
        L44:
            r8 = move-exception
            r5 = r6
            goto L84
        L47:
            r5 = r6
            goto L5a
        L49:
            r5 = r6
        L4a:
            r8.compress(r1, r4, r5)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            r5.close()     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5a
            r5.close()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L56
            goto L56
        L54:
            r8 = move-exception
            goto L8a
        L56:
            r9 = 1
            goto L64
        L58:
            r8 = move-exception
            goto L84
        L5a:
            r9 = 3
            android.util.Log.isLoggable(r0, r9)     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L63
            r5.close()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L63
        L63:
            r9 = 0
        L64:
            r4 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L80
            p315j$.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L54
            tv.AbstractC21946l.m70063i(r8)     // Catch: java.lang.Throwable -> L54
            tv.AbstractC21941g.m70044a(r2)     // Catch: java.lang.Throwable -> L54
            ev.d r0 = com.bumptech.glide.load.resource.bitmap.C8397c.f25931c     // Catch: java.lang.Throwable -> L54
            java.lang.Object r10 = r10.m50448b(r0)     // Catch: java.lang.Throwable -> L54
            p315j$.util.Objects.toString(r10)     // Catch: java.lang.Throwable -> L54
            r8.hasAlpha()     // Catch: java.lang.Throwable -> L54
        L80:
            p659uv.AbstractC22288b.m70972e()
            return r9
        L84:
            if (r5 == 0) goto L89
            r5.close()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L89
        L89:
            throw r8     // Catch: java.lang.Throwable -> L54
        L8a:
            p659uv.AbstractC22288b.m70972e()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.C8397c.encode(com.bumptech.glide.load.engine.s, java.io.File, ev.e):boolean");
    }

    /* renamed from: c */
    public final Bitmap.CompressFormat m31668c(Bitmap bitmap, C14301e c14301e) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c14301e.m50448b(f25931c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }
}
