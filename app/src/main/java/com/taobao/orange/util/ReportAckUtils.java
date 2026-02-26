package com.taobao.orange.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.alibaba.fastjson.JSON;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.model.ConfigAckDO;
import com.taobao.orange.model.IndexAckDO;
import com.taobao.orange.sync.BaseAuthRequest;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p009a5.AbstractC0115a;

/* loaded from: classes5.dex */
public class ReportAckUtils {
    static final int MSG_REPORT_CONFIGACKS = 1;
    static final int MSG_WAIT_CONFIGACKS = 0;
    static final String TAG = "ReportAck";
    private static Handler handler = new ConfigHandler(Looper.getMainLooper());
    static final Set<ConfigAckDO> mConfigAckDOSet = new HashSet();

    public static class ConfigHandler extends Handler {
        public ConfigHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 0) {
                if (OLog.isPrintLog(1)) {
                    OLog.m46630d(ReportAckUtils.TAG, "wait config acks", new Object[0]);
                }
                sendEmptyMessageDelayed(1, 30000L);
            } else {
                if (i11 != 1) {
                    return;
                }
                Set<ConfigAckDO> set = ReportAckUtils.mConfigAckDOSet;
                synchronized (set) {
                    try {
                        if (OLog.isPrintLog(1)) {
                            OLog.m46630d(ReportAckUtils.TAG, "report config acks", "size", Integer.valueOf(set.size()));
                        }
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(set);
                        ReportAckUtils.reportConfigAcks(hashSet);
                        set.clear();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public static void reportConfigAck(ConfigAckDO configAckDO) {
        AbstractC0115a.m388b().mo392c(configAckDO);
        if (!GlobalOrange.reportUpdateAck || configAckDO == null) {
            return;
        }
        Set<ConfigAckDO> set = mConfigAckDOSet;
        synchronized (set) {
            try {
                if (set.size() == 0) {
                    handler.sendEmptyMessage(0);
                }
                set.add(configAckDO);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void reportConfigAcks(final Set<ConfigAckDO> set) {
        if (!GlobalOrange.reportUpdateAck || set.size() == 0) {
            return;
        }
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.util.ReportAckUtils.1
            @Override // java.lang.Runnable
            public void run() {
                if (GlobalOrange.reportUpdateAck) {
                    new BaseAuthRequest(null, true, OConstant.REQTYPE_ACK_CONFIG_UPDATE) { // from class: com.taobao.orange.util.ReportAckUtils.1.1
                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public Map<String, String> getReqParams() {
                            return null;
                        }

                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public String getReqPostBody() {
                            return JSON.toJSONString(set);
                        }

                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public Object parseResContent(String str) {
                            return null;
                        }
                    }.syncRequest();
                }
            }
        }, GlobalOrange.randomDelayAckInterval);
    }

    public static void reportIndexAck(final IndexAckDO indexAckDO) {
        AbstractC0115a.m388b().mo392c(indexAckDO);
        if (GlobalOrange.reportUpdateAck) {
            if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "report index ack", indexAckDO);
            }
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.util.ReportAckUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    if (GlobalOrange.reportUpdateAck) {
                        new BaseAuthRequest(null, true, OConstant.REQTYPE_ACK_INDEX_UPDATE) { // from class: com.taobao.orange.util.ReportAckUtils.2.1
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Map<String, String> getReqParams() {
                                return null;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String getReqPostBody() {
                                return JSON.toJSONString(indexAckDO);
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Object parseResContent(String str) {
                                return null;
                            }
                        }.syncRequest();
                    }
                }
            }, GlobalOrange.randomDelayAckInterval);
        }
    }
}
