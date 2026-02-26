package com.taobao.tao.log.godeye.core.plugin;

import android.app.Application;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.taobao.tao.log.godeye.core.control.Godeye;
import com.taobao.tao.log.godeye.core.plugin.runtime.BuildInPlugin;
import com.taobao.tao.log.godeye.core.plugin.runtime.Plugin;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class PluginManager {
    private static final String PLUGINS_CONFIG_FILE_NAME = "godeye.plugin.cfg";
    private static final HashSet<String> initedPlugins = new HashSet<>();
    private static final String[] DEFAULT_PLUGIN_INITIALIZER = {"com.taobao.tao.log.godeye.methodtrace.MethodTraceInitializer"};
    private static boolean defaultPluginsInitialized = false;

    public static void loadDefaultPlugins() throws Exception {
        if (defaultPluginsInitialized) {
            return;
        }
        boolean z11 = false;
        for (String str : DEFAULT_PLUGIN_INITIALIZER) {
            HashSet<String> hashSet = initedPlugins;
            if (!hashSet.contains(str)) {
                Plugin.PluginData pluginData = new Plugin.PluginData();
                pluginData.setMainClass(str);
                new BuildInPlugin(pluginData).execute();
                hashSet.add(str);
                z11 = true;
            }
        }
        if (z11) {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(Godeye.sharedInstance().getApplication().getFilesDir(), PLUGINS_CONFIG_FILE_NAME + Godeye.sharedInstance().getAppVersion())));
            bufferedWriter.write("");
            Iterator<String> it = initedPlugins.iterator();
            while (it.hasNext()) {
                bufferedWriter.append((CharSequence) it.next()).append((CharSequence) "\n");
            }
            bufferedWriter.flush();
            bufferedWriter.close();
        }
        defaultPluginsInitialized = true;
    }

    public static void loadPlugin(Application application) throws Exception {
        File file = new File(application.getFilesDir(), PLUGINS_CONFIG_FILE_NAME + Godeye.sharedInstance().getAppVersion());
        if (file.exists()) {
            Iterator<Plugin.PluginData> it = parsePluginData(file).iterator();
            while (it.hasNext()) {
                Plugin.PluginData next = it.next();
                new BuildInPlugin(next).execute();
                initedPlugins.add(next.getMainClass());
            }
        }
    }

    private static ArrayList<Plugin.PluginData> parsePluginData(File file) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Constants.ENCODING));
        ArrayList<Plugin.PluginData> arrayList = new ArrayList<>();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return arrayList;
            }
            if (!"".equals(line)) {
                Log.e("tlog-debug", "parsePluginData line:" + line);
                Plugin.PluginData pluginData = new Plugin.PluginData();
                pluginData.setMainClass(line);
                arrayList.add(pluginData);
            }
        }
    }

    public static void removeAllPlugins(Application application) {
        File file = new File(application.getFilesDir(), PLUGINS_CONFIG_FILE_NAME + Godeye.sharedInstance().getAppVersion());
        if (file.exists()) {
            file.delete();
        }
        defaultPluginsInitialized = false;
    }
}
