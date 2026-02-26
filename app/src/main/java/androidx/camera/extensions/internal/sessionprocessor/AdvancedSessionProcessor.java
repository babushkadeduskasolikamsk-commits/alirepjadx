package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.AbstractC1009a2;
import androidx.camera.core.impl.AbstractC1136z1;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1046j2;
import androidx.camera.core.impl.InterfaceC1062n2;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.extensions.impl.advanced.ImageProcessorImpl;
import androidx.camera.extensions.impl.advanced.ImageReferenceImpl;
import androidx.camera.extensions.impl.advanced.OutputSurfaceConfigurationImpl;
import androidx.camera.extensions.impl.advanced.OutputSurfaceImpl;
import androidx.camera.extensions.impl.advanced.RequestProcessorImpl;
import androidx.camera.extensions.impl.advanced.SessionProcessorImpl;
import androidx.core.util.AbstractC1614i;
import androidx.view.C2141c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p315j$.util.Objects;
import p597s1.C21369d;

/* loaded from: classes3.dex */
public abstract class AdvancedSessionProcessor extends AbstractC1219g {

    public static class CallbackAdapter implements InterfaceC1046j2.a {
        private final RequestProcessorImpl.Callback mCallback;

        public CallbackAdapter(@NonNull RequestProcessorImpl.Callback callback) {
            this.mCallback = callback;
        }

        private RequestProcessorImpl.Request getImplRequest(InterfaceC1046j2.b bVar) {
            AbstractC1614i.m7162a(bVar instanceof RequestAdapter);
            return ((RequestAdapter) bVar).getImplRequest();
        }

        public void onCaptureBufferLost(@NonNull InterfaceC1046j2.b bVar, long j11, int i11) {
            this.mCallback.onCaptureBufferLost(getImplRequest(bVar), j11, i11);
        }

        public void onCaptureCompleted(@NonNull InterfaceC1046j2.b bVar, @Nullable InterfaceC1071q interfaceC1071q) {
            CaptureResult captureResultMo3152e = interfaceC1071q.mo3152e();
            AbstractC1614i.m7163b(captureResultMo3152e instanceof TotalCaptureResult, "CaptureResult in cameraCaptureResult is not a TotalCaptureResult");
            this.mCallback.onCaptureCompleted(getImplRequest(bVar), (TotalCaptureResult) captureResultMo3152e);
        }

        public void onCaptureFailed(@NonNull InterfaceC1046j2.b bVar, @Nullable CameraCaptureFailure cameraCaptureFailure) {
            Object objM3889a = cameraCaptureFailure.m3889a();
            AbstractC1614i.m7163b(objM3889a instanceof CaptureFailure, "CameraCaptureFailure does not contain CaptureFailure.");
            this.mCallback.onCaptureFailed(getImplRequest(bVar), (CaptureFailure) objM3889a);
        }

        public void onCaptureProgressed(@NonNull InterfaceC1046j2.b bVar, @NonNull InterfaceC1071q interfaceC1071q) {
            CaptureResult captureResultMo3152e = interfaceC1071q.mo3152e();
            AbstractC1614i.m7163b(captureResultMo3152e != null, "Cannot get CaptureResult from the cameraCaptureResult ");
            this.mCallback.onCaptureProgressed(getImplRequest(bVar), captureResultMo3152e);
        }

        public void onCaptureSequenceAborted(int i11) {
            this.mCallback.onCaptureSequenceAborted(i11);
        }

        public void onCaptureSequenceCompleted(int i11, long j11) {
            this.mCallback.onCaptureSequenceCompleted(i11, j11);
        }

        public void onCaptureStarted(@NonNull InterfaceC1046j2.b bVar, long j11, long j12) {
            this.mCallback.onCaptureStarted(getImplRequest(bVar), j11, j12);
        }
    }

    public static class ExtensionMetadataMonitor {

        @Nullable
        private final C2141c0 mCurrentExtensionTypeLiveData;

        @Nullable
        private final C2141c0 mExtensionStrengthLiveData;

        public ExtensionMetadataMonitor(@Nullable C2141c0 c2141c0, @Nullable C2141c0 c2141c02) {
            this.mCurrentExtensionTypeLiveData = c2141c0;
            this.mExtensionStrengthLiveData = c2141c02;
        }

        private int convertExtensionMode(int i11) {
            if (i11 == 0) {
                return 5;
            }
            if (i11 == 1) {
                return 4;
            }
            if (i11 == 2) {
                return 1;
            }
            if (i11 != 3) {
                return i11 != 4 ? 0 : 3;
            }
            return 2;
        }

