package com.taobao.tao.log.upload;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.android.tlog.protocol.TLogSecret;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.CommandDataCenter;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.godeye.methodtrace.file.TraceFileUploadListener;
import com.taobao.tao.log.message.MessageInfo;
import com.taobao.tao.log.message.MessageReponse;
import com.taobao.tao.log.message.MessageSender;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.task.ApplyUploadCompleteRequestTask;
import com.taobao.tao.log.task.ApplyUploadFileRequestTask;
import com.taobao.tao.log.task.LogUploadReplyTask;
import com.taobao.tao.log.utils.SimpleCrypto;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* loaded from: classes5.dex */
public class LogFileUploadManager {
    private static final int RENAME_FILE = 4;
    private static String TAG = "TLog.LogFileUploadManager";
    private static final int UPLOAD_CANCEL = 3;
    private static final int UPLOAD_FINISH = 2;
    private Context mContext;
    private JSONObject mExtData;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    public CommandInfo mParmas;
    public UploadTokenInfo[] tokenInfos;
    public String tokenType;
    public String uploadId;
    private boolean isUploading = false;
    public boolean isForceUpload = false;
    private List<String> mFiles = new ArrayList();

    public class TLogUploadListener extends OSSUploadListener {
        public TLogUploadListener(String str, String str2, String str3, String str4) {
            super(str, str2, str3, str4);
        }

        @Override // com.taobao.tao.log.upload.FileUploadListener
        public void onError(String str, String str2, String str3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            LogFileUploadManager.this.uploadFailed(this.fileName, this.contentType, str, str2, str3);
            if (LogFileUploadManager.this.mHandler.getLooper().getThread().isAlive()) {
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD_COUNT, "MSG LOG UPLOAD", "文件上传失败了：检测是否还有文件可上传  是否开启强制上传：" + LogFileUploadManager.this.isForceUpload);
                LogFileUploadManager.this.mHandler.sendEmptyMessage(2);
                return;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, LogFileUploadManager.TAG, "onError mHandler.getLooper().getThread().is not Alive, " + LogFileUploadManager.this.uploadId + " isForceUpload:" + LogFileUploadManager.this.isForceUpload);
        }

