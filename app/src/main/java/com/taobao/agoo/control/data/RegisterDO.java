package com.taobao.agoo.control.data;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.RomInfoCollecter;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.orange.OConstant;

/* loaded from: classes5.dex */
public class RegisterDO extends BaseDO {
    public static final String JSON_CMD_REGISTER = "register";
    private static final String TAG = "RegisterDO";
    public String appKey;
    public String appVersion;

    /* renamed from: c0 */
    public String f38537c0;

    /* renamed from: c1 */
    public String f38538c1;

    /* renamed from: c2 */
    public String f38539c2;

    /* renamed from: c3 */
    public String f38540c3;

    /* renamed from: c4 */
    public String f38541c4;

    /* renamed from: c5 */
    public String f38542c5;

    /* renamed from: c6 */
    public String f38543c6;
    public String notifyEnable;
    public String packageName;
    public String romInfo;
    public String sdkVersion = String.valueOf(Constants.SDK_VERSION_CODE);
    public String ttid;
    public String utdid;

    public static byte[] buildRegister(Context context, String str, String str2) {
        RegisterDO registerDO;
        try {
            String deviceId = UtilityImpl.getDeviceId(context);
            String packageName = context.getPackageName();
            String str3 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(deviceId) && !TextUtils.isEmpty(str3)) {
                registerDO = new RegisterDO();
                try {
                    registerDO.cmd = JSON_CMD_REGISTER;
                    registerDO.appKey = str;
                    registerDO.utdid = deviceId;
                    registerDO.appVersion = str3;
                    registerDO.ttid = str2;
                    registerDO.packageName = packageName;
                    registerDO.f38537c0 = Build.BRAND;
                    registerDO.f38538c1 = Build.MODEL;
                    registerDO.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(context);
                    registerDO.romInfo = RomInfoCollecter.getCollecter().collect();
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    registerDO.f38539c2 = telephonyManager != null ? telephonyManager.getDeviceId() : null;
                    registerDO.f38540c3 = telephonyManager != null ? telephonyManager.getSubscriberId() : null;
                    return registerDO.buildData();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        ALog.m46599w(TAG, "buildRegister", th.getMessage());
                        if (registerDO != null) {
                            return registerDO.buildData();
                        }
                        return null;
                    } finally {
                        if (registerDO != null) {
                            registerDO.buildData();
                        }
                    }
                }
            }
            ALog.m46595e(TAG, "buildRegister param null", "appKey", str, "utdid", deviceId, "appVersion", str3);
            return null;
        } catch (Throwable th3) {
            th = th3;
            registerDO = null;
        }
    }

    @Override // com.taobao.agoo.control.data.BaseDO
    public byte[] buildData() {
        try {
            String string = new JsonUtility.JsonObjectBuilder().put(BaseDO.JSON_CMD, this.cmd).put("appKey", this.appKey).put("utdid", this.utdid).put("appVersion", this.appVersion).put(Constants.KEY_SDK_VERSION, this.sdkVersion).put("ttid", this.ttid).put(Constants.KEY_PACKAGE_NAME, this.packageName).put("notifyEnable", this.notifyEnable).put("romInfo", this.romInfo).put("c0", this.f38537c0).put("c1", this.f38538c1).put("c2", this.f38539c2).put("c3", this.f38540c3).put("c4", this.f38541c4).put("c5", this.f38542c5).put("c6", this.f38543c6).build().toString();
            ALog.m46596i(TAG, "buildData", "data", string);
            return string.getBytes(OConstant.UTF_8);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "buildData", th2, new Object[0]);
            return null;
        }
    }
}
