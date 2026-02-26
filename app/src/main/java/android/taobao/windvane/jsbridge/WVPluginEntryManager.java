package android.taobao.windvane.jsbridge;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p317j0.InterfaceC17370c;

/* loaded from: classes3.dex */
public class WVPluginEntryManager {
    private Map<String, Object> entryMap = new HashMap();
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock(true);
    private Context mContext;
    private InterfaceC17370c mWebView;

    public WVPluginEntryManager(Context context, InterfaceC17370c interfaceC17370c) {
        this.mContext = null;
        this.mWebView = null;
        this.mContext = context;
        this.mWebView = interfaceC17370c;
    }

    public void addEntry(String str, Object obj) {
        this.lock.writeLock().lock();
        try {
            this.entryMap.put(str, obj);
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    public Object getEntry(String str) {
        if (this.mContext == null) {
            return "null";
        }
        this.lock.readLock().lock();
        try {
            Object obj = this.entryMap.get(str);
            if (obj != null) {
                return obj;
            }
            this.lock.writeLock().lock();
            try {
                if (this.entryMap.get(str) == null) {
                    WVApiPlugin wVApiPluginCreatePlugin = WVPluginManager.createPlugin(str, this.mContext, this.mWebView);
                    if (wVApiPluginCreatePlugin != null) {
                        this.entryMap.put(str, wVApiPluginCreatePlugin);
                        obj = wVApiPluginCreatePlugin;
                    }
                } else {
                    obj = this.entryMap.get(str);
                }
                this.lock.writeLock().unlock();
                return obj;
            } catch (Throwable th2) {
                this.lock.writeLock().unlock();
                throw th2;
            }
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onActivityResult(i11, i12, intent);
                }
            }
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public void onDestroy() {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onDestroy();
                }
            }
            this.lock.readLock().unlock();
            this.lock.writeLock().lock();
            try {
                this.entryMap.clear();
                this.mContext = null;
            } finally {
                this.lock.writeLock().unlock();
            }
        } catch (Throwable th2) {
            this.lock.readLock().unlock();
            throw th2;
        }
    }

    public void onPause() {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onPause();
                }
            }
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public void onResume() {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onResume();
                }
            }
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onScrollChanged(i11, i12, i13, i14);
                }
            }
        } finally {
            this.lock.readLock().unlock();
        }
    }
}
