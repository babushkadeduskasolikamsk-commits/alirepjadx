package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface GifDecoder {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface GifDecodeStatus {
    }

    /* renamed from: com.bumptech.glide.gifdecoder.GifDecoder$a */
    public interface InterfaceC8304a {
        /* renamed from: a */
        void mo31256a(Bitmap bitmap);

        /* renamed from: b */
        byte[] mo31257b(int i11);

        /* renamed from: c */
        Bitmap mo31258c(int i11, int i12, Bitmap.Config config);

        /* renamed from: d */
        int[] mo31259d(int i11);

        /* renamed from: e */
        void mo31260e(byte[] bArr);

        /* renamed from: f */
        void mo31261f(int[] iArr);
    }

    /* renamed from: a */
    Bitmap mo31247a();

    /* renamed from: b */
    void mo31248b();

    /* renamed from: c */
    int mo31249c();

    void clear();

    /* renamed from: d */
    void mo31250d(Bitmap.Config config);

    /* renamed from: e */
    int mo31251e();

    /* renamed from: f */
    int mo31252f();

    /* renamed from: g */
    void mo31253g();

    ByteBuffer getData();

    /* renamed from: h */
    int mo31254h();

    /* renamed from: i */
    int mo31255i();
}
