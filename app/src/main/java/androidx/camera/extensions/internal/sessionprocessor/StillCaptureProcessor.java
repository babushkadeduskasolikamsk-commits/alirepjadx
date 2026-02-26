package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.support.v4.media.AbstractC0272a;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.AbstractC1136z1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import androidx.camera.extensions.impl.ProcessResultImpl;
import androidx.camera.extensions.internal.sessionprocessor.C1215c;
import androidx.core.util.AbstractC1614i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p597s1.AbstractC21368c;
import p597s1.AbstractC21370e;
import p597s1.C21367b;
import p633u1.C21970b;

/* loaded from: classes3.dex */
class StillCaptureProcessor {
    private static final String TAG = "StillCaptureProcessor";
    private static final long UNSPECIFIED_TIMESTAMP = -1;
    C21970b mCaptureOutputSurface;

    @NonNull
    final CaptureProcessorImpl mCaptureProcessorImpl;
    private boolean mIsPostviewConfigured;

    @NonNull
    final C1215c mCaptureResultImageMatcher = new C1215c();
    final Object mLock = new Object();

    @NonNull
    @GuardedBy
    HashMap<Integer, Pair<InterfaceC1216d, TotalCaptureResult>> mCaptureResults = new HashMap<>();

    @GuardedBy
    OnCaptureResultCallback mOnCaptureResultCallback = null;

    @GuardedBy
    TotalCaptureResult mSourceCaptureResult = null;

    @GuardedBy
    boolean mIsClosed = false;
    long mTimeStampForOutputImage = -1;

    public interface OnCaptureResultCallback {
        void onCaptureCompleted(long j11, @NonNull List<Pair<CaptureResult.Key, Object>> list);

        void onCaptureProcessProgressed(int i11);

        void onError(@NonNull Exception exc);

        void onProcessCompleted();
    }

