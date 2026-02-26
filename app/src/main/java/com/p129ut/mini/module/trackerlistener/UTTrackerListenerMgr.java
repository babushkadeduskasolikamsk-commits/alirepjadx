package com.p129ut.mini.module.trackerlistener;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.p129ut.mini.UTTracker;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p808z8.C23356g;

/* loaded from: classes.dex */
public class UTTrackerListenerMgr {
    private static UTTrackerListenerMgr mInstance;
    private UTTrackerListenerConfig listenerConfig = null;
    private Map<String, UTTrackerListener> allTrackerListenerMap = new Hashtable();
    private Map<String, UTTrackerListener> openTrackerListenerMap = new Hashtable();

    private UTTrackerListenerMgr() {
        C23356g.m73929d().m73933f(new C23356g.b() { // from class: com.ut.mini.module.trackerlistener.UTTrackerListenerMgr.1
            @Override // p808z8.C23356g.b
            public String getKey() {
                return "trackerListener";
            }

            @Override // p808z8.C23356g.b
            public void onChange(String str) {
                UTTrackerListenerMgr.this.parseListenerConfig(str);
            }
        });
    }

    public static UTTrackerListenerMgr getInstance() {
        if (mInstance == null) {
            synchronized (UTTrackerListenerMgr.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTTrackerListenerMgr();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    private boolean isOpen(String str) {
        UTTrackerListenerConfig uTTrackerListenerConfig = this.listenerConfig;
        if (uTTrackerListenerConfig == null) {
            return true;
        }
        List<String> open = uTTrackerListenerConfig.getOpen();
        if (open != null && open.contains(str)) {
            return true;
        }
        List<String> close = this.listenerConfig.getClose();
        if (close != null && close.contains(str)) {
            return false;
        }
        String other = this.listenerConfig.getOther();
        return TextUtils.isEmpty(other) || !other.equals("close");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void parseListenerConfig(String str) {
        try {
            this.listenerConfig = (UTTrackerListenerConfig) JSON.parseObject(str, UTTrackerListenerConfig.class);
        } catch (Exception unused) {
            this.listenerConfig = null;
        }
        for (Map.Entry<String, UTTrackerListener> entry : this.allTrackerListenerMap.entrySet()) {
            String key = entry.getKey();
            if (!isOpen(key)) {
                this.openTrackerListenerMap.remove(key);
            } else if (!this.openTrackerListenerMap.containsKey(key)) {
                this.openTrackerListenerMap.put(key, entry.getValue());
            }
        }
    }

    public void addExposureViewToCommit(String str, String str2, String str3, String str4, Map<String, String> map) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            String str5 = str;
            String str6 = str2;
            String str7 = str3;
            String str8 = str4;
            Map<String, String> map2 = map;
            if (value != null) {
                value.addExposureViewToCommit(str5, str6, str7, str8, map2);
            }
            str = str5;
            str2 = str6;
            str3 = str7;
            str4 = str8;
            map = map2;
        }
    }

    public void pageAppear(UTTracker uTTracker, Object obj, String str, boolean z11) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.pageAppear(uTTracker, obj, str, z11);
            }
        }
    }

    public void pageDisAppear(UTTracker uTTracker, Object obj) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.pageDisAppear(uTTracker, obj);
            }
        }
    }

    public synchronized void registerListener(UTTrackerListener uTTrackerListener) {
        if (uTTrackerListener != null) {
            String strTrackerListenerName = uTTrackerListener.trackerListenerName();
            if (!TextUtils.isEmpty(strTrackerListenerName) && !this.allTrackerListenerMap.containsKey(strTrackerListenerName)) {
                this.allTrackerListenerMap.put(strTrackerListenerName, uTTrackerListener);
                if (isOpen(strTrackerListenerName)) {
                    this.openTrackerListenerMap.put(strTrackerListenerName, uTTrackerListener);
                }
            }
        }
    }

    public void send(UTTracker uTTracker, Map<String, String> map) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.send(uTTracker, map);
            }
        }
    }

    public synchronized void unregisterListener(UTTrackerListener uTTrackerListener) {
        if (uTTrackerListener != null) {
            String strTrackerListenerName = uTTrackerListener.trackerListenerName();
            if (!TextUtils.isEmpty(strTrackerListenerName)) {
                this.allTrackerListenerMap.remove(strTrackerListenerName);
                this.openTrackerListenerMap.remove(strTrackerListenerName);
            }
        }
    }

    public void updateNextPageProperties(UTTracker uTTracker, Map<String, String> map) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.updateNextPageProperties(uTTracker, map);
            }
        }
    }

    public void updateNextPageUtparam(String str) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.updateNextPageUtparam(str);
            }
        }
    }

    public void updatePageName(UTTracker uTTracker, Object obj, String str) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.updatePageName(uTTracker, obj, str);
            }
        }
    }

    public void updatePageProperties(UTTracker uTTracker, Object obj, Map<String, String> map) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.updatePageProperties(uTTracker, obj, map);
            }
        }
    }

    public void updatePageUtparam(Object obj, String str) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.updatePageUtparam(obj, str);
            }
        }
    }

    public void viewBecomeVisible(String str, String str2, String str3) {
        Iterator<Map.Entry<String, UTTrackerListener>> it = this.openTrackerListenerMap.entrySet().iterator();
        while (it.hasNext()) {
            UTTrackerListener value = it.next().getValue();
            if (value != null) {
                value.viewBecomeVisible(str, str2, str3);
            }
        }
    }
}
