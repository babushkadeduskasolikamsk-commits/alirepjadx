package com.taobao.tao.log.task;

import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.HeapDumpReply;
import com.taobao.android.tlog.protocol.model.reply.base.LogReplyBaseInfo;
import com.taobao.android.tlog.protocol.model.reply.base.PerformanceInfo;
import com.taobao.android.tlog.protocol.model.reply.base.RemoteFileInfo;
import com.taobao.android.tlog.protocol.model.reply.base.StorageInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.godeye.core.GodEyeReponse;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.UploadQueue;
import com.taobao.tao.log.upload.UploaderInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class HeapDumpReplyTask implements GodEyeReponse {
    private String TAG = "TLOG.MethodTraceReplyTask";

    public class HeapDumpThread extends Thread {
        private String filePath;
        private FileUploadListener fileUploadListener;
        private String uploadId;

        public HeapDumpThread(String str, String str2, String str3, FileUploadListener fileUploadListener) {
            super(str);
            this.uploadId = str2;
            this.filePath = str3;
            this.fileUploadListener = fileUploadListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.filePath);
                if (this.uploadId != null) {
                    UploadQueue.getInstance().pushListener(this.uploadId, this.fileUploadListener);
                    ApplyTokenRequestTask.execute(this.uploadId, arrayList, "application/x-perf-heapdump");
                } else {
                    Log.e(HeapDumpReplyTask.this.TAG, "upload id is null ");
                    TLog.loge(TLogConstant.MODEL, HeapDumpReplyTask.this.TAG, "heap dump upload id is null");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, HeapDumpReplyTask.this.TAG, e11);
            }
        }
    }

    public void execute(String str, String str2, JSONObject jSONObject, String str3, String str4, String str5) {
        String string;
        String string2;
        JSONObject jSONObject2;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, this.TAG, "消息处理：堆栈dump回复消息");
        if (jSONObject != null) {
            string = jSONObject.getString("fileName");
            string2 = jSONObject.getString("tfsPath");
        } else {
            string = null;
            string2 = null;
        }
        LogReplyBaseInfo logReplyBaseInfo = new LogReplyBaseInfo();
        logReplyBaseInfo.replyOpCode = "RDWP_HEAP_DUMP_REPLY";
        logReplyBaseInfo.replyCode = str4;
        logReplyBaseInfo.replyMsg = str5;
        logReplyBaseInfo.utdid = TLogInitializer.getUTDID();
        logReplyBaseInfo.appKey = TLogInitializer.getInstance().getAppkey();
        logReplyBaseInfo.appId = TLogInitializer.getInstance().getAppId();
        UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
        StorageInfo storageInfo = new StorageInfo();
        if (string != null) {
            storageInfo.put("fileName", string);
        }
        if (string2 != null) {
            storageInfo.put("tfsPath", "http://" + string2);
        }
        storageInfo.put(DictionaryKeys.V2_USER, TLogInitializer.getInstance().getUserNick());
        HeapDumpReply heapDumpReply = new HeapDumpReply();
        UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
        heapDumpReply.tokenType = uploadInfo.type;
        if (uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
            uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
        }
        heapDumpReply.tokenInfo = uploadTokenInfo;
        RemoteFileInfo[] remoteFileInfoArr = new RemoteFileInfo[1];
        RemoteFileInfo remoteFileInfo = new RemoteFileInfo();
        if (string != null && string.length() > 0) {
            File file = new File(string);
            if (file.exists()) {
                remoteFileInfo.absolutePath = file.getAbsolutePath();
                remoteFileInfo.contentLength = Long.valueOf(file.length());
                remoteFileInfo.fileName = file.getName();
                remoteFileInfo.contentEncoding = "gzip";
                remoteFileInfo.contentType = "application/x-perf-heapdump";
            }
        }
        remoteFileInfoArr[0] = remoteFileInfo;
        remoteFileInfo.storageType = uploadInfo.type;
        remoteFileInfo.storageInfo = storageInfo;
        heapDumpReply.uploadId = str2;
        heapDumpReply.remoteFileInfos = remoteFileInfoArr;
        if (jSONObject != null && jSONObject.containsKey("appBuild")) {
            String string3 = jSONObject.getString("appBuild");
            if (heapDumpReply.extraInfo == null) {
                heapDumpReply.extraInfo = new HashMap();
            }
            heapDumpReply.extraInfo.put("appBuild", string3);
        }
        if (jSONObject != null && jSONObject.containsKey("statData") && (jSONObject2 = jSONObject.getJSONObject("statData")) != null) {
            if (heapDumpReply.performanceInfo == null) {
                heapDumpReply.performanceInfo = new PerformanceInfo();
            }
            heapDumpReply.performanceInfo.put("statData", jSONObject2.toJSONString());
        }
        try {
            String strBuild = heapDumpReply.build(str, logReplyBaseInfo);
            if (strBuild != null) {
                RequestResult requestResult = new RequestResult();
                requestResult.content = strBuild;
                SendMessage.send(TLogInitializer.getInstance().getContext(), requestResult);
            }
        } catch (Exception e11) {
            Log.e(this.TAG, "heap dump reply error", e11);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, e11);
        }
    }

    @Override // com.taobao.tao.log.godeye.core.GodEyeReponse
    public void sendFile(String str, String str2, FileUploadListener fileUploadListener) {
        new HeapDumpThread("heap dump", str, str2, fileUploadListener).start();
    }
}