        public void checkExtensionMetadata(Map<CaptureResult.Key, Object> map) {
            Object obj;
            Object obj2;
            if (Build.VERSION.SDK_INT >= 34) {
                if (this.mCurrentExtensionTypeLiveData != null && (obj2 = map.get(CaptureResult.EXTENSION_CURRENT_TYPE)) != null) {
                    Integer num = (Integer) obj2;
                    if (!Objects.equals(this.mCurrentExtensionTypeLiveData.mo3271f(), Integer.valueOf(convertExtensionMode(num.intValue())))) {
                        this.mCurrentExtensionTypeLiveData.mo10281m(Integer.valueOf(convertExtensionMode(num.intValue())));
                    }
                }
                if (this.mExtensionStrengthLiveData == null || (obj = map.get(CaptureResult.EXTENSION_STRENGTH)) == null || Objects.equals(this.mExtensionStrengthLiveData.mo3271f(), obj)) {
                    return;
                }
                this.mExtensionStrengthLiveData.mo10281m((Integer) obj);
            }
        }
    }

    public static class ImageProcessorAdapter {
        private final ImageProcessorImpl mImpl;

        public ImageProcessorAdapter(ImageProcessorImpl imageProcessorImpl) {
            this.mImpl = imageProcessorImpl;
        }

        public void onNextImageAvailable(int i11, long j11, @NonNull InterfaceC1216d interfaceC1216d, @Nullable String str) {
            this.mImpl.onNextImageAvailable(i11, j11, new ImageReferenceImplAdapter(interfaceC1216d), str);
        }
    }

    public static class ImageReferenceImplAdapter implements ImageReferenceImpl {
        private final InterfaceC1216d mImageReference;

        public ImageReferenceImplAdapter(InterfaceC1216d interfaceC1216d) {
        }

        public boolean decrement() {
            throw null;
        }

        @Nullable
        public Image get() {
            throw null;
        }

        public boolean increment() {
            throw null;
        }
    }

    public static class OutputSurfaceConfigurationImplAdapter implements OutputSurfaceConfigurationImpl {
        private final OutputSurfaceImpl mAnalysisOutputSurface;
        private final OutputSurfaceImpl mCaptureOutputSurface;
        private final OutputSurfaceImpl mPostviewOutputSurface;
        private final OutputSurfaceImpl mPreviewOutputSurface;

        public OutputSurfaceConfigurationImplAdapter(@NonNull AbstractC1009a2 abstractC1009a2) {
            this.mPreviewOutputSurface = new OutputSurfaceImplAdapter(abstractC1009a2.m4051d());
            this.mCaptureOutputSurface = new OutputSurfaceImplAdapter(abstractC1009a2.m4049b());
            abstractC1009a2.m4048a();
            this.mAnalysisOutputSurface = null;
            abstractC1009a2.m4050c();
            this.mPostviewOutputSurface = null;
        }

        @Nullable
        public OutputSurfaceImpl getImageAnalysisOutputSurface() {
            return this.mAnalysisOutputSurface;
        }

        @NonNull
        public OutputSurfaceImpl getImageCaptureOutputSurface() {
            return this.mCaptureOutputSurface;
        }

        @Nullable
        public OutputSurfaceImpl getPostviewOutputSurface() {
            return this.mPostviewOutputSurface;
        }

        @NonNull
        public OutputSurfaceImpl getPreviewOutputSurface() {
            return this.mPreviewOutputSurface;
        }
    }

    public static class OutputSurfaceImplAdapter implements OutputSurfaceImpl {
        private final AbstractC1136z1 mOutputSurface;

        public OutputSurfaceImplAdapter(AbstractC1136z1 abstractC1136z1) {
            this.mOutputSurface = abstractC1136z1;
        }

        public int getImageFormat() {
            return this.mOutputSurface.m4483a();
        }

        @NonNull
        public Size getSize() {
            return this.mOutputSurface.m4484b();
        }

        @NonNull
        public Surface getSurface() {
            return this.mOutputSurface.m4485c();
        }
    }

    public static class RequestAdapter implements InterfaceC1046j2.b {
        private final RequestProcessorImpl.Request mImplRequest;
        private final Config mParameters;
        private final List<Integer> mTargetOutputConfigIds;
        private final int mTemplateId;

        public RequestAdapter(@NonNull RequestProcessorImpl.Request request) {
            this.mImplRequest = request;
            ArrayList arrayList = new ArrayList();
            Iterator it = request.getTargetOutputConfigIds().iterator();
            while (it.hasNext()) {
                arrayList.add((Integer) it.next());
            }
            this.mTargetOutputConfigIds = arrayList;
            C21369d.b bVar = new C21369d.b();
            for (CaptureRequest.Key key : request.getParameters().keySet()) {
                bVar.m68568b(key, request.getParameters().get(key));
            }
            this.mParameters = bVar.m68567a();
            this.mTemplateId = request.getTemplateId().intValue();
        }

        @Nullable
        public RequestProcessorImpl.Request getImplRequest() {
            return this.mImplRequest;
        }

