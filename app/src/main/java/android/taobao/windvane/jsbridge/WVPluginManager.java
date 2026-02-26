package android.taobao.windvane.jsbridge;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import p235g0.AbstractC14671l;
import p315j$.util.concurrent.ConcurrentHashMap;
import p317j0.InterfaceC17370c;
import p502q.C20327n;

/* loaded from: classes.dex */
public class WVPluginManager {
    public static final String KEY_METHOD = "method";
    public static final String KEY_NAME = "name";
    private static final String SEPARATOR = "::";
    private static final String TAG = "WVPluginManager";
    private static final Map<String, WVApiPlugin> objPlugins = new ConcurrentHashMap();
    private static final Map<String, WVPluginInfo> plugins = new ConcurrentHashMap();
    private static final Map<InterfaceC17370c, Map<String, WVPluginInfo>> localPlugins = new ConcurrentHashMap();
    private static final Map<String, String> aliasPlugins = new ConcurrentHashMap();
    private static IJsBridgeService jsBridgeService = null;

    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.taobao.windvane.jsbridge.WVApiPlugin createPlugin(java.lang.String r5, android.content.Context r6, p317j0.InterfaceC17370c r7) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.jsbridge.WVPluginManager.createPlugin(java.lang.String, android.content.Context, j0.c):android.taobao.windvane.jsbridge.WVApiPlugin");
    }

    public static Map<String, String> getOriginalPlugin(String str, String str2) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AbstractC14671l.m51739u(TAG, "getOriginalPlugin failed, alias is empty.");
            return null;
        }
        String str3 = aliasPlugins.get(str + "::" + str2);
        if (TextUtils.isEmpty(str3) || (iIndexOf = str3.indexOf("::")) <= 0) {
            return null;
        }
        String strSubstring = str3.substring(0, iIndexOf);
        String strSubstring2 = str3.substring(iIndexOf + 2);
        HashMap map = new HashMap();
        map.put("name", strSubstring);
        map.put("method", strSubstring2);
        return map;
    }

    public static WVPluginInfo getPluginInfo(String str) {
        Map<String, WVPluginInfo> map = plugins;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public static void registerAlias(String str, String str2, String str3, String str4) {
        if (!plugins.containsKey(str3) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AbstractC14671l.m51739u(TAG, "registerAlias quit, this is no original plugin or alias is invalid.");
            return;
        }
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return;
        }
        aliasPlugins.put(str + "::" + str2, str3 + "::" + str4);
    }

    public static void registerLocalPlugin(InterfaceC17370c interfaceC17370c, String str, Class<? extends WVApiPlugin> cls) {
        if (interfaceC17370c == null) {
            registerPlugin(str, cls);
            return;
        }
        Map<InterfaceC17370c, Map<String, WVPluginInfo>> map = localPlugins;
        Map<String, WVPluginInfo> concurrentHashMap = map.get(interfaceC17370c);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            map.put(interfaceC17370c, concurrentHashMap);
        }
        registerPlugin(str, cls, true, concurrentHashMap);
        AbstractC14671l.m51727i(TAG, "注册到局部API，使用范围=[" + interfaceC17370c.getClass().getSimpleName() + "],API=[" + str + "::" + cls.getSimpleName() + "]");
    }

    public static void registerPlugin(String str, Class<? extends WVApiPlugin> cls) {
        registerPlugin(str, cls, true);
    }

    public static void registerPluginwithParam(String str, Class<? extends WVApiPlugin> cls, Object... objArr) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return;
        }
        WVPluginInfo wVPluginInfo = new WVPluginInfo(cls.getName(), cls.getClassLoader());
        if (objArr != null) {
            wVPluginInfo.setParamObj(objArr);
        }
        plugins.put(str, wVPluginInfo);
        if (C20327n.getJsBridgeMonitor() != null) {
            C20327n.getJsBridgeMonitor().onJsBridgeReturn("HY_REGISTERPLUGIN", "", "HY_REGISTERPLUGIN", str + "::" + cls.getName(), "");
        }
    }

    public static void registerWVJsBridgeService(IJsBridgeService iJsBridgeService) {
        jsBridgeService = iJsBridgeService;
    }

    public static void unregisterAlias(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AbstractC14671l.m51739u(TAG, "unregisterAlias quit, alias is invalid.");
            return;
        }
        aliasPlugins.remove(str + "::" + str2);
    }

    public static void unregisterLocalPlugins(InterfaceC17370c interfaceC17370c) {
        Map<InterfaceC17370c, Map<String, WVPluginInfo>> map = localPlugins;
        if (map.get(interfaceC17370c) == null) {
            return;
        }
        map.remove(interfaceC17370c);
    }

    public static void unregisterPlugin(String str) {
        Map<String, WVPluginInfo> map = plugins;
        if (map.containsKey(str)) {
            map.remove(str);
            return;
        }
        Map<String, WVApiPlugin> map2 = objPlugins;
        if (map2.containsKey(str)) {
            map2.remove(str);
        }
    }

    public static class WVPluginInfo {
        private ClassLoader classLoader;
        private String className;
        private Object paramObj;

        public WVPluginInfo(String str) {
            this.className = str;
        }

        public ClassLoader getClassLoader() {
            return this.classLoader;
        }

        public String getClassName() {
            return this.className;
        }

        public Object getParamObj() {
            return this.paramObj;
        }

        public void setClassLoader(ClassLoader classLoader) {
            this.classLoader = classLoader;
        }

        public void setClassName(String str) {
            this.className = str;
        }

        public void setParamObj(Object obj) {
            this.paramObj = obj;
        }

        public WVPluginInfo(String str, ClassLoader classLoader) {
            this.className = str;
            this.classLoader = classLoader;
        }
    }

    public static String getPluginInfo() {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, WVPluginInfo> entry : plugins.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append("-");
            sb2.append(entry.getValue().className);
            sb2.append(",");
        }
        return sb2.toString();
    }

    private static void registerPlugin(String str, Class<? extends WVApiPlugin> cls, boolean z11, Map<String, WVPluginInfo> map) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return;
        }
        map.put(str, new WVPluginInfo(cls.getName(), z11 ? cls.getClassLoader() : null));
        if (C20327n.getJsBridgeMonitor() != null) {
            C20327n.getJsBridgeMonitor().onJsBridgeReturn("HY_REGISTERPLUGIN", TAG, "HY_REGISTERPLUGIN", str + "::" + cls.getName(), "");
        }
    }

    public static void registerPlugin(String str, Class<? extends WVApiPlugin> cls, boolean z11) {
        registerPlugin(str, cls, z11, plugins);
    }

    @Deprecated
    public static void registerPlugin(String str, String str2) {
        registerPlugin(str, str2, (ClassLoader) null);
    }

    public static void registerPlugin(String str, Object obj) {
        try {
            if (obj instanceof WVApiPlugin) {
                objPlugins.put(str, (WVApiPlugin) obj);
            }
        } catch (Throwable th2) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51722d(TAG, "registerPlugin by Object error : " + th2.getMessage());
            }
        }
    }

    @Deprecated
    public static void registerPlugin(String str, String str2, ClassLoader classLoader) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        plugins.put(str, new WVPluginInfo(str2, classLoader));
        if (C20327n.getJsBridgeMonitor() != null) {
            C20327n.getJsBridgeMonitor().onJsBridgeReturn("HY_REGISTERPLUGIN", "", "HY_REGISTERPLUGIN", str + "::" + str2, "");
        }
    }

    public static void registerPlugin(String str, String str2, ClassLoader classLoader, Object... objArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        WVPluginInfo wVPluginInfo = new WVPluginInfo(str2, classLoader);
        wVPluginInfo.setParamObj(objArr);
        plugins.put(str, wVPluginInfo);
        if (C20327n.getJsBridgeMonitor() != null) {
            C20327n.getJsBridgeMonitor().onJsBridgeReturn("HY_REGISTERPLUGIN", "", "HY_REGISTERPLUGIN", str + "::" + str2, "");
        }
    }
}
