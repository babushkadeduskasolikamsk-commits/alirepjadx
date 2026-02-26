package com.taobao.tao.log.upload;

import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class UploadQueue {
    private String TAG;
    private Map<String, FileUploadListener> fileUploadListenerMap;

    public static class CreateInstance {
        private static UploadQueue instance = new UploadQueue();

        private CreateInstance() {
        }
    }

    public static synchronized UploadQueue getInstance() {
        return CreateInstance.instance;
    }

    public FileUploadListener popListener(String str) {
        FileUploadListener fileUploadListener = this.fileUploadListenerMap.get(str);
        if (fileUploadListener == null) {
            return null;
        }
        this.fileUploadListenerMap.remove(str);
        return fileUploadListener;
    }

    public void pushListener(String str, FileUploadListener fileUploadListener) {
        if (str == null || fileUploadListener == null) {
            return;
        }
        this.fileUploadListenerMap.put(str, fileUploadListener);
    }

    private UploadQueue() {
        this.TAG = "TLOG.UploadQueue";
        this.fileUploadListenerMap = new ConcurrentHashMap();
    }
}