        @NonNull
        public Config getParameters() {
            return this.mParameters;
        }

        @NonNull
        public List<Integer> getTargetOutputConfigIds() {
            return this.mTargetOutputConfigIds;
        }

        public int getTemplateId() {
            return this.mTemplateId;
        }
    }

    public class RequestProcessorImplAdapter implements RequestProcessorImpl {
        private final InterfaceC1046j2 mRequestProcessor;
        final /* synthetic */ AdvancedSessionProcessor this$0;

        public RequestProcessorImplAdapter(@NonNull AdvancedSessionProcessor advancedSessionProcessor, InterfaceC1046j2 interfaceC1046j2) {
            this.mRequestProcessor = interfaceC1046j2;
        }

        public void abortCaptures() {
            this.mRequestProcessor.m4141a();
        }

        public void setImageProcessor(int i11, @NonNull ImageProcessorImpl imageProcessorImpl) {
            new ImageProcessorAdapter(imageProcessorImpl);
            throw null;
        }

        public int setRepeating(@NonNull RequestProcessorImpl.Request request, @NonNull RequestProcessorImpl.Callback callback) {
            return this.mRequestProcessor.m4142b(new RequestAdapter(request), new CallbackAdapter(callback));
        }

        public void stopRepeating() {
            this.mRequestProcessor.m4144d();
        }

        public int submit(@NonNull RequestProcessorImpl.Request request, @NonNull RequestProcessorImpl.Callback callback) {
            return this.mRequestProcessor.m4145e(new RequestAdapter(request), new CallbackAdapter(callback));
        }

        public int submit(@NonNull List<RequestProcessorImpl.Request> list, @NonNull RequestProcessorImpl.Callback callback) {
            ArrayList arrayList = new ArrayList();
            Iterator<RequestProcessorImpl.Request> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new RequestAdapter(it.next()));
            }
            return this.mRequestProcessor.m4143c(arrayList, new CallbackAdapter(callback));
        }
    }

    public static class SessionProcessorImplCaptureCallbackAdapter implements SessionProcessorImpl.CaptureCallback {
        private final InterfaceC1062n2.a mCaptureCallback;

        @Nullable
        private final ExtensionMetadataMonitor mExtensionMetadataMonitor;
        private long mOnCaptureStartedTimestamp;

        @NonNull
        private final C1082s2 mTagBundle;
        private boolean mWillReceiveOnCaptureCompleted;

        public SessionProcessorImplCaptureCallbackAdapter(@NonNull InterfaceC1062n2.a aVar, @NonNull C1082s2 c1082s2, boolean z11) {
            this(aVar, c1082s2, null, z11);
        }

        public void onCaptureCompleted(long j11, int i11, Map<CaptureResult.Key, Object> map) {
            ExtensionMetadataMonitor extensionMetadataMonitor = this.mExtensionMetadataMonitor;
            if (extensionMetadataMonitor != null) {
                extensionMetadataMonitor.checkExtensionMetadata(map);
            }
            if (this.mWillReceiveOnCaptureCompleted) {
                this.mCaptureCallback.m4216f(j11, i11, new C1217e(j11, this.mTagBundle, map));
                this.mCaptureCallback.m4211a(i11);
            }
        }

        public void onCaptureFailed(int i11) {
            this.mCaptureCallback.m4212b(i11);
        }

        public void onCaptureProcessProgressed(int i11) {
            this.mCaptureCallback.onCaptureProcessProgressed(i11);
        }

        public void onCaptureProcessStarted(int i11) {
            this.mCaptureCallback.m4215e(i11);
        }

        public void onCaptureSequenceAborted(int i11) {
            this.mCaptureCallback.m4214d(i11);
        }

        public void onCaptureSequenceCompleted(int i11) {
            if (this.mWillReceiveOnCaptureCompleted) {
                return;
            }
            InterfaceC1062n2.a aVar = this.mCaptureCallback;
            long j11 = this.mOnCaptureStartedTimestamp;
            aVar.m4216f(j11, i11, new C1217e(j11, this.mTagBundle, Collections.EMPTY_MAP));
            this.mCaptureCallback.m4211a(i11);
        }

        public void onCaptureStarted(int i11, long j11) {
            this.mOnCaptureStartedTimestamp = j11;
            this.mCaptureCallback.m4213c(i11, j11);
        }

        public SessionProcessorImplCaptureCallbackAdapter(@NonNull InterfaceC1062n2.a aVar, @NonNull C1082s2 c1082s2, @Nullable ExtensionMetadataMonitor extensionMetadataMonitor, boolean z11) {
            this.mOnCaptureStartedTimestamp = -1L;
            this.mCaptureCallback = aVar;
            this.mTagBundle = c1082s2;
            this.mExtensionMetadataMonitor = extensionMetadataMonitor;
            this.mWillReceiveOnCaptureCompleted = z11;
        }
    }
}
