package com.taobao.accs.utl;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.p118ta.utdid2.device.UTDevice;
import com.p129ut.mini.IUTApplication;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTHitBuilders;
import com.p129ut.mini.core.sign.IUTRequestAuthentication;
import com.p129ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.p129ut.mini.crashhandler.IUTCrashCaughtListner;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.Map;

/* loaded from: classes.dex */
public final class UTMini implements InterfaceC12814UT {
    public static final int EVENTID_AGOO = 19999;
    public static final String PAGE_AGOO = "Page_Push";
    private static final String TAG = "UTMini";
    private static UTMini instance = new UTMini();

    private String _convertStringAToKVSString(String... strArr) {
        if (strArr != null && strArr.length == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr != null && strArr.length > 0) {
            boolean z11 = false;
            for (int i11 = 0; i11 < strArr.length; i11++) {
                if (!TextUtils.isEmpty(strArr[i11])) {
                    if (z11) {
                        stringBuffer.append(",");
                    }
                    stringBuffer.append(strArr[i11]);
                    z11 = true;
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String convertObjectToString(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return ((String) obj).toString();
        }
        if (obj instanceof Integer) {
            return "" + ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return "" + ((Long) obj).longValue();
        }
        if (obj instanceof Double) {
            return "" + ((Double) obj).doubleValue();
        }
        if (obj instanceof Float) {
            return "" + ((Float) obj).floatValue();
        }
        if (obj instanceof Short) {
            return "" + ((int) ((Short) obj).shortValue());
        }
        if (!(obj instanceof Byte)) {
            return obj instanceof Boolean ? ((Boolean) obj).toString() : obj instanceof Character ? ((Character) obj).toString() : obj.toString();
        }
        return "" + ((int) ((Byte) obj).byteValue());
    }

    public static String getCommitInfo(int i11, String str, String str2, String str3, Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("eventId=");
        sb2.append(i11);
        sb2.append(";arg1=");
        sb2.append(str);
        sb2.append(";arg2=");
        sb2.append(str2);
        sb2.append(";arg3=");
        sb2.append(str3);
        if (map != null) {
            sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
            sb2.append("args=");
            sb2.append(map.toString());
        }
        return sb2.toString();
    }

    public static UTMini getInstance() {
        return instance;
    }

    private static String[] mapToArray(Map<String, String> map) {
        int i11 = 0;
        if (map == null || map.isEmpty()) {
            return new String[0];
        }
        String[] strArr = new String[map.size()];
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key == null) {
                strArr[i11] = "";
            } else {
                strArr[i11] = key + "=" + value;
            }
            i11++;
        }
        return strArr;
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final void commitEvent(int i11, String str, Object obj) {
        try {
            UTAnalytics.getInstance().getTracker("accs").send(new UTOriginalCustomHitBuilder(str, i11, convertObjectToString(obj), null, null, null).build());
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final String getUtdId(Context context) {
        try {
            return UTDevice.getUtdid(context);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final void onCaughException(Throwable th2) {
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final void start(Application application, final String str, String str2, final String str3) {
        try {
            UTAnalytics.getInstance().setAppApplicationInstance(application, new IUTApplication() { // from class: com.taobao.accs.utl.UTMini.1
                @Override // com.p129ut.mini.IUTApplication
                public String getUTAppVersion() {
                    return null;
                }

                @Override // com.p129ut.mini.IUTApplication
                public String getUTChannel() {
                    return str3;
                }

                @Override // com.p129ut.mini.IUTApplication
                public IUTCrashCaughtListner getUTCrashCraughtListener() {
                    return null;
                }

                @Override // com.p129ut.mini.IUTApplication
                public IUTRequestAuthentication getUTRequestAuthInstance() {
                    return new UTSecuritySDKRequestAuthentication(str);
                }

                @Override // com.p129ut.mini.IUTApplication
                public boolean isAliyunOsSystem() {
                    return false;
                }

                @Override // com.p129ut.mini.IUTApplication
                public boolean isUTCrashHandlerDisable() {
                    return false;
                }

                @Override // com.p129ut.mini.IUTApplication
                public boolean isUTLogEnable() {
                    return false;
                }
            });
            ALog.m46593d(TAG, "start success", new Object[0]);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "start fail ", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final void stop(Context context) {
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final void commitEvent(int i11, String str, Object obj, Object obj2) {
        try {
            UTAnalytics.getInstance().getTracker("accs").send(new UTOriginalCustomHitBuilder(str, i11, convertObjectToString(obj), convertObjectToString(obj2), null, null).build());
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final void commitEvent(int i11, String str, Object obj, Object obj2, Object obj3) {
        try {
            UTAnalytics.getInstance().getTracker("accs").send(new UTOriginalCustomHitBuilder(str, i11, convertObjectToString(obj), convertObjectToString(obj2), convertObjectToString(obj3), null).build());
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.accs.utl.InterfaceC12814UT
    public final void commitEvent(int i11, String str, Object obj, Object obj2, Object obj3, String... strArr) {
        try {
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(str, i11, convertObjectToString(obj), convertObjectToString(obj2), convertObjectToString(obj3), null);
            uTOriginalCustomHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARGS, _convertStringAToKVSString(strArr));
            UTAnalytics.getInstance().getTracker("accs").send(uTOriginalCustomHitBuilder.build());
        } catch (Throwable unused) {
        }
    }

    public final void commitEvent(int i11, String str, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        try {
            commitEvent(i11, str, obj, obj2, obj3, mapToArray(map));
        } catch (Throwable unused) {
        }
    }

    public static String getCommitInfo(int i11, String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("eventId=");
        sb2.append(i11);
        sb2.append(";arg1=");
        sb2.append(str);
        sb2.append(";arg2=");
        sb2.append(str2);
        sb2.append(";arg3=");
        sb2.append(str3);
        if (str4 != null) {
            sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
            sb2.append("args=");
            sb2.append(str4);
        }
        return sb2.toString();
    }
}
