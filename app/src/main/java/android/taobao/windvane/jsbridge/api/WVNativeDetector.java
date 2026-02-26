package android.taobao.windvane.jsbridge.api;

import android.app.Application;
import android.content.ContextWrapper;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.WVAPI;
import android.taobao.windvane.jsbridge.utils.DeviceInfo;
import android.taobao.windvane.jsbridge.utils.YearClass;
import com.taobao.accs.common.Constants;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import java.io.IOException;
import org.json.JSONException;
import p202f.C14319a;
import p235g0.AbstractC14671l;

/* loaded from: classes.dex */
public class WVNativeDetector extends WVApiPlugin {
    private void detectYearClass(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        int i11 = YearClass.get(this.mContext);
        if (i11 == -1) {
            wVCallBackContext.error();
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("deviceYear", Integer.toString(i11));
        wVCallBackContext.success(wVResult);
    }

    private void getCurrentUsage(String str, WVCallBackContext wVCallBackContext) throws JSONException, InterruptedException, IOException, NumberFormatException {
        WVResult wVResult = new WVResult();
        Application application = C14319a.f42267y;
        if (application == null) {
            wVCallBackContext.error();
            return;
        }
        float totalMemory = DeviceInfo.getTotalMemory(application) / 1048576;
        float freeMemorySize = totalMemory - (DeviceInfo.getFreeMemorySize(C14319a.f42267y) / 1048576);
        wVResult.addData("cpuUsage", Float.toString(DeviceInfo.getProcessCpuRate()));
        wVResult.addData("memoryUsage", Float.toString(freeMemorySize / totalMemory));
        wVResult.addData("totalMemory", Float.toString(totalMemory));
        wVResult.addData("usedMemory", Float.toString(freeMemorySize));
        wVCallBackContext.success(wVResult);
    }

    private void getPerformanceInfo(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            IAppPreferences appPreferences = ApmManager.getAppPreferences();
            appPreferences.getBoolean("isApm", false);
            int i11 = appPreferences.getInt("deviceScore", -1);
            int i12 = appPreferences.getInt("cpuScore", -1);
            int i13 = appPreferences.getInt("memScore", -1);
            wVResult.addData("deviceScore", Integer.valueOf(i11));
            wVResult.addData("cpuScore", Integer.valueOf(i12));
            wVResult.addData("memScore", Integer.valueOf(i13));
            wVCallBackContext.success(wVResult);
        } catch (Throwable th2) {
            wVResult.addData("errMsg", th2.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }

    private void isSimulator(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            boolean zIsSimulator = SecurityGuardManager.getInstance(new ContextWrapper(this.mContext)).getSimulatorDetectComp().isSimulator();
            AbstractC14671l.m51727i(WVAPI.PluginName.API_NATIVEDETECTOR, "Current phone is simulator: " + zIsSimulator);
            wVResult.addData("isSimulator", Boolean.valueOf(zIsSimulator));
            wVCallBackContext.success(wVResult);
        } catch (Throwable th2) {
            wVResult.addData("errMsg", th2.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException, InterruptedException, IOException, NumberFormatException {
        if ("getDeviceYear".equals(str)) {
            detectYearClass(str2, wVCallBackContext);
            return true;
        }
        if ("getCurrentUsage".equals(str)) {
            getCurrentUsage(str2, wVCallBackContext);
            return true;
        }
        if ("getModelInfo".equals(str)) {
            getModelInfo(wVCallBackContext, str2);
            return true;
        }
        if ("isSimulator".equals(str)) {
            isSimulator(str2, wVCallBackContext);
            return true;
        }
        if (!"getPerformanceInfo".equals(str)) {
            return false;
        }
        getPerformanceInfo(str2, wVCallBackContext);
        return true;
    }

    public void getModelInfo(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        wVResult.addData("model", Build.MODEL);
        wVResult.addData(Constants.KEY_BRAND, Build.BRAND);
        wVCallBackContext.success(wVResult);
    }
}
