package com.taobao.orange.cache;

import android.text.TextUtils;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.model.CustomConfigDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ConfigCache {
    private static final String TAG = "ConfigCache";
    private Map<String, ConfigDO> mConfigMap = new ConcurrentHashMap();

    private ConfigDO restoreConfig(NameSpaceDO nameSpaceDO) {
        ConfigDO configDO = (ConfigDO) FileUtil.restoreObject(nameSpaceDO.name);
        if (configDO == null) {
            return null;
        }
        if (OLog.isPrintLog(1)) {
            if (configDO.candidate == null) {
                OLog.m46630d(TAG, "restoreConfig", configDO);
                return configDO;
            }
            OLog.m46630d(TAG, "restoreAbConfig", configDO);
        }
        return configDO;
    }

    public void cache(final ConfigDO configDO) {
        this.mConfigMap.put(configDO.name, configDO);
        ConfigCenter.getInstance().notifyListeners(configDO.name, configDO.getCurVersion(), false);
        if (ConfigCenter.getInstance().isAfterIdle.get()) {
            OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.ConfigCache.1
                @Override // java.lang.Runnable
                public void run() {
                    ConfigDO configDO2 = configDO;
                    FileUtil.persistObject(configDO2, configDO2.name);
                }
            });
        } else {
            configDO.persisted = false;
        }
    }

    public Map<String, ConfigDO> getConfigMap() {
        return this.mConfigMap;
    }

    public <T> T getConfigObj(String str) {
        ConfigDO configDO = this.mConfigMap.get(str);
        T t11 = null;
        if (configDO != null) {
            if (NameSpaceDO.TYPE_STANDARD.equals(configDO.type)) {
                t11 = (T) configDO.content;
            } else if (NameSpaceDO.TYPE_CUSTOM.equals(configDO.type)) {
                t11 = (T) ((CustomConfigDO) configDO).stringContent;
            } else {
                OLog.m46632e(TAG, "getConfigs fail unsupport type", new Object[0]);
            }
            if (!configDO.monitored) {
                OrangeMonitor.commitConfigMonitor(OConstant.POINT_CONFIG_USE, configDO.name, configDO.version);
                configDO.monitored = true;
            }
        }
        return t11;
    }

    public Set<NameSpaceDO> load(Set<NameSpaceDO> set) {
        HashSet hashSet = new HashSet();
        if (set == null || set.isEmpty()) {
            OLog.m46636w(TAG, "load config cache empty", new Object[0]);
            return null;
        }
        for (NameSpaceDO nameSpaceDO : set) {
            ConfigDO configDORestoreConfig = restoreConfig(nameSpaceDO);
            if (configDORestoreConfig != null) {
                configDORestoreConfig.persisted = true;
                this.mConfigMap.put(configDORestoreConfig.name, configDORestoreConfig);
                ConfigCenter.getInstance().removeFail(configDORestoreConfig.name);
                ConfigCenter.getInstance().notifyListeners(configDORestoreConfig.name, configDORestoreConfig.getCurVersion(), true);
                if (configDORestoreConfig.candidate == null && OrangeUtils.parseLong(nameSpaceDO.version) > OrangeUtils.parseLong(configDORestoreConfig.version)) {
                    hashSet.add(nameSpaceDO);
                    OLog.m46630d(TAG, "load not match as version", "name", nameSpaceDO.name);
                }
            } else if (NameSpaceDO.LEVEL_HIGH.equals(nameSpaceDO.loadLevel)) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public void remove(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        FileUtil.deleteConfigFile(str);
    }
}
