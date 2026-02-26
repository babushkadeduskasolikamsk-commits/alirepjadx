package com.taobao.accs.base;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class AccsAbstractDataListener implements AccsDataListener {
    private static final String TAG = "AccsAbstractDataListener";

    private static Map<TaoBaseService.ExtHeaderType, String> getExtHeader(Map<Integer, String> map) {
        HashMap map2;
        HashMap map3 = null;
        if (map == null) {
            return null;
        }
        try {
            map2 = new HashMap();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            for (TaoBaseService.ExtHeaderType extHeaderType : TaoBaseService.ExtHeaderType.values()) {
                String str = map.get(Integer.valueOf(extHeaderType.ordinal()));
                if (!TextUtils.isEmpty(str)) {
                    map2.put(extHeaderType, str);
                }
            }
            return map2;
        } catch (Exception e12) {
            e = e12;
            map3 = map2;
            ALog.m46594e(TAG, "getExtHeader", e, new Object[0]);
            return map3;
        }
    }

    private static TaoBaseService.ExtraInfo getExtraInfo(Intent intent) {
        TaoBaseService.ExtraInfo extraInfo = new TaoBaseService.ExtraInfo();
        try {
            HashMap map = (HashMap) intent.getSerializableExtra(TaoBaseService.ExtraInfo.EXT_HEADER);
            Map<TaoBaseService.ExtHeaderType, String> extHeader = getExtHeader(map);
            String stringExtra = intent.getStringExtra(Constants.KEY_PACKAGE_NAME);
            String stringExtra2 = intent.getStringExtra(Constants.KEY_HOST);
            extraInfo.connType = intent.getIntExtra(Constants.KEY_CONN_TYPE, 0);
            extraInfo.extHeader = extHeader;
            extraInfo.oriExtHeader = map;
            extraInfo.fromPackage = stringExtra;
            extraInfo.fromHost = stringExtra2;
            return extraInfo;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getExtraInfo", th2, new Object[0]);
            return extraInfo;
        }
    }

    public static int onReceiveData(Context context, Intent intent, AccsDataListener accsDataListener) {
        String stringExtra;
        String stringExtra2;
        int i11;
        Intent intent2 = intent;
        if (accsDataListener == null || context == null) {
            ALog.m46595e(TAG, "onReceiveData listener or context null", new Object[0]);
            return 2;
        }
        if (intent2 == null) {
            return 2;
        }
        String stringExtra3 = "";
        try {
            int intExtra = intent2.getIntExtra("command", -1);
            i11 = 2;
            try {
                int intExtra2 = intent2.getIntExtra("errorCode", 0);
                stringExtra = intent2.getStringExtra("userInfo");
                stringExtra2 = intent2.getStringExtra(Constants.KEY_DATA_ID);
                stringExtra3 = intent2.getStringExtra("serviceId");
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m46596i(TAG, "onReceiveData", Constants.KEY_DATA_ID, stringExtra2, "serviceId", stringExtra3, "command", Integer.valueOf(intExtra), "className", accsDataListener.getClass().getName());
                }
                try {
                    if (intExtra <= 0) {
                        ALog.m46599w(TAG, "onReceiveData command not handled", new Object[0]);
                        return 2;
                    }
                    UTMini.getInstance().commitEvent(66001, "MsgToBuss5", "commandId=" + intExtra, "serviceId=" + stringExtra3 + " dataId=" + stringExtra2, Integer.valueOf(Constants.SDK_VERSION_CODE));
                    String str = "3commandId=" + intExtra + "serviceId=" + stringExtra3;
                    stringExtra = "1";
                    stringExtra2 = BaseMonitor.ALARM_POINT_REQ_ERROR;
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, str, 0.0d);
                    if (intExtra == 5) {
                        accsDataListener.onBind(stringExtra3, intExtra2, getExtraInfo(intent2));
                        return 2;
                    }
                    if (intExtra == 6) {
                        accsDataListener.onUnbind(stringExtra3, intExtra2, getExtraInfo(intent2));
                        return 2;
                    }
                    try {
                        if (intExtra == 100) {
                            String stringExtra4 = intent2.getStringExtra(Constants.KEY_DATA_ID);
                            if (!TextUtils.equals(Constants.SEND_TYPE_RES, intent2.getStringExtra(Constants.KEY_SEND_TYPE))) {
                                accsDataListener.onSendData(stringExtra3, stringExtra4, intExtra2, getExtraInfo(intent2));
                                return 2;
                            }
                            byte[] byteArrayExtra = intent2.getByteArrayExtra("data");
                            TaoBaseService.ExtraInfo extraInfo = getExtraInfo(intent2);
                            String str2 = stringExtra3;
                            accsDataListener.onResponse(str2, stringExtra4, intExtra2, byteArrayExtra, extraInfo);
                            intent2 = str2;
                        } else {
                            if (intExtra != 101) {
                                if (intExtra != 103) {
                                    if (intExtra != 104) {
                                        ALog.m46599w(TAG, "onReceiveData command not handled", new Object[0]);
                                        return 2;
                                    }
                                    boolean booleanExtra = intent2.getBooleanExtra(Constants.KEY_ANTI_BRUSH_RET, false);
                                    ALog.m46595e(TAG, "onReceiveData anti brush result:" + booleanExtra, new Object[0]);
                                    accsDataListener.onAntiBrush(booleanExtra, null);
                                    return 2;
                                }
                                boolean booleanExtra2 = intent2.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                                String stringExtra5 = intent2.getStringExtra(Constants.KEY_HOST);
                                String stringExtra6 = intent2.getStringExtra(Constants.KEY_ERROR_DETAIL);
                                boolean booleanExtra3 = intent2.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                                boolean booleanExtra4 = intent2.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                                if (TextUtils.isEmpty(stringExtra5)) {
                                    return 2;
                                }
                                if (booleanExtra2) {
                                    accsDataListener.onConnected(new TaoBaseService.ConnectInfo(stringExtra5, booleanExtra3, booleanExtra4));
                                    return 2;
                                }
                                accsDataListener.onDisconnected(new TaoBaseService.ConnectInfo(stringExtra5, booleanExtra3, booleanExtra4, intExtra2, stringExtra6));
                                return 2;
                            }
                            byte[] byteArrayExtra2 = intent2.getByteArrayExtra("data");
                            boolean booleanExtra5 = intent2.getBooleanExtra(Constants.KEY_NEED_BUSINESS_ACK, false);
                            if (byteArrayExtra2 == null) {
                                ALog.m46595e(TAG, "onReceiveData COMMAND_RECEIVE_DATA msg null", new Object[0]);
                                AppMonitorAdapter.commitAlarmFail("accs", stringExtra2, stringExtra3, stringExtra, "COMMAND_RECEIVE_DATA msg null");
                                return 2;
                            }
                            String stringExtra7 = intent2.getStringExtra(Constants.KEY_DATA_ID);
                            if (ALog.isPrintLog(ALog.Level.D)) {
                                ALog.m46593d(TAG, "onReceiveData COMMAND_RECEIVE_DATA onData dataId:" + stringExtra7 + " serviceId:" + stringExtra3, new Object[0]);
                            }
                            TaoBaseService.ExtraInfo extraInfo2 = getExtraInfo(intent2);
                            if (booleanExtra5) {
                                ALog.m46596i(TAG, "onReceiveData try to send biz ack dataId " + stringExtra7, new Object[0]);
                                sendBusinessAck(context, intent2, stringExtra7, extraInfo2.oriExtHeader);
                            }
                            String str3 = stringExtra3;
                            accsDataListener.onData(str3, stringExtra, stringExtra7, byteArrayExtra2, extraInfo2);
                            intent2 = str3;
                        }
                        return 2;
                    } catch (Exception e11) {
                        e = e11;
                        stringExtra3 = intent2;
                        AppMonitorAdapter.commitAlarmFail("accs", stringExtra2, stringExtra3, stringExtra, "callback error" + e.toString());
                        ALog.m46594e(TAG, "onReceiveData", e, new Object[0]);
                        return i11;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Exception e13) {
                e = e13;
                stringExtra = "1";
                stringExtra2 = BaseMonitor.ALARM_POINT_REQ_ERROR;
            }
        } catch (Exception e14) {
            e = e14;
            stringExtra = "1";
            stringExtra2 = BaseMonitor.ALARM_POINT_REQ_ERROR;
            i11 = 2;
        }
    }

    private static void sendBusinessAck(Context context, Intent intent, String str, Map<Integer, String> map) {
        try {
            ALog.m46596i(TAG, "sendBusinessAck", Constants.KEY_DATA_ID, str);
            if (intent != null) {
                String stringExtra = intent.getStringExtra(Constants.KEY_HOST);
                String stringExtra2 = intent.getStringExtra("source");
                String stringExtra3 = intent.getStringExtra("target");
                String stringExtra4 = intent.getStringExtra("appKey");
                String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                short shortExtra = intent.getShortExtra(Constants.KEY_FLAGS, (short) 0);
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, stringExtra4, stringExtra5);
                if (accsInstance == null) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, "no acsmgr", 0.0d);
                } else {
                    accsInstance.sendBusinessAck(stringExtra3, stringExtra2, str, shortExtra, stringExtra, map);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_SUCC, "", 0.0d);
                }
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "sendBusinessAck", th2, new Object[0]);
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, th2.toString(), 0.0d);
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onAntiBrush(boolean z11, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
    }
}
