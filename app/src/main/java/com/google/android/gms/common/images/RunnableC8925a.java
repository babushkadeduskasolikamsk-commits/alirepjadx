package com.google.android.gms.common.images;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import d00.AbstractC13877b;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.google.android.gms.common.images.a */
/* loaded from: classes5.dex */
public final class RunnableC8925a implements Runnable {

    /* renamed from: a */
    public final Uri f28228a;

    /* renamed from: b */
    public final AssetFileDescriptor f28229b;

    public RunnableC8925a(ImageManager imageManager, Uri uri, AssetFileDescriptor assetFileDescriptor) {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Bitmap bitmapDecodeStream;
        boolean z11;
        Bitmap bitmap;
        AbstractC13877b.m49191b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
        AssetFileDescriptor assetFileDescriptor = this.f28229b;
        if (assetFileDescriptor != null) {
            try {
                FileInputStream fileInputStreamCreateInputStream = assetFileDescriptor.createInputStream();
                if (fileInputStreamCreateInputStream != null) {
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStreamCreateInputStream);
                    } catch (Throwable th2) {
                        try {
                            fileInputStreamCreateInputStream.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } else {
                    bitmapDecodeStream = null;
                }
                if (fileInputStreamCreateInputStream != null) {
                    try {
                        fileInputStreamCreateInputStream.close();
                    } catch (IOException e11) {
                        e = e11;
                        Log.e("ImageManager", "Error loading bitmap for uri: ".concat(String.valueOf(this.f28228a)), e);
                        z11 = e instanceof OutOfMemoryError;
                        bitmap = bitmapDecodeStream;
                        new RunnableC8926b(null, this.f28228a, bitmap, z11, new CountDownLatch(1));
                        throw null;
                    } catch (OutOfMemoryError e12) {
                        e = e12;
                        Log.e("ImageManager", "Error loading bitmap for uri: ".concat(String.valueOf(this.f28228a)), e);
                        z11 = e instanceof OutOfMemoryError;
                        bitmap = bitmapDecodeStream;
                        new RunnableC8926b(null, this.f28228a, bitmap, z11, new CountDownLatch(1));
                        throw null;
                    }
                }
                bitmap = bitmapDecodeStream;
            } catch (IOException | OutOfMemoryError e13) {
                e = e13;
                bitmapDecodeStream = null;
            }
        } else {
            bitmap = null;
        }
        z11 = false;
        new RunnableC8926b(null, this.f28228a, bitmap, z11, new CountDownLatch(1));
        throw null;
    }
}
