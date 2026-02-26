package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import d00.AbstractC13877b;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.google.android.gms.common.images.b */
/* loaded from: classes5.dex */
public final class RunnableC8926b implements Runnable {
    public RunnableC8926b(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z11, CountDownLatch countDownLatch) {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC13877b.m49190a("OnBitmapLoadedRunnable must be executed in the main thread");
        throw null;
    }
}
