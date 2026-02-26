package com.aliexpress.aer.reviews.product.viewmodel.repository;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Size;
import android.webkit.MimeTypeMap;
import androidx.exifinterface.media.ExifInterface;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.reviews.product.data.pojo.ImageParams;
import com.bumptech.glide.load.resource.bitmap.AbstractC8400d0;
import hc0.AbstractC15098b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.FilesKt;
import kotlin.text.StringsKt;
import p222fn.AbstractC14513b;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.repository.g */
/* loaded from: classes4.dex */
public final class C7388g {

    /* renamed from: a */
    public final ImageParams f23037a;

    public C7388g(ImageParams imageParams) {
        Intrinsics.checkNotNullParameter(imageParams, "imageParams");
        this.f23037a = imageParams;
    }

    /* renamed from: a */
    public final MediaFile m28080a(MediaFile mediaFile) throws IOException {
        Bitmap bitmapM31687n;
        if (!m28085f(mediaFile)) {
            Integer numM28083d = m28083d(mediaFile);
            return numM28083d != null ? m28090k(mediaFile, numM28083d.intValue()) : mediaFile;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(mediaFile.getFile().getAbsolutePath());
        Integer numM28083d2 = m28083d(mediaFile);
        if (numM28083d2 != null) {
            bitmapM31687n = AbstractC8400d0.m31687n(bitmapDecodeFile, numM28083d2.intValue());
            bitmapDecodeFile.recycle();
        } else {
            bitmapM31687n = bitmapDecodeFile;
        }
        Intrinsics.checkNotNull(bitmapM31687n);
        MediaFile mediaFileM28081b = m28081b(bitmapM31687n, mediaFile);
        bitmapDecodeFile.recycle();
        return mediaFileM28081b;
    }

    /* renamed from: b */
    public final MediaFile m28081b(Bitmap bitmap, MediaFile mediaFile) throws IOException {
        MediaFile mediaFileM28086g = m28086g(mediaFile);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                if (bitmap.compress(Bitmap.CompressFormat.JPEG, this.f23037a.getCompressionRatio(), byteArrayOutputStream)) {
                    m28089j(mediaFileM28086g, byteArrayOutputStream);
                }
                bitmap.recycle();
                AbstractC15098b.m52762j(byteArrayOutputStream);
                return mediaFileM28086g;
            } catch (Exception e11) {
                C21415i.m68740b().m68743e(new ImageResizerException(e11));
                AbstractC15098b.m52762j(byteArrayOutputStream);
                return mediaFile;
            }
        } catch (Throwable th2) {
            AbstractC15098b.m52762j(byteArrayOutputStream);
            throw th2;
        }
    }

    /* renamed from: c */
    public final int m28082c(MediaFile mediaFile) {
        return new ExifInterface(mediaFile.getFile()).m9396o("Orientation", 0);
    }

    /* renamed from: d */
    public final Integer m28083d(MediaFile mediaFile) {
        int iM28082c = m28082c(mediaFile);
        if (iM28082c == 3) {
            return 180;
        }
        if (iM28082c != 6) {
            return iM28082c != 8 ? null : 270;
        }
        return 90;
    }

    /* renamed from: e */
    public final Size m28084e(ImageParams imageParams, Size size) {
        float bigSideMaxSizePx = imageParams.getBigSideMaxSizePx();
        if (size.getWidth() > bigSideMaxSizePx && size.getWidth() >= size.getHeight()) {
            return new Size((int) bigSideMaxSizePx, (int) (size.getHeight() / (size.getWidth() / bigSideMaxSizePx)));
        }
        if (size.getHeight() <= bigSideMaxSizePx || size.getHeight() < size.getWidth()) {
            return null;
        }
        return new Size((int) (size.getWidth() / (size.getHeight() / bigSideMaxSizePx)), (int) bigSideMaxSizePx);
    }

    /* renamed from: f */
    public final boolean m28085f(MediaFile mediaFile) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(mediaFile.getUri().toString());
        return (Intrinsics.areEqual(fileExtensionFromUrl, "jpg") || Intrinsics.areEqual(fileExtensionFromUrl, "jpeg")) ? false : true;
    }

    /* renamed from: g */
    public final MediaFile m28086g(MediaFile mediaFile) throws IOException {
        if (!m28085f(mediaFile)) {
            return mediaFile;
        }
        String name = mediaFile.getFile().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) name, new String[]{"."}, false, 0, 6, (Object) null));
        if (str == null) {
            str = "media_" + System.currentTimeMillis();
        }
        File fileCreateTempFile = File.createTempFile(str, ".jpg", mediaFile.getFile().getParentFile());
        Intrinsics.checkNotNull(fileCreateTempFile);
        return mediaFile.copy(fileCreateTempFile, "image/jpeg");
    }

    /* renamed from: h */
    public final MediaFile m28087h(MediaFile file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Size sizeM28084e = m28084e(this.f23037a, AbstractC14513b.m51072a(file));
        return sizeM28084e != null ? m28088i(file, sizeM28084e) : m28080a(file);
    }

    /* renamed from: i */
    public final MediaFile m28088i(MediaFile mediaFile, Size size) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(mediaFile.getFile().getAbsolutePath());
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, size.getWidth(), size.getHeight(), false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        Integer numM28083d = m28083d(mediaFile);
        if (numM28083d != null) {
            Bitmap bitmapM31687n = AbstractC8400d0.m31687n(bitmapCreateScaledBitmap, numM28083d.intValue());
            bitmapCreateScaledBitmap.recycle();
            if (bitmapM31687n != null) {
                bitmapCreateScaledBitmap = bitmapM31687n;
            }
        }
        bitmapDecodeFile.recycle();
        return m28081b(bitmapCreateScaledBitmap, mediaFile);
    }

    /* renamed from: j */
    public final void m28089j(MediaFile mediaFile, ByteArrayOutputStream byteArrayOutputStream) {
        File file = mediaFile.getFile();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        FilesKt.writeBytes(file, byteArray);
    }

    /* renamed from: k */
    public final MediaFile m28090k(MediaFile mediaFile, int i11) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(mediaFile.getFile().getAbsolutePath());
        Bitmap bitmapM31687n = AbstractC8400d0.m31687n(bitmapDecodeFile, i11);
        bitmapDecodeFile.recycle();
        Intrinsics.checkNotNull(bitmapM31687n);
        return m28081b(bitmapM31687n, mediaFile);
    }
}
