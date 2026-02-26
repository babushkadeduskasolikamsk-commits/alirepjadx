package org.android.agoo.common;

import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes6.dex */
public class RomUtil {
    private static final String RUNTIME_HUAWEI = "ro.build.version.emui";
    private static final String RUNTIME_MEIZU = "ro.build.display.id";
    private static final String RUNTIME_MIUI_NAME = "ro.miui.ui.version.name";
    private static final String RUNTIME_OPPO = "ro.build.version.opporom";
    private static final String RUNTIME_VIVO = "ro.vivo.os.build.display.id";
    private static final String TAG = "RomUtil";

    public static String[] getRomInfo() throws Throwable {
        String[] strArrSplit = new String[2];
        String romProperty = getRomProperty(RUNTIME_MIUI_NAME);
        if (TextUtils.isEmpty(romProperty)) {
            String romProperty2 = getRomProperty(RUNTIME_HUAWEI);
            if (TextUtils.isEmpty(romProperty2)) {
                String romProperty3 = getRomProperty(RUNTIME_OPPO);
                if (TextUtils.isEmpty(romProperty3)) {
                    String romProperty4 = getRomProperty(RUNTIME_VIVO);
                    if (TextUtils.isEmpty(romProperty4)) {
                        String romProperty5 = getRomProperty(RUNTIME_MEIZU);
                        if (romProperty5.contains("Flyme")) {
                            strArrSplit = romProperty5.split(" ");
                        }
                    } else {
                        strArrSplit = romProperty4.trim().split("_");
                    }
                } else {
                    strArrSplit[0] = "ColorOS";
                    strArrSplit[1] = romProperty3;
                }
            } else {
                strArrSplit = romProperty2.split("_");
            }
        } else {
            strArrSplit[0] = "MIUI";
            strArrSplit[1] = romProperty;
        }
        if (TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[1])) {
            return null;
        }
        return strArrSplit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r6v8 */
    private static String getRomProperty(String str) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        BufferedReader bufferedReader2;
        IOException e11;
        String line;
        BufferedReader bufferedReader3;
        try {
            try {
                str = Runtime.getRuntime().exec("getprop " + ((String) str));
            } catch (IOException e12) {
                bufferedReader2 = null;
                e11 = e12;
                str = 0;
            } catch (Throwable th3) {
                bufferedReader = null;
                th2 = th3;
                str = 0;
            }
            try {
                bufferedReader2 = new BufferedReader(new InputStreamReader(str.getInputStream()), 1024);
            } catch (IOException e13) {
                bufferedReader2 = null;
                e11 = e13;
            } catch (Throwable th4) {
                bufferedReader = null;
                th2 = th4;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                if (str == 0) {
                    throw th2;
                }
                str.destroy();
                throw th2;
            }
            try {
                line = bufferedReader2.readLine();
                try {
                    bufferedReader2.close();
                    bufferedReader3 = bufferedReader2;
                } catch (IOException e15) {
                    e15.printStackTrace();
                    bufferedReader3 = e15;
                }
                str.destroy();
                bufferedReader = bufferedReader3;
                str = str;
            } catch (IOException e16) {
                e11 = e16;
                ALog.m46598w(TAG, "getRomProperty", e11, new Object[0]);
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                }
                if (str != 0) {
                    str.destroy();
                }
                line = "";
                bufferedReader = bufferedReader2;
                str = str;
                return line;
            }
            return line;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }
}
