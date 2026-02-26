package com.taobao.tao.log.task;

import android.util.Log;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.request.LogUploadRequest;
import com.taobao.android.tlog.protocol.model.request.base.LogFeature;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.monitor.TLogStage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class LogUploadRequestTask implements ICommandTask {
    private String TAG = "TLOG.LogUploadRequestTask";

    private List<String> findFile(LogFeature[] logFeatureArr) {
        ArrayList arrayList = new ArrayList();
        if (logFeatureArr == null) {
            Log.e(this.TAG, "log features is null ");
            return null;
        }
        for (LogFeature logFeature : logFeatureArr) {
            String nameprefix = logFeature.appenderName;
            if (nameprefix == null) {
                nameprefix = TLogInitializer.getInstance().getNameprefix();
            }
            String str = logFeature.suffix;
            Integer num = logFeature.maxHistory;
            List<String> filePath = (str == null || str.length() <= 0) ? null : TLogUtils.getFilePath(str, 0);
            List<String> filePath2 = (nameprefix == null || nameprefix.length() <= 0) ? null : TLogUtils.getFilePath(nameprefix, 0, TLogUtils.getDays(num));
            if (filePath != null) {
                for (String str2 : filePath) {
                    if (!arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            }
            if (filePath2 != null) {
                for (String str3 : filePath2) {
                    if (!arrayList.contains(str3)) {
                        arrayList.add(str3);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, this.TAG, "消息处理：服务端请求上传文件");
        TLogNative.appenderFlushData(false);
        try {
            LogUploadRequest logUploadRequest = new LogUploadRequest();
            logUploadRequest.parse(commandInfo.data, commandInfo);
            String str = logUploadRequest.uploadId;
            LogFeature[] logFeatureArr = logUploadRequest.logFeatures;
            Boolean bool = logUploadRequest.allowNotWifi;
            if (bool != null && !bool.booleanValue() && !TLogUtils.checkNetworkIsWifi(TLogInitializer.getInstance().getContext())) {
                LogUploadReplyTask.executeFailure(commandInfo, str, null, "1", "405", "NotWifi", null);
                return this;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, this.TAG, "消息处理：服务端请求上传文件,是否允许非wifi上传：" + bool);
            List<String> listFindFile = findFile(logFeatureArr);
            if (listFindFile == null || listFindFile.size() <= 0) {
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "files == null || files.size() <= 0");
                return null;
            }
            ApplyTokenRequestTask.execute(str, listFindFile, "application/x-tlog");
            return null;
        } catch (Exception e11) {
            Log.e(this.TAG, "execute error", e11);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, e11);
            return null;
        }
    }
}
