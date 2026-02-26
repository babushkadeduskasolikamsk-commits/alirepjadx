package com.taobao.process.interaction.utils;

import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.taobao.process.interaction.IpcChannelManager;
import com.taobao.process.interaction.api.MonitorService;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.data.IpcMessage;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.process.interaction.ipc.uniform.IIpcChannel;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class IpcServerUtils {
    public static final String LOG_TAG = ":IpcServer";
    private static final Map<Long, List<WrapMsg>> pendingAppMsgs = new HashMap();

    public static class WrapMsg {
        private IMessageCallback mCallback;
        private Message mMessage;

        public WrapMsg(Message message, IMessageCallback iMessageCallback) {
            this.mMessage = message;
            this.mCallback = iMessageCallback;
        }

        public IMessageCallback getCallback() {
            return this.mCallback;
        }

        public Message getMsg() {
            return this.mMessage;
        }
    }

    private static void addPendingAppMsgs(long j11, Message message, IMessageCallback iMessageCallback) {
        Map<Long, List<WrapMsg>> map = pendingAppMsgs;
        synchronized (map) {
            try {
                List<WrapMsg> arrayList = map.get(Long.valueOf(j11));
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(Long.valueOf(j11), arrayList);
                }
                arrayList.add(new WrapMsg(message, iMessageCallback));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void flushMessages(long j11) {
        IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j11);
        Map<Long, List<WrapMsg>> map = pendingAppMsgs;
        synchronized (map) {
            try {
                List<WrapMsg> list = map.get(Long.valueOf(j11));
                PLogger.m46642d(LOG_TAG, "flushMessages: " + j11 + " msgSize: " + (list == null ? 0 : list.size()));
                if (list != null) {
                    for (WrapMsg wrapMsg : list) {
                        sendMsg(clientChannel, IpcMessageConstants.BIZ_APP, wrapMsg.getMsg(), wrapMsg.getCallback());
                    }
                }
                pendingAppMsgs.remove(Long.valueOf(j11));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void removeToken(long j11) {
        pendingAppMsgs.remove(Long.valueOf(j11));
    }

    private static void sendMsg(IIpcChannel iIpcChannel, String str, Message message) {
        sendMsg(iIpcChannel, str, message, null);
    }

    public static void sendMsgToAllClient(String str, int i11, Bundle bundle) {
        sendMsgToAllClient(str, i11, bundle, null);
    }

    public static void sendMsgToClient(int i11, String str, int i12, Bundle bundle) {
        sendMsgToClient(i11, str, i12, bundle, null);
    }

    private static void sendMsg(IIpcChannel iIpcChannel, String str, Message message, IMessageCallback iMessageCallback) {
        if (iIpcChannel == null) {
            return;
        }
        IpcMessage ipcMessage = new IpcMessage();
        ipcMessage.biz = str;
        ipcMessage.bizMsg = message;
        int parcelSizeInBytes = ProcessUtils.getParcelSizeInBytes(ipcMessage);
        Log.e(LOG_TAG, "sendMsgToClient start ipc call. message=[" + ipcMessage.biz + "], size:" + parcelSizeInBytes);
        PLogger.m46643e(LOG_TAG, "sendMsgToClient start ipc call. message=[" + ipcMessage.biz + "], size:" + parcelSizeInBytes);
        ((MonitorService) PRProxy.get(MonitorService.class)).monitorMessageStartCount(parcelSizeInBytes);
        try {
            iIpcChannel.sendMessage(ipcMessage);
            if (iMessageCallback != null) {
                iMessageCallback.onSuccess();
            }
        } catch (RemoteException e11) {
            PLogger.m46643e(LOG_TAG, "IpcMsgServer send error " + Log.getStackTraceString(e11));
            if (iMessageCallback != null) {
                iMessageCallback.onFail(e11.getMessage());
            }
        }
    }

    public static void sendMsgToAllClient(String str, int i11, Bundle bundle, IMessageCallback iMessageCallback) {
        if (i11 == 4) {
            PLogger.m46645w(LOG_TAG, "send SERVER_MSG_FORCE_FINISH with stack: " + Log.getStackTraceString(new Throwable("Just Print")));
        }
        Message message = new Message();
        message.what = i11;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong(IpcMessageConstants.EXTRA_START_TIME, SystemClock.elapsedRealtime());
        bundle.setClassLoader(IpcServerUtils.class.getClassLoader());
        message.setData(bundle);
        for (int i12 = 1; i12 <= 5; i12++) {
            long j11 = i12;
            IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j11);
            if (clientChannel == null) {
                PLogger.m46642d(LOG_TAG, "sendMsgToClient (pending) " + i11 + " token: " + i12);
                addPendingAppMsgs(j11, message, iMessageCallback);
            } else {
                PLogger.m46642d(LOG_TAG, "sendMsgToClient (direct) " + i11 + " token: " + i12);
                sendMsg(clientChannel, str, message, iMessageCallback);
            }
        }
    }

    public static void sendMsgToClient(int i11, String str, int i12, Bundle bundle, IMessageCallback iMessageCallback) {
        if (i12 == 4) {
            PLogger.m46645w(LOG_TAG, "send SERVER_MSG_FORCE_FINISH with stack: " + Log.getStackTraceString(new Throwable("Just Print")));
        }
        Message message = new Message();
        message.what = i12;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong(IpcMessageConstants.EXTRA_START_TIME, SystemClock.elapsedRealtime());
        bundle.setClassLoader(IpcServerUtils.class.getClassLoader());
        message.setData(bundle);
        long j11 = i11;
        IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j11);
        if (clientChannel == null) {
            PLogger.m46642d(LOG_TAG, "sendMsgToClient (pending) " + i12 + " token: " + i11);
            addPendingAppMsgs(j11, message, iMessageCallback);
            return;
        }
        PLogger.m46642d(LOG_TAG, "sendMsgToClient (direct) " + i12 + " token: " + i11);
        sendMsg(clientChannel, str, message, iMessageCallback);
    }
}