        @Override // com.taobao.tao.log.upload.FileUploadListener
        public void onSucessed(String str, String str2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Log.e("tlog-debug", "upload file onSucessed , originalFilePath = " + str);
            LogFileUploadManager.this.uploadSuccess(str, this.contentType, str2, this.ossObjectKey, this.ossEndpoint);
            if (LogFileUploadManager.this.mHandler.getLooper().getThread().isAlive()) {
                LogFileUploadManager.this.isForceUpload = true;
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD_COUNT, "MSG LOG UPLOAD", "文件上传成功了：检测是否还有文件可上传  是否开启强制上传：" + LogFileUploadManager.this.isForceUpload);
                LogFileUploadManager.this.mHandler.sendEmptyMessage(2);
                return;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, LogFileUploadManager.TAG, "onSucessed mHandler.getLooper().getThread().is not Alive, " + LogFileUploadManager.this.uploadId + " isForceUpload:" + LogFileUploadManager.this.isForceUpload);
        }
    }

    public LogFileUploadManager(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private boolean checkNetworkIsWifi() {
        if (this.isForceUpload) {
            return true;
        }
        return TLogUtils.checkNetworkIsWifi(this.mContext);
    }

    private void filePathUpload(List<String> list, String str, String str2, String str3, Map<String, String> map, FileUploadListener fileUploadListener) {
        if (!UCCore.EVENT_EXCEPTION.equalsIgnoreCase(str2) && !TextUtils.isEmpty(str)) {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：触发主动上传文件，" + str2);
            ApplyUploadFileRequestTask.execute(list, str, str2, str3, map, fileUploadListener);
            return;
        }
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "unSupport type :" + str + " " + str2 + this.uploadId + " isForceUpload:" + this.isForceUpload);
    }

    private void finish(String str, boolean z11, String str2, String str3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        HandlerThread handlerThread;
        List<String> list = this.mFiles;
        if (list != null) {
            list.clear();
        }
        uploadFinish(str, z11, str2, str3);
        if (z11 && (handlerThread = this.mHandlerThread) != null && handlerThread.getLooper() != null) {
            this.mHandlerThread.getLooper().quit();
        }
        TLog.logi(TLogConstant.MODEL, TAG, str + " and quit the handlerThread!");
        this.isForceUpload = false;
        TLogUtils.cleanDir(new File(TLogInitializer.getInstance().getFileDir() + File.separator + TLogConstant.RUBBISH_DIR));
    }

    private String getFileContentType(String str) {
        UploadTokenInfo[] uploadTokenInfoArr = this.tokenInfos;
        if (uploadTokenInfoArr == null) {
            return null;
        }
        for (UploadTokenInfo uploadTokenInfo : uploadTokenInfoArr) {
            if (uploadTokenInfo.fileInfo != null && str.equals(uploadTokenInfo.fileInfo.absolutePath)) {
                return uploadTokenInfo.fileInfo.contentType;
            }
        }
        return null;
    }

    private String getPrefixName(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.substring(0, str.indexOf("_"));
    }

    private Map<String, String> getTokenParam(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        UploadTokenInfo[] uploadTokenInfoArr = this.tokenInfos;
        if (uploadTokenInfoArr != null) {
            for (UploadTokenInfo uploadTokenInfo : uploadTokenInfoArr) {
                if (uploadTokenInfo.fileInfo != null && str.equals(uploadTokenInfo.fileInfo.absolutePath)) {
                    HashMap map = new HashMap();
                    for (Map.Entry entry : uploadTokenInfo.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                    return map;
                }
            }
        }
        uploadFailed(str, "unknown", "1", "404", "tokenNotFound");
        return null;
    }

    private void init() {
        HandlerThread handlerThread = new HandlerThread("tlog_uploadfiles", 19);
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.taobao.tao.log.upload.LogFileUploadManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                int i11 = message.what;
                if (i11 == 2) {
                    LogFileUploadManager.this.uploadFinishHandler();
                    return;
                }
                if (i11 == 3) {
                    LogFileUploadManager.this.uploadCancelHandler();
                } else {
                    if (i11 != 4) {
                        return;
                    }
                    LogFileUploadManager.this.mFiles.add((String) message.obj);
                    LogFileUploadManager.this.mHandler.sendEmptyMessage(2);
                }
            }
        };
    }

    private void persistTask() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        TLog.logi(TLogConstant.MODEL, TAG, "[persistTask] there is " + this.mFiles.size() + " task!");
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(TLogInitializer.getInstance().getContext()).edit();
        HashSet hashSet = new HashSet();
        int size = this.mFiles.size();
        if (size < 1) {
            return;
        }
        for (int i11 = 0; i11 < size; i11++) {
            hashSet.add(this.mFiles.get(i11));
        }
        editorEdit.putStringSet(TLogConstant.PERSIST_UPLOAD_FILES, hashSet);
        editorEdit.putString("userId", this.mParmas.userId);
        editorEdit.putString("serviceId", this.mParmas.serviceId);
        editorEdit.putString(TLogConstant.PERSIST_SERIAL_NUMBER, this.mParmas.sessionId + "");
        JSONObject jSONObject = this.mExtData;
        if (jSONObject != null) {
            editorEdit.putString(TLogConstant.PERSIST_EXTDATA, jSONObject.toJSONString());
        }
        editorEdit.commit();
    }

    private void preFixUpload(String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener) {
        List<String> filePath = TLogUtils.getFilePath(TLogInitializer.getInstance().getNameprefix(), 0, TLogUtils.getDays(1));
        if (filePath != null && !filePath.isEmpty()) {
            filePathUpload(filePath, "tlog", str, str2, map, fileUploadListener);
            return;
        }
        Log.e(TAG, "uploadFile failure, file path is empty");
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "null == pathList || pathList.isEmpty(), " + this.uploadId + " isForceUpload:" + this.isForceUpload);
    }

    private void remotePersistTask() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(TLogInitializer.getInstance().getContext());
        SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
        editorEdit.remove(TLogConstant.PERSIST_UPLOAD_FILES);
        editorEdit.remove("userId");
        editorEdit.remove("serviceId");
        editorEdit.remove(TLogConstant.PERSIST_SERIAL_NUMBER);
        editorEdit.remove(TLogConstant.PERSIST_TASK_ID);
        editorEdit.remove(TLogConstant.PERSIST_UPLOAD_TYPE);
        if (defaultSharedPreferences.contains(TLogConstant.PERSIST_EXTDATA)) {
            editorEdit.remove(TLogConstant.PERSIST_EXTDATA);
        }
        editorEdit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadCancelHandler() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LogUploader logUploader = TLogInitializer.getInstance().getLogUploader();
        if (logUploader != null) {
            logUploader.cancel();
        }
        TLog.logi(TLogConstant.MODEL, TAG, "Cancel : the mCurrentUploadFileInfo is null !");
        persistTask();
        finish("网络状态变更，不符合上传日志条件停止上传！", false, "5", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFinishHandler() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LogFileUploadManager logFileUploadManager;
        String str;
        String str2;
        String str3;
        if (!checkNetworkIsWifi()) {
            persistTask();
            finish("网路状态不符合上传条件！", false, "5", "");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：网路状态不符合上传条件,uploadId=" + this.uploadId + " isForceUpload:" + this.isForceUpload);
            return;
        }
        if (this.mFiles.size() <= 0) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：file size <= 0,uploadId=" + this.uploadId + " isForceUpload:" + this.isForceUpload);
            return;
        }
        String str4 = null;
        String str5 = null;
        while (this.mFiles.size() > 0) {
            str5 = this.mFiles.get(0);
            File file = new File(str5);
            if (file.exists() && file.length() != 0) {
                break;
            }
            this.mFiles.remove(0);
            file.delete();
        }
        String str6 = str5;
        if (this.mFiles.size() == 0) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：file size == 0,uploadId=" + this.uploadId + " isForceUpload:" + this.isForceUpload);
            return;
        }
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD_COUNT, "MSG LOG UPLOAD COUNT", "文件上传：上传文件");
        LogUploader logUploader = TLogInitializer.getInstance().getLogUploader();
        if (logUploader != null) {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：校验通过，开始执行文件上传,uploadId=" + this.uploadId);
            UploaderParam uploaderParam = new UploaderParam();
            uploaderParam.build(this.mParmas);
            uploaderParam.context = this.mContext;
            uploaderParam.appVersion = TLogInitializer.getInstance().getAppVersion();
            uploaderParam.logFilePathTmp = TLogInitializer.getInstance().getFileDir() + File.separator + TLogConstant.RUBBISH_DIR;
            uploaderParam.params = getTokenParam(str6);
            uploaderParam.fileContentType = getFileContentType(str6);
            if (logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_OSS)) {
                Map<String, String> map = uploaderParam.params;
                if (map != null) {
                    str4 = map.get("ossObjectKey");
                    str3 = uploaderParam.params.get("ossEndpoint");
                } else {
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：oss->params is null, uploadId=" + this.uploadId);
                    str3 = null;
                }
                Map<String, String> map2 = uploaderParam.params;
                if (map2 != null && !map2.containsKey(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY)) {
                    uploaderParam.params.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                }
            } else if (logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_ARUP)) {
                Map<String, String> map3 = uploaderParam.params;
                if (map3 != null) {
                    str4 = map3.get("ossObjectKey");
                    str3 = uploaderParam.params.get("ossEndpoint");
                } else {
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：arup->params is null, uploadId=" + this.uploadId);
                    str3 = null;
                }
                Map<String, String> map4 = uploaderParam.params;
                if (map4 != null && !map4.containsKey(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY)) {
                    uploaderParam.params.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                }
            } else {
                if (logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                    Map<String, String> map5 = uploaderParam.params;
                    if (map5 != null) {
                        str4 = map5.get("objectKey");
                        str3 = uploaderParam.params.get("endpoint");
                    } else {
                        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：ceph->params is null, uploadId=" + this.uploadId);
                    }
                } else {
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：not support this type:" + logUploader.getUploadInfo().type + ", uploadId=" + this.uploadId);
                }
                str = null;
                str2 = null;
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：校验通过，调用上传通道,uploadId=" + this.uploadId);
                logFileUploadManager = this;
                logUploader.startUpload(uploaderParam, str6, logFileUploadManager.new TLogUploadListener(str6, uploaderParam.fileContentType, str, str2));
            }
            str = str4;
            str2 = str3;
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：校验通过，调用上传通道,uploadId=" + this.uploadId);
            logFileUploadManager = this;
            logUploader.startUpload(uploaderParam, str6, logFileUploadManager.new TLogUploadListener(str6, uploaderParam.fileContentType, str, str2));
        } else {
            logFileUploadManager = this;
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：没有实现文件上传通道,uploadId=" + logFileUploadManager.uploadId);
        }
        logFileUploadManager.mFiles.remove(0);
        TLog.logi(TLogConstant.MODEL, TAG, "Current upload task has finished and to upload next -->  " + str6);
    }

    public void addFile(String str) {
        if (this.mFiles == null) {
            this.mFiles = new ArrayList();
        }
        if (TextUtils.isEmpty(str) || this.mFiles.contains(str)) {
            return;
        }
        this.mFiles.add(str);
    }

    public void addFiles(List<String> list) {
        if (this.mFiles == null) {
            this.mFiles = new ArrayList();
        }
        if (list == null || list.size() <= 0) {
            return;
        }
        for (String str : list) {
            if (!this.mFiles.contains(str)) {
                this.mFiles.add(str);
            }
        }
    }

    public void cancelUploadTask() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.isUploading) {
            if (this.mHandler.getLooper().getThread().isAlive()) {
                this.mHandler.sendEmptyMessage(3);
                TLog.logi(TLogConstant.MODEL, TAG, " The thread isAlive!");
            }
            TLog.logi(TLogConstant.MODEL, TAG, "The ConnectionChangeReceiver to sendEmptyMessage(UPLOAD_CANCEL)");
        }
    }

    public void flushFinish(boolean z11) {
        Handler handler = this.mHandler;
        if (handler == null || !handler.getLooper().getThread().isAlive()) {
            return;
        }
        this.mHandler.sendEmptyMessage(2);
        this.isUploading = true;
    }

    public int getUploadTaskCount() {
        List<String> list = this.mFiles;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public boolean isUploading() {
        return this.isUploading;
    }

    public void renameFileNotification(boolean z11, String str) {
        Handler handler = this.mHandler;
        if (handler == null || !handler.getLooper().getThread().isAlive()) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = str;
        this.mHandler.sendMessage(messageObtain);
    }

    public void startUpload() {
        Log.e("tlog-debug", "LogFileUploadManager.startUpload uploadId = " + this.uploadId);
        if (this.mFiles.size() > 0) {
            Handler handler = this.mHandler;
            if (handler == null || !handler.getLooper().getThread().isAlive()) {
                init();
            }
            TLogNative.appenderFlush(true);
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        uploadFinish("There is not files to upload!", false, "3", "");
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, "There is not files to upload!，" + this.uploadId);
    }

    public void uploadFailed(String str, String str2, String str3, String str4, String str5) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        FileUploadListener fileUploadListenerPopListener;
        FileUploadListener fileUploadListenerPopListener2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("文件上传：文件上传失败,uploadId=");
        String str6 = this.uploadId;
        if (str6 == null) {
            str6 = "-";
        }
        sb2.append(str6);
        sb2.append(" file path=");
        sb2.append(str == null ? "-" : str);
        sb2.append(" error info=");
        sb2.append(str5 != null ? str5 : "-");
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, sb2.toString());
        if (this.mParmas.opCode.equals("RDWP_APPLY_UPLOAD_TOKEN_REPLY")) {
            LogUploadReplyTask.executeFailure(this.mParmas, this.uploadId, str, str3, str4, str5, str2);
            if (this.uploadId != null && (fileUploadListenerPopListener2 = UploadQueue.getInstance().popListener(this.uploadId)) != null) {
                fileUploadListenerPopListener2.onError(str3, str5, str4);
            }
        } else {
            ApplyUploadCompleteRequestTask.executeFailure(this.mParmas, this.uploadId, str, str3, str4, str5, str2);
            if (this.mParmas.requestId != null && (fileUploadListenerPopListener = UploadQueue.getInstance().popListener(this.mParmas.requestId)) != null) {
                fileUploadListenerPopListener.onError(str3, str5, str4);
            }
        }
        TLog.logi(TLogConstant.MODEL, TAG, " upload remote file failure!");
        this.isForceUpload = false;
        TLogUtils.cleanDir(new File(TLogInitializer.getInstance().getFileDir() + File.separator + TLogConstant.RUBBISH_DIR));
    }

    public void uploadFinish(String str, boolean z11, String str2, String str3) {
        if (str != null) {
            if (!z11) {
                TextUtils.isEmpty(str3);
            }
            this.mExtData = null;
        }
        synchronized (this) {
            this.isUploading = false;
        }
    }

    public void uploadSuccess(String str, String str2, String str3, String str4, String str5) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str6 = this.uploadId;
        if (str6 == null) {
            str6 = "-";
        }
        this.uploadId = str6;
        String str7 = str == null ? "-" : str;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, TAG, "文件上传：文件上传成功,uploadId=" + this.uploadId + " file path=" + str7);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LogFileUploadManager uploadSuccess... opCode = ");
        sb2.append(this.mParmas.opCode);
        Log.e("tlog-debug", sb2.toString());
        if (this.mParmas.opCode.equals("RDWP_APPLY_UPLOAD_TOKEN_REPLY")) {
            if (this.uploadId != null) {
                FileUploadListener fileUploadListenerPopListener = UploadQueue.getInstance().popListener(this.uploadId);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("find listener by uploadId, find is null = ");
                sb3.append(fileUploadListenerPopListener == null);
                Log.e("tlog-debug", sb3.toString());
                if (fileUploadListenerPopListener != null) {
                    if (fileUploadListenerPopListener instanceof OSSUploadListener) {
                        OSSUploadListener oSSUploadListener = (OSSUploadListener) fileUploadListenerPopListener;
                        oSSUploadListener.ossEndpoint = str5;
                        oSSUploadListener.ossObjectKey = str4;
                    }
                    fileUploadListenerPopListener.onSucessed(str7, str3);
                    if (fileUploadListenerPopListener instanceof TraceFileUploadListener) {
                        return;
                    }
                }
            }
            LogUploadReplyTask.executeSuccess(this.mParmas, this.uploadId, str7, str3, str2, str4, str5);
        } else {
            if (this.mParmas.requestId != null) {
                FileUploadListener fileUploadListenerPopListener2 = UploadQueue.getInstance().popListener(this.mParmas.requestId);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("find listener by requestId, find is null = ");
                sb4.append(fileUploadListenerPopListener2 == null);
                Log.e("tlog-debug", sb4.toString());
                if (fileUploadListenerPopListener2 != null) {
                    if (fileUploadListenerPopListener2 instanceof OSSUploadListener) {
                        OSSUploadListener oSSUploadListener2 = (OSSUploadListener) fileUploadListenerPopListener2;
                        oSSUploadListener2.ossEndpoint = str5;
                        oSSUploadListener2.ossObjectKey = str4;
                    }
                    fileUploadListenerPopListener2.onSucessed(str7, str3);
                    if (fileUploadListenerPopListener2 instanceof TraceFileUploadListener) {
                        return;
                    }
                }
            }
            ApplyUploadCompleteRequestTask.executeSuccess(this.mParmas, this.uploadId, str7, str3, str2, str4, str5);
        }
        TLog.logi(TLogConstant.MODEL, TAG, " upload remote file success!");
        this.isForceUpload = false;
        TLogUtils.cleanDir(new File(TLogInitializer.getInstance().getFileDir() + File.separator + TLogConstant.RUBBISH_DIR));
    }

    public void uploadWithFilePath(String str, String str2, String str3, String str4, Map<String, String> map, FileUploadListener fileUploadListener) {
        if (str == null) {
            Log.e(TAG, "you need set file path");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "uploadWithFilePath you need set file path");
            return;
        }
        if (str2 == null) {
            Log.e(TAG, "you need set debugType");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "uploadWithFilePath you need set debugType");
            return;
        }
        if (str4 == null) {
            Log.e(TAG, "you need set bizCode");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "uploadWithFilePath you need set bizCode");
        } else if (str3 == null) {
            Log.e(TAG, "you need set bizType");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "uploadWithFilePath you need set bizType");
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            filePathUpload(arrayList, str2, str3, str4, map, fileUploadListener);
        }
    }

    @Deprecated
    public void uploadWithFilePrefix(String str, String str2, String str3, FileUploadListener fileUploadListener) {
    }

    public void uploadWithFilePrefix(String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener) {
        if (str2 == null) {
            Log.e(TAG, "you need set bizCode");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "uploadWithFilePrefix you need set bizCode");
        } else if (str != null) {
            preFixUpload(str, str2, map, fileUploadListener);
        } else {
            Log.e(TAG, "you need set bizType");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "uploadWithFilePrefix you need set bizType");
        }
    }

    @Deprecated
    public void uploadWithFilePrefix(String str, String str2) {
        if (str == null) {
            str = TLogInitializer.getInstance().getNameprefix();
        }
        List<String> filePath = TLogUtils.getFilePath(str, 0, TLogUtils.getDays(1));
        if (filePath != null && !filePath.isEmpty()) {
            uploadWithFilePath(filePath.get(0), str2);
            return;
        }
        Log.e(TAG, "uploadFile: ,");
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "pathList is null || pathList is Empty, " + this.uploadId + " isForceUpload:" + this.isForceUpload);
    }

    @Deprecated
    public void uploadWithFilePath(String str, String str2) {
        String str3;
        if (UCCore.EVENT_EXCEPTION.equalsIgnoreCase(str2) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", "1.0");
            jSONObject.put("appkey", TLogInitializer.getInstance().getAppkey());
            jSONObject.put("appVersion", TLogInitializer.getInstance().getAppVersion());
            jSONObject.put("command", (Object) 65524);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONArray.add(jSONObject2);
            jSONObject2.put("filePath", (Object) str);
            jSONObject2.put(ShareConstants.SHARE_BIZTYPE, (Object) str2);
            jSONObject2.put("type", (Object) "client");
            jSONObject2.put(AgooConstants.MESSAGE_EXT, (Object) new JSONObject());
            jSONObject.put("data", (Object) jSONArray);
            jSONObject.put(DictionaryKeys.V2_USER, TLogInitializer.getInstance().getUserNick());
            jSONObject.put("success", Boolean.TRUE);
            jSONObject.put("deviceId", TLogInitializer.getUTDID());
            String strEncrypt = SimpleCrypto.encrypt(jSONObject.toString(), TLogInitializer.getInstance().getSecurityKey());
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = this.mContext;
            messageInfo.content = strEncrypt;
            messageInfo.appKey = TLogInitializer.getInstance().getAppkey();
            messageInfo.ttid = TLogInitializer.getInstance().getTtid();
            messageInfo.deviceId = TLogInitializer.getUTDID();
            messageInfo.publicKeyDigest = TLogSecret.getInstance().getRsaMd5Value();
            MessageSender messageSender = TLogInitializer.getInstance().getMessageSender();
            if (messageSender != null) {
                MessageReponse messageReponseSendMsg = messageSender.sendMsg(messageInfo);
                if (messageReponseSendMsg != null && (str3 = messageReponseSendMsg.result) != null) {
                    CommandDataCenter.getInstance().onData(messageReponseSendMsg.serviceId, messageReponseSendMsg.userId, messageReponseSendMsg.dataId, str3.getBytes());
                    return;
                }
                Log.e(TAG, "send request message error,result is null ");
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "messageResponse == null || messageResponse.result == null, " + this.uploadId + " isForceUpload:" + this.isForceUpload);
                return;
            }
            Log.e(TAG, "send request message error,you neee impl message sender ");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, "sender == null, " + this.uploadId + " isForceUpload:" + this.isForceUpload);
        } catch (Exception e11) {
            Log.e(TAG, "send request message error ", e11);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, TAG, e11);
        }
    }
}
