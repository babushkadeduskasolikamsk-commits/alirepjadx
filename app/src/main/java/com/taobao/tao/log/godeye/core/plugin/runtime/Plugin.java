package com.taobao.tao.log.godeye.core.plugin.runtime;

import com.taobao.tao.log.godeye.api.plugin.IPluginInitializerContextAware;
import com.taobao.tao.log.godeye.core.control.Godeye;
import java.io.Serializable;

/* loaded from: classes5.dex */
public abstract class Plugin {
    protected PluginData pluginData;

    public static class PluginData implements Serializable {
        private String mainClass;

        public String getMainClass() {
            return this.mainClass;
        }

        public void setMainClass(String str) {
            this.mainClass = str;
        }
    }

    public Plugin(PluginData pluginData) {
        this.pluginData = pluginData;
    }

    public abstract void execute() throws Exception;

    public void executePluginMainClass(Class<?> cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException {
        if (cls == null || !IPluginInitializerContextAware.class.isAssignableFrom(cls)) {
            return;
        }
        ((IPluginInitializerContextAware) cls.newInstance()).init(Godeye.sharedInstance().getApplication(), Godeye.sharedInstance());
    }
}
