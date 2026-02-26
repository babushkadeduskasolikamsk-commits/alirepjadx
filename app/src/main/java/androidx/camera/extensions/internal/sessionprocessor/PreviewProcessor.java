package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.extensions.impl.PreviewImageProcessorImpl;
import androidx.camera.extensions.impl.ProcessResultImpl;
import androidx.camera.extensions.internal.sessionprocessor.C1215c;
import java.util.List;
import p597s1.AbstractC21368c;
import p597s1.AbstractC21370e;
import p597s1.C21367b;

/* loaded from: classes3.dex */
class PreviewProcessor {
    private static final String TAG = "PreviewProcessor";

    @NonNull
    private final PreviewImageProcessorImpl mPreviewImageProcessor;

    @NonNull
    private final C1215c mCaptureResultImageMatcher = new C1215c();
    private final Object mLock = new Object();

    @GuardedBy
    private boolean mIsClosed = false;

    @GuardedBy
    private boolean mIsPaused = false;

    public interface OnCaptureResultCallback {
        void onCaptureResult(long j11, @NonNull List<Pair<CaptureResult.Key, Object>> list);
    }

    public PreviewProcessor(@NonNull PreviewImageProcessorImpl previewImageProcessorImpl, @NonNull Surface surface, @NonNull Size size) {
        this.mPreviewImageProcessor = previewImageProcessorImpl;
        previewImageProcessorImpl.onResolutionUpdate(size);
        previewImageProcessorImpl.onOutputSurface(surface, 1);
        previewImageProcessorImpl.onImageFormatUpdate(35);
    }

    private /* synthetic */ void lambda$start$0(final OnCaptureResultCallback onCaptureResultCallback, InterfaceC1216d interfaceC1216d, TotalCaptureResult totalCaptureResult, int i11) {
        synchronized (this.mLock) {
            try {
                if (this.mIsClosed || this.mIsPaused) {
                    interfaceC1216d.m4754a();
                    AbstractC0967c1.m3806a(TAG, "Ignore image in closed or paused state");
                    return;
                }
                try {
                    AbstractC21370e abstractC21370e = AbstractC21370e.f63309d;
                    if (C21367b.m68559c(abstractC21370e) && AbstractC21368c.m68564d(abstractC21370e)) {
                        this.mPreviewImageProcessor.process(interfaceC1216d.get(), totalCaptureResult, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.PreviewProcessor.1
                            public void onCaptureCompleted(long j11, @NonNull List<Pair<CaptureResult.Key, Object>> list) {
                                onCaptureResultCallback.onCaptureResult(j11, list);
                            }

                            public void onCaptureProcessProgressed(int i12) {
                            }
                        }, AbstractC1101a.m4332c());
                    } else {
                        this.mPreviewImageProcessor.process(interfaceC1216d.get(), totalCaptureResult);
                    }
                    interfaceC1216d.m4754a();
                } catch (Throwable th2) {
                    interfaceC1216d.m4754a();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void close() {
        synchronized (this.mLock) {
            this.mIsClosed = true;
            this.mCaptureResultImageMatcher.m4746d();
            this.mCaptureResultImageMatcher.m4747e();
        }
    }

    public void notifyCaptureResult(@NonNull TotalCaptureResult totalCaptureResult) {
        this.mCaptureResultImageMatcher.m4744b(totalCaptureResult);
    }

    public void notifyImage(@NonNull InterfaceC1216d interfaceC1216d) {
        this.mCaptureResultImageMatcher.m4749g(interfaceC1216d);
    }

    public void pause() {
        synchronized (this.mLock) {
            this.mIsPaused = true;
        }
    }

    public void resume() {
        synchronized (this.mLock) {
            this.mIsPaused = false;
        }
    }

    public void start(@NonNull final OnCaptureResultCallback onCaptureResultCallback) {
        this.mCaptureResultImageMatcher.m4753k(new C1215c.a() { // from class: androidx.camera.extensions.internal.sessionprocessor.f
        });
    }
}
