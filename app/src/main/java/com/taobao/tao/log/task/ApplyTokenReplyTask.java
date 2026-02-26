package com.taobao.tao.log.task;

import android.util.Log;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.ApplyTokenReply;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;

/* loaded from: classes5.dex */
public class ApplyTokenReplyTask implements ICommandTask {
    private String TAG = "TLOG.ApplyTokenReplyTask";

    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        try {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, this.TAG, "消息处理：申请token回复消息");
            ApplyTokenReply applyTokenReply = new ApplyTokenReply();
            applyTokenReply.parse(commandInfo.data, commandInfo);
            String str = applyTokenReply.uploadId;
            UploadTokenInfo[] uploadTokenInfoArr = applyTokenReply.tokenInfos;
            Log.e("tlog-debug", "ApplyTokenReplyTask execute uploadId = " + str);
            if (uploadTokenInfoArr == null || uploadTokenInfoArr.length <= 0) {
                return this;
            }
            UploadFileTask.taskExecute(commandInfo, str, applyTokenReply.tokenType, applyTokenReply.tokenInfos);
            return this;
        } catch (Exception e11) {
            Log.e(this.TAG, "execute error", e11);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, e11);
            return this;
        }
    }
}
