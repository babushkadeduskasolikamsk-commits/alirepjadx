package com.google.mlkit.vision.common;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import com.google.android.gms.internal.mlkit_vision_common.AbstractC10307vb;
import com.google.android.gms.internal.mlkit_vision_common.AbstractC10333xb;
import d00.AbstractC13910m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import p50.C20065a;
import q50.C20368a;

/* loaded from: classes5.dex */
public class InputImage {

    /* renamed from: a */
    public volatile Bitmap f37459a;

    /* renamed from: b */
    public volatile ByteBuffer f37460b;

    /* renamed from: c */
    public volatile C20065a f37461c;

    /* renamed from: d */
    public final int f37462d;

    /* renamed from: e */
    public final int f37463e;

    /* renamed from: f */
    public final int f37464f;

    /* renamed from: g */
    public final int f37465g;

    /* renamed from: h */
    public final Matrix f37466h;

    @Retention(RetentionPolicy.CLASS)
    public @interface ImageFormat {
    }

    public InputImage(Bitmap bitmap, int i11) {
        this.f37459a = (Bitmap) AbstractC13910m.m49335l(bitmap);
        this.f37462d = bitmap.getWidth();
        this.f37463e = bitmap.getHeight();
        m44914i(i11);
        this.f37464f = i11;
        this.f37465g = -1;
        this.f37466h = null;
    }

    /* renamed from: a */
    public static InputImage m44913a(Image image, int i11) {
        return m44915j(image, i11, null);
    }

    /* renamed from: i */
    public static int m44914i(int i11) {
        boolean z11 = true;
        if (i11 != 0 && i11 != 90 && i11 != 180) {
            if (i11 == 270) {
                i11 = 270;
            } else {
                z11 = false;
            }
        }
        AbstractC13910m.m49325b(z11, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i11;
    }

    /* renamed from: j */
    public static InputImage m44915j(Image image, int i11, Matrix matrix) {
        Image image2;
        int i12;
        int iLimit;
        InputImage inputImage;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AbstractC13910m.m49336m(image, "Please provide a valid image");
        m44914i(i11);
        boolean z11 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z11 = false;
        }
        AbstractC13910m.m49325b(z11, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            image2 = image;
            i12 = i11;
            inputImage = new InputImage(C20368a.m65199d().m65206b(image, i11), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            image2 = image;
            i12 = i11;
            InputImage inputImage2 = new InputImage(image2, image.getWidth(), image.getHeight(), i12, matrix);
            iLimit = (image2.getPlanes()[0].getBuffer().limit() * 3) / 2;
            inputImage = inputImage2;
        }
        m44916k(image2.getFormat(), 5, jElapsedRealtime, image2.getHeight(), image2.getWidth(), iLimit, i12);
        return inputImage;
    }

    /* renamed from: k */
    public static void m44916k(int i11, int i12, long j11, int i13, int i14, int i15, int i16) {
        AbstractC10333xb.m36596a(AbstractC10307vb.m36595b("vision-common"), i11, i12, j11, i13, i14, i15, i16);
    }

    /* renamed from: b */
    public Bitmap m44917b() {
        return this.f37459a;
    }

    /* renamed from: c */
    public ByteBuffer m44918c() {
        return this.f37460b;
    }

    /* renamed from: d */
    public int m44919d() {
        return this.f37465g;
    }

    /* renamed from: e */
    public int m44920e() {
        return this.f37463e;
    }

    /* renamed from: f */
    public Image.Plane[] m44921f() {
        if (this.f37461c == null) {
            return null;
        }
        return this.f37461c.m64388a();
    }

    /* renamed from: g */
    public int m44922g() {
        return this.f37464f;
    }

    /* renamed from: h */
    public int m44923h() {
        return this.f37462d;
    }

    public InputImage(Image image, int i11, int i12, int i13, Matrix matrix) {
        AbstractC13910m.m49335l(image);
        this.f37461c = new C20065a(image);
        this.f37462d = i11;
        this.f37463e = i12;
        m44914i(i13);
        this.f37464f = i13;
        this.f37465g = 35;
        this.f37466h = matrix;
    }
}