    public StillCaptureProcessor(@NonNull CaptureProcessorImpl captureProcessorImpl, @NonNull Surface surface, @NonNull Size size, @Nullable AbstractC1136z1 abstractC1136z1, boolean z11) {
        this.mCaptureProcessorImpl = captureProcessorImpl;
        C21970b c21970b = new C21970b(surface, size, z11);
        this.mCaptureOutputSurface = c21970b;
        captureProcessorImpl.onOutputSurface(c21970b.m70144c(), 35);
        captureProcessorImpl.onImageFormatUpdate(35);
        this.mIsPostviewConfigured = false;
        captureProcessorImpl.onResolutionUpdate(size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public /* synthetic */ void lambda$process$1(boolean z11, HashMap map, final OnCaptureResultCallback onCaptureResultCallback) {
        synchronized (this.mLock) {
            try {
                try {
                    try {
                    } catch (Exception e11) {
                        AbstractC0967c1.m3809d(TAG, "mCaptureProcessorImpl.process exception ", e11);
                        this.mOnCaptureResultCallback = null;
                        if (onCaptureResultCallback != null) {
                            onCaptureResultCallback.onError(e11);
                        }
                        AbstractC0967c1.m3806a(TAG, "CaptureProcessorImpl.process() finish");
                        OnCaptureResultCallback onCaptureResultCallback2 = this.mOnCaptureResultCallback;
                        if (onCaptureResultCallback2 != null) {
                            onCaptureResultCallback2.onProcessCompleted();
                        }
                    }
                    if (this.mIsClosed) {
                        AbstractC0967c1.m3806a(TAG, "Ignore process() in closed state.");
                        AbstractC0967c1.m3806a(TAG, "CaptureProcessorImpl.process() finish");
                        OnCaptureResultCallback onCaptureResultCallback3 = this.mOnCaptureResultCallback;
                        if (onCaptureResultCallback3 != null) {
                            onCaptureResultCallback3.onProcessCompleted();
                            this.mOnCaptureResultCallback = null;
                        }
                        clearCaptureResults();
                        return;
                    }
                    AbstractC0967c1.m3806a(TAG, "CaptureProcessorImpl.process() begin");
                    AbstractC21370e abstractC21370e = AbstractC21370e.f63310e;
                    if (AbstractC21368c.m68564d(abstractC21370e) && C21367b.m68559c(abstractC21370e) && z11 && this.mIsPostviewConfigured) {
                        this.mCaptureProcessorImpl.processWithPostview(map, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.1
                            public void onCaptureCompleted(long j11, @NonNull List<Pair<CaptureResult.Key, Object>> list) {
                                onCaptureResultCallback.onCaptureCompleted(j11, list);
                            }

                            public void onCaptureProcessProgressed(int i11) {
                                onCaptureResultCallback.onCaptureProcessProgressed(i11);
                            }
                        }, AbstractC1101a.m4330a());
                    } else {
                        AbstractC21370e abstractC21370e2 = AbstractC21370e.f63309d;
                        if (AbstractC21368c.m68564d(abstractC21370e2) && C21367b.m68559c(abstractC21370e2)) {
                            this.mCaptureProcessorImpl.process(map, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.2
                                public void onCaptureCompleted(long j11, @NonNull List<Pair<CaptureResult.Key, Object>> list) {
                                    onCaptureResultCallback.onCaptureCompleted(j11, list);
                                }

                                public void onCaptureProcessProgressed(int i11) {
                                    onCaptureResultCallback.onCaptureProcessProgressed(i11);
                                }
                            }, AbstractC1101a.m4330a());
                        } else {
                            this.mCaptureProcessorImpl.process(map);
                        }
                    }
                    AbstractC0967c1.m3806a(TAG, "CaptureProcessorImpl.process() finish");
                    OnCaptureResultCallback onCaptureResultCallback4 = this.mOnCaptureResultCallback;
                    if (onCaptureResultCallback4 != null) {
                        onCaptureResultCallback4.onProcessCompleted();
                        this.mOnCaptureResultCallback = null;
                    }
                    clearCaptureResults();
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Throwable th3) {
                AbstractC0967c1.m3806a(TAG, "CaptureProcessorImpl.process() finish");
                OnCaptureResultCallback onCaptureResultCallback5 = this.mOnCaptureResultCallback;
                if (onCaptureResultCallback5 != null) {
                    onCaptureResultCallback5.onProcessCompleted();
                    this.mOnCaptureResultCallback = null;
                }
                clearCaptureResults();
                throw th3;
            }
        }
    }

    public void clearCaptureResults() {
        synchronized (this.mLock) {
            try {
                Iterator<Pair<InterfaceC1216d, TotalCaptureResult>> it = this.mCaptureResults.values().iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next().first);
                    throw null;
                }
                this.mCaptureResults.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void close() {
        synchronized (this.mLock) {
            AbstractC0967c1.m3806a(TAG, "Close the StillCaptureProcessor");
            this.mIsClosed = true;
            clearCaptureResults();
            this.mCaptureResultImageMatcher.m4747e();
            this.mCaptureResultImageMatcher.m4746d();
            this.mCaptureOutputSurface.m70143b();
        }
    }

    public void notifyCaptureResult(@NonNull TotalCaptureResult totalCaptureResult, int i11) {
        Long l11;
        this.mCaptureResultImageMatcher.m4745c(totalCaptureResult, i11);
        if (this.mTimeStampForOutputImage == -1 && (l11 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP)) != null) {
            long jLongValue = l11.longValue();
            this.mTimeStampForOutputImage = jLongValue;
            this.mCaptureOutputSurface.m70145d(jLongValue);
        }
        synchronized (this.mLock) {
            try {
                if (this.mSourceCaptureResult == null) {
                    this.mSourceCaptureResult = totalCaptureResult;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void notifyImage(@NonNull InterfaceC1216d interfaceC1216d) {
        this.mCaptureResultImageMatcher.m4749g(interfaceC1216d);
    }

    public void process(@NonNull Map<Integer, Pair<InterfaceC1216d, TotalCaptureResult>> map, @NonNull final OnCaptureResultCallback onCaptureResultCallback, final boolean z11) {
        final HashMap map2 = new HashMap();
        synchronized (this.mLock) {
            Iterator<Integer> it = map.keySet().iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(map.get(it.next()).first);
                throw null;
            }
        }
        AbstractC1101a.m4332c().execute(new Runnable() { // from class: androidx.camera.extensions.internal.sessionprocessor.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f4156a.lambda$process$1(z11, map2, onCaptureResultCallback);
            }
        });
    }

    public void startCapture(final boolean z11, @NonNull final List<Integer> list, @NonNull final OnCaptureResultCallback onCaptureResultCallback) {
        AbstractC0967c1.m3806a(TAG, "Start the capture: enablePostview=" + z11);
        this.mTimeStampForOutputImage = -1L;
        synchronized (this.mLock) {
            AbstractC1614i.m7171j(!this.mIsClosed, "StillCaptureProcessor is closed. Can't invoke startCapture()");
            this.mOnCaptureResultCallback = onCaptureResultCallback;
            clearCaptureResults();
        }
        this.mCaptureResultImageMatcher.m4746d();
        this.mCaptureResultImageMatcher.m4753k(new C1215c.a() { // from class: androidx.camera.extensions.internal.sessionprocessor.i
        });
    }
}
