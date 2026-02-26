package com.taobao.tao.log;

import android.util.Log;
import com.taobao.android.tlog.protocol.TLogReply;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.task.CommandManager;

/* loaded from: classes5.dex */
public class CommandDataCenter {
    private static final String TAG = "TLOG.CommandDataCenter";

    public static class CreateInstance {
        private static CommandDataCenter instance = new CommandDataCenter();

        private CreateInstance() {
        }
    }

    public static synchronized CommandDataCenter getInstance() {
        return CreateInstance.instance;
    }

    public void onData(String str, String str2, String str3, byte[] bArr) {
        String content;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE_COUNT, "RECEIVE MESSAGE COUNT", "成功接收到消息，还未开始处理");
        if (bArr == null) {
            Log.e(TAG, "msg is null");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_REVEIVE, "NULL MESSAGE", "接收到的服务端消息为空");
            return;
        }
        try {
            content = TLogReply.getInstance().parseContent(str, str2, str3, bArr);
        } catch (Exception e11) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_REVEIVE, "PARSE MESSAGE ERROR", e11);
            content = null;
        }
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE, "RECEIVE MESSAGE", "成功接收到消息");
        CommandManager.getInstance().dealCommandData(bArr, content, str2, str);
    }

    private CommandDataCenter() {
    }
}
