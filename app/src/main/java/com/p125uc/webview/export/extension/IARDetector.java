package com.p125uc.webview.export.extension;

import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.interfaces.InvokeObject;

@Api
/* loaded from: classes5.dex */
public interface IARDetector {

    @Api
    public static class ARDetector implements IARDetector {
        protected ResultListener mListener = null;

        @Override // com.p125uc.webview.export.extension.IARDetector
        public String getVersion() {
            return ShareConstants.PARAMS_INVALID;
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void init(int i11, int i12, int i13, int i14, int i15) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public final boolean isDetector() {
            return true;
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void pause() {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void removeMarkers() {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void resume() {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void setARSessionFrame(ARSessionFrame aRSessionFrame) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public final String setARSessionFrameFilter(ARSessionFrame aRSessionFrame) {
            return null;
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void setMarkers(String[] strArr) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void setOption(String str) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void setResultListener(ResultListener resultListener) {
            this.mListener = resultListener;
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void stop() {
        }
    }

    @Api
    public static class ARFilter implements IARDetector {
        protected ResultListener mListener = null;

        @Override // com.p125uc.webview.export.extension.IARDetector
        public String getVersion() {
            return ShareConstants.PARAMS_INVALID;
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void init(int i11, int i12, int i13, int i14, int i15) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public final boolean isDetector() {
            return false;
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void pause() {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void removeMarkers() {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void resume() {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public final void setARSessionFrame(ARSessionFrame aRSessionFrame) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public String setARSessionFrameFilter(ARSessionFrame aRSessionFrame) {
            return "";
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void setMarkers(String[] strArr) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void setOption(String str) {
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void setResultListener(ResultListener resultListener) {
            this.mListener = resultListener;
        }

        @Override // com.p125uc.webview.export.extension.IARDetector
        public void stop() {
        }
    }

    @Api
    public static class ARSessionFrame {
        public byte[] data;
        public int format;
        public int frameId;
        public int height;
        public int imageRotation;
        public int rotation;
        public int width;
    }

    @Api
    public interface ResultListener extends InvokeObject {
        void onInit(int i11);

        void onResult(String str);

        void onResult(String str, Object obj);
    }

    String getVersion();

    void init(int i11, int i12, int i13, int i14, int i15);

    boolean isDetector();

    void pause();

    void removeMarkers();

    void resume();

    void setARSessionFrame(ARSessionFrame aRSessionFrame);

    String setARSessionFrameFilter(ARSessionFrame aRSessionFrame);

    void setMarkers(String[] strArr);

    void setOption(String str);

    void setResultListener(ResultListener resultListener);

    void stop();
}
