package com.p125uc.webview.export.internal.update;

import android.content.Context;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.update.UpdateFlagMarker;
import com.p125uc.webview.export.extension.SettingKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCSettings;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.uc.webview.export.internal.update.a */
/* loaded from: classes5.dex */
public final class C13240a {

    /* renamed from: a */
    private static volatile String f39429a = null;

    /* renamed from: b */
    private static volatile boolean f39430b = false;

    /* renamed from: a */
    public static boolean m47221a(File file) {
        if (file == null || C13264p.m47395a(f39429a)) {
            return false;
        }
        return (file.getAbsolutePath() + "/").equals(f39429a);
    }

    /* renamed from: b */
    public static File m47222b(Context context) {
        try {
            File fileM47224a = C13241b.m47224a(context);
            String str = context.getApplicationContext().getApplicationInfo().nativeLibraryDir;
            if (str != null && str.equals(fileM47224a.getAbsolutePath())) {
                fileM47224a = C13264p.m47376a(context, "rep_apollo");
                File file = new File(str);
                Log.m47241d("UCPlayer", "lnkUCPlayerLibs libDir:" + file.getAbsolutePath() + ", ucPlayerDir:" + fileM47224a.getAbsolutePath());
                m47219a(file, fileM47224a, "libffmpeg.so");
                m47219a(file, fileM47224a, "libu3player.so");
                m47219a(file, fileM47224a, "librotate.so");
                m47219a(file, fileM47224a, "libinitHelper.so");
            }
            return m47217a(fileM47224a, null);
        } catch (Throwable th2) {
            Log.m47244e("UCPlayer", "getUCPlayerDir", th2);
            return null;
        }
    }

    /* renamed from: a */
    public static void m47220a(Map<String, Object> map) {
        C13257i c13257iM47307a = C13257i.m47307a();
        if (map != null) {
            Object obj = map.get(UCCore.OPTION_UC_PLAYER_ROOT);
            if (obj != null) {
                c13257iM47307a.m47309a(UCCore.OPTION_UC_PLAYER_ROOT, obj);
            }
            Boolean bool = (Boolean) map.get(UCCore.OPTION_USE_UC_PLAYER);
            c13257iM47307a.m47309a(UCCore.OPTION_USE_UC_PLAYER, Boolean.valueOf(bool != null ? bool.booleanValue() : true));
        }
        Log.m47241d("UCPlayer", "setUCPlayerOptions use:" + c13257iM47307a.m47310b(UCCore.OPTION_USE_UC_PLAYER) + ", soDir:" + c13257iM47307a.m47308a(UCCore.OPTION_UC_PLAYER_ROOT));
    }

    /* renamed from: a */
    public static void m47218a(Context context) throws IOException {
        if (!C13257i.m47307a().m47310b(UCCore.OPTION_USE_UC_PLAYER) || f39430b || !SDKFactory.m46931b() || 2 == SDKFactory.m46940e()) {
            return;
        }
        File fileM47222b = m47222b(context);
        Log.m47241d("UCPlayer", "setupUCPlayer ucPlayerDir:" + fileM47222b);
        if (fileM47222b == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            String str = fileM47222b.getAbsolutePath() + "/";
            UCSettings.setGlobalStringValue(SettingKeys.MediaPlayerPlugin, "so_dir: " + str);
            try {
                File file = new File(fileM47222b, ".lock");
                if (!file.exists()) {
                    FileWriter fileWriter2 = new FileWriter(file);
                    try {
                        fileWriter2.write("2.6.0.167");
                    } catch (Throwable unused) {
                    }
                    fileWriter = fileWriter2;
                }
            } catch (Throwable unused2) {
            }
            UCCyclone.close(fileWriter);
            f39429a = str;
            f39430b = true;
        } catch (Throwable th2) {
            try {
                Log.m47244e("UCPlayer", "setupForUCPlayer: " + SDKFactory.f38979c, th2);
            } finally {
                UCCyclone.close(fileWriter);
            }
        }
    }

    /* renamed from: a */
    private static File m47217a(File file, File file2) {
        if (file.exists() && file.isDirectory()) {
            File file3 = new File(file, "libu3player.so");
            if (file3.exists() && UpdateFlagMarker.isFinished(file, "libu3player.so")) {
                File file4 = file2 == null ? null : new File(file2, "libu3player.so");
                if (file4 == null || file3.lastModified() > file4.lastModified()) {
                    file2 = file;
                }
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file5 : fileArrListFiles) {
                    if (file5.isDirectory()) {
                        file2 = m47217a(file5, file2);
                    }
                }
            }
        }
        return file2;
    }

    /* renamed from: a */
    private static void m47219a(File file, File file2, String str) {
        File file3 = new File(file, str);
        File file4 = new File(file2, str);
        C13264p.m47378a(file3, file4, file4);
    }
}
