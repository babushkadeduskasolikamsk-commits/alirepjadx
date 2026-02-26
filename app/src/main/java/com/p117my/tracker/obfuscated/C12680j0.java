package com.p117my.tracker.obfuscated;

import android.app.Application;
import com.p117my.tracker.plugins.MyTrackerPlugin;
import com.p117my.tracker.plugins.MyTrackerPluginConfig;
import com.p117my.tracker.plugins.PluginEventTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.my.tracker.obfuscated.j0 */
/* loaded from: classes5.dex */
public final class C12680j0 {

    /* renamed from: a */
    private final List<MyTrackerPlugin> f38049a = new ArrayList();

    /* renamed from: b */
    private final AtomicBoolean f38050b = new AtomicBoolean();

    /* renamed from: c */
    private final PluginEventTracker f38051c;

    /* renamed from: d */
    private final Application f38052d;

    private C12680j0(PluginEventTracker pluginEventTracker, Application application) {
        this.f38051c = pluginEventTracker;
        this.f38052d = application;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46067b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MyTrackerPluginConfig myTrackerPluginConfig = (MyTrackerPluginConfig) it.next();
            String pluginName = myTrackerPluginConfig.getPluginName();
            C12728v0.m46445c("PluginHandler: initializing plugin " + pluginName);
            try {
                MyTrackerPlugin myTrackerPlugin = (MyTrackerPlugin) Class.forName(myTrackerPluginConfig.getPluginClass()).newInstance();
                myTrackerPlugin.init(myTrackerPluginConfig, this.f38051c, this.f38052d);
                this.f38049a.add(myTrackerPlugin);
                C12728v0.m46445c("PluginHandler: plugin " + pluginName + " is initialized");
            } catch (Throwable th2) {
                C12728v0.m46444b("PluginHandler: exception occurred while initialization plugin " + pluginName, th2);
            }
        }
    }

    /* renamed from: a */
    public static C12680j0 m46065a(C12691m c12691m, Application application) {
        return new C12680j0(PluginEventTracker.newTracker(c12691m), application);
    }

    /* renamed from: a */
    public void m46068a(final List<MyTrackerPluginConfig> list) {
        if (this.f38050b.compareAndSet(false, true)) {
            C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.g1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f37997a.m46067b(list);
                }
            });
        } else {
            C12728v0.m46439a("PluginHandler: instance has already been initialized");
        }
    }
}
