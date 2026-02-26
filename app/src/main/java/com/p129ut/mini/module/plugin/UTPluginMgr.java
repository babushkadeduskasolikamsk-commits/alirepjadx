package com.p129ut.mini.module.plugin;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p808z8.C23356g;

/* loaded from: classes.dex */
public class UTPluginMgr {
    private static UTPluginMgr mInstance = new UTPluginMgr();
    private UTPluginConfig utPluginConfig = null;
    private Map<String, UTPlugin> allUTPluginMap = new Hashtable();
    private Map<String, UTPlugin> openUTPluginMap = new Hashtable();

    private UTPluginMgr() {
        C23356g.m73929d().m73933f(new C23356g.b() { // from class: com.ut.mini.module.plugin.UTPluginMgr.1
            @Override // p808z8.C23356g.b
            public String getKey() {
                return "plugin";
            }

            @Override // p808z8.C23356g.b
            public void onChange(String str) {
                UTPluginMgr.this.parseUTPluginConfig(str);
            }
        });
    }

    public static UTPluginMgr getInstance() {
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void parseUTPluginConfig(String str) {
        try {
            this.utPluginConfig = (UTPluginConfig) JSON.parseObject(str, UTPluginConfig.class);
        } catch (Exception unused) {
            this.utPluginConfig = null;
        }
        for (Map.Entry<String, UTPlugin> entry : this.allUTPluginMap.entrySet()) {
            String key = entry.getKey();
            if (!isOpen(key)) {
                this.openUTPluginMap.remove(key);
            } else if (!this.openUTPluginMap.containsKey(key)) {
                this.openUTPluginMap.put(key, entry.getValue());
            }
        }
    }

    public void forEachPlugin(IUTPluginForEachDelegate iUTPluginForEachDelegate) {
        if (iUTPluginForEachDelegate == null) {
            return;
        }
        try {
            Iterator<Map.Entry<String, UTPlugin>> it = this.openUTPluginMap.entrySet().iterator();
            while (it.hasNext()) {
                UTPlugin value = it.next().getValue();
                if (value != null) {
                    iUTPluginForEachDelegate.onPluginForEach(value);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean isOpen() {
        Map<String, UTPlugin> map = this.openUTPluginMap;
        return map != null && map.size() > 0;
    }

    public synchronized void registerPlugin(UTPlugin uTPlugin) {
        if (uTPlugin != null) {
            try {
                String pluginName = uTPlugin.getPluginName();
                if (TextUtils.isEmpty(pluginName)) {
                    pluginName = "OldUTPlugin_" + uTPlugin.hashCode();
                }
                if (!TextUtils.isEmpty(pluginName) && !this.allUTPluginMap.containsKey(pluginName)) {
                    this.allUTPluginMap.put(pluginName, uTPlugin);
                    if (isOpen(pluginName)) {
                        this.openUTPluginMap.put(pluginName, uTPlugin);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void unregisterPlugin(UTPlugin uTPlugin) {
        if (uTPlugin != null) {
            try {
                String pluginName = uTPlugin.getPluginName();
                if (TextUtils.isEmpty(pluginName)) {
                    pluginName = "OldUTPlugin_" + uTPlugin.hashCode();
                }
                if (!TextUtils.isEmpty(pluginName)) {
                    this.allUTPluginMap.remove(pluginName);
                    this.openUTPluginMap.remove(pluginName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean isOpen(String str) {
        UTPluginConfig uTPluginConfig = this.utPluginConfig;
        if (uTPluginConfig == null) {
            return true;
        }
        List<String> open = uTPluginConfig.getOpen();
        if (open != null && open.contains(str)) {
            return true;
        }
        List<String> close = this.utPluginConfig.getClose();
        if (close != null && close.contains(str)) {
            return false;
        }
        String other = this.utPluginConfig.getOther();
        return TextUtils.isEmpty(other) || !other.equals("close");
    }
}
