package com.yandex.mapkit.offline_cache.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.work.AbstractC2994l;
import androidx.work.C2927f;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.logging.Logger;

/* loaded from: classes5.dex */
public class BackgroundDownloadJob extends Worker implements BackgroundWorkerListener {
    private static Logger LOGGER = Logger.getLogger(BackgroundDownloadJob.class.getCanonicalName());
    protected static final String TAG = "mapkit_background_download";

    public BackgroundDownloadJob(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* renamed from: a */
    public static /* synthetic */ void m47856a(BackgroundDownloadJob backgroundDownloadJob, BackgroundDownloadInitializer backgroundDownloadInitializer) {
        backgroundDownloadJob.getClass();
        backgroundDownloadInitializer.setListener(backgroundDownloadJob);
        backgroundDownloadInitializer.initializeMapkit();
    }

    @Override // androidx.work.Worker
    @NonNull
    public synchronized AbstractC2994l.a doWork() {
        LOGGER.info("Start background download job");
        final BackgroundDownloadInitializer initializer = BackgroundDownloadManager.getInitializer();
        if (initializer != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.yandex.mapkit.offline_cache.internal.a
                @Override // java.lang.Runnable
                public final void run() {
                    BackgroundDownloadJob.m47856a(this.f40103a, initializer);
                }
            });
        }
        try {
            try {
                wait();
                LOGGER.info("Stop background download job");
            } catch (InterruptedException unused) {
                LOGGER.info("Background download job interrupted");
                AbstractC2994l.a aVarM14042b = AbstractC2994l.a.m14042b();
                if (initializer != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.yandex.mapkit.offline_cache.internal.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            initializer.setListener(null);
                        }
                    });
                }
                return aVarM14042b;
            }
        } finally {
            if (initializer != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.yandex.mapkit.offline_cache.internal.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        initializer.setListener(null);
                    }
                });
            }
        }
        return AbstractC2994l.a.m14043c();
    }

    @Override // androidx.work.AbstractC2994l
    public synchronized void onStopped() {
        notifyAll();
    }

    @Override // com.yandex.mapkit.offline_cache.internal.BackgroundWorkerListener
    public void updateForegroundInfo(@NonNull C2927f c2927f) {
        setForegroundAsync(c2927f);
    }
}
