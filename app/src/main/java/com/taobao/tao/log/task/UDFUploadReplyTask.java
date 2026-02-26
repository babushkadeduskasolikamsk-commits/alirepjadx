package com.taobao.tao.log.task;

import android.util.Log;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.UserDefineUploadReply;
import com.taobao.android.tlog.protocol.model.reply.base.LogReplyBaseInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* loaded from: classes5.dex */
public class UDFUploadReplyTask {
    private static String TAG = "TLOG.UDFUploadReplyTask";

    public static void executeFailure(CommandInfo commandInfo, String str, String str2) {
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, str + StringUtils.PROCESS_POSTFIX_DELIMITER + str2);
        UserDefineUploadReply userDefineUploadReply = new UserDefineUploadReply();
        String appkey = TLogInitializer.getInstance().getAppkey();
        String utdid = TLogInitializer.getUTDID();
        LogReplyBaseInfo logReplyBaseInfo = new LogReplyBaseInfo();
        logReplyBaseInfo.appKey = appkey;
        logReplyBaseInfo.appId = TLogInitializer.getInstance().getAppId();
        logReplyBaseInfo.utdid = utdid;
        logReplyBaseInfo.replyOpCode = "RDWP_USER_DEFINED_UPLOAD_REPLY";
        logReplyBaseInfo.replyCode = str;
        logReplyBaseInfo.replyMsg = str2;
        try {
            String strBuild = userDefineUploadReply.build(commandInfo, logReplyBaseInfo);
            if (strBuild != null) {
                RequestResult requestResult = new RequestResult();
                requestResult.content = strBuild;
                SendMessage.send(TLogInitializer.getInstance().getContext(), requestResult);
            }
        } catch (Exception e11) {
            Log.e(TAG, "user define log upload reply error", e11);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, e11);
        }
    }

    public static void executeSuccess(CommandInfo commandInfo) {
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, TAG, "消息处理：服务端要求上传用户自定义文件回复");
        UserDefineUploadReply userDefineUploadReply = new UserDefineUploadReply();
        String appkey = TLogInitializer.getInstance().getAppkey();
        String utdid = TLogInitializer.getUTDID();
        LogReplyBaseInfo logReplyBaseInfo = new LogReplyBaseInfo();
        logReplyBaseInfo.appKey = appkey;
        logReplyBaseInfo.appId = TLogInitializer.getInstance().getAppId();
        logReplyBaseInfo.utdid = utdid;
        logReplyBaseInfo.replyOpCode = "RDWP_USER_DEFINED_UPLOAD_REPLY";
        logReplyBaseInfo.replyCode = "200";
        logReplyBaseInfo.replyMsg = "";
        try {
            String strBuild = userDefineUploadReply.build(commandInfo, logReplyBaseInfo);
            if (strBuild != null) {
                RequestResult requestResult = new RequestResult();
                requestResult.content = strBuild;
                SendMessage.send(TLogInitializer.getInstance().getContext(), requestResult);
            }
        } catch (Exception e11) {
            Log.e(TAG, "user define log upload reply error", e11);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, e11);
        }
    }
}
