package com.adjust.sdk.oaid;

import android.content.Context;
import android.os.Build;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.PackageBuilder;
import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* loaded from: classes.dex */
public class Util {
    public static synchronized Map<String, String> getOaidParameters(Context context, ILogger iLogger) {
        if (!AdjustOaid.isOaidToBeRead) {
            return null;
        }
        if (isManufacturerHuawei(iLogger)) {
            Map<String, String> oaidParametersUsingHms = getOaidParametersUsingHms(context, iLogger);
            if (oaidParametersUsingHms != null) {
                return oaidParametersUsingHms;
            }
            return getOaidParametersUsingMsa(context, iLogger);
        }
        Map<String, String> oaidParametersUsingMsa = getOaidParametersUsingMsa(context, iLogger);
        if (oaidParametersUsingMsa != null) {
            return oaidParametersUsingMsa;
        }
        return getOaidParametersUsingHms(context, iLogger);
    }

    private static Map<String, String> getOaidParametersUsingHms(Context context, ILogger iLogger) {
        for (int i11 = 1; i11 <= 2; i11++) {
            OaidInfo oaidInfo = HmsSdkClient.getOaidInfo(context, iLogger, i11 * SecExceptionCode.SEC_ERROR_ORANGE);
            if (oaidInfo != null && oaidInfo.getOaid() != null) {
                HashMap map = new HashMap();
                PackageBuilder.addString(map, CommonUrlParts.HUAWEI_OAID, oaidInfo.getOaid());
                PackageBuilder.addBoolean(map, "oaid_tracking_enabled", Boolean.valueOf(oaidInfo.isTrackingEnabled()));
                PackageBuilder.addString(map, "oaid_src", "hms");
                PackageBuilder.addLong(map, "oaid_attempt", i11);
                return map;
            }
        }
        iLogger.debug("Fail to read the OAID using HMS", new Object[0]);
        return null;
    }

    private static Map<String, String> getOaidParametersUsingMsa(Context context, ILogger iLogger) {
        if (!AdjustOaid.isMsaSdkAvailable) {
            return null;
        }
        for (int i11 = 1; i11 <= 2; i11++) {
            OaidInfo oaidInfo = MsaSdkClient.getOaidInfo(context, iLogger, i11 * SecExceptionCode.SEC_ERROR_ORANGE);
            if (oaidInfo != null && oaidInfo.getOaid() != null) {
                HashMap map = new HashMap();
                PackageBuilder.addString(map, CommonUrlParts.HUAWEI_OAID, oaidInfo.getOaid());
                PackageBuilder.addBoolean(map, "oaid_tracking_enabled", Boolean.valueOf(oaidInfo.isTrackingEnabled()));
                PackageBuilder.addString(map, "oaid_src", "msa");
                PackageBuilder.addLong(map, "oaid_attempt", i11);
                return map;
            }
        }
        iLogger.debug("Fail to read the OAID using MSA", new Object[0]);
        return null;
    }

    private static boolean isManufacturerHuawei(ILogger iLogger) {
        try {
            String str = Build.MANUFACTURER;
            if (str != null) {
                if (str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                    return true;
                }
            }
        } catch (Exception unused) {
            iLogger.debug("Manufacturer not available", new Object[0]);
        }
        return false;
    }

    public static String readCertFromAssetFile(Context context, ILogger iLogger) throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(context.getPackageName() + ".cert.pem")));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb2.toString();
                }
                sb2.append(line);
                sb2.append('\n');
            }
        } catch (Exception e11) {
            iLogger.error("readCertFromAssetFile Error reading asset file: " + e11.getMessage(), new Object[0]);
            return "";
        }
    }
}
