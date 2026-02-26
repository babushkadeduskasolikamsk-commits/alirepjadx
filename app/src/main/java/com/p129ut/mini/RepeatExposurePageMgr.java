package com.p129ut.mini;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p773y8.C23153a;
import p808z8.C23356g;

/* loaded from: classes.dex */
class RepeatExposurePageMgr {
    private static final String PAGE_ALL = "a";
    private static final String PAGE_BLACK = "b";
    private static final String PAGE_WHITE = "w";
    private static final String PAGE_WHITE_HTTP_HEAD = "http";
    private static final String REPEAT_EXPOSURE_KEY = "repeatExposure";
    private static final String SP_REPEAT_EXPOSURE_KEY = "repeatExposure";
    private static final String SP_REPEAT_EXPOSURE_NAME = "ut_repeatExposure";
    private static final String TAG = "RepeatExposurePageMgr";
    private static RepeatExposurePageMgr mInstance = new RepeatExposurePageMgr();
    private List<String> mRepeatExposurePageBlackList;
    private List<String> mRepeatExposurePageWhiteList;
    private boolean mAllBlack = false;
    private boolean mInit = false;
    private boolean mGetConfigFromServer = false;

    private RepeatExposurePageMgr() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeConfig(String str) {
        int size;
        int i11 = 0;
        try {
            reset();
            HashMap map = (HashMap) JSON.parseObject(str, Map.class);
            List<String> list = (List) map.get(PAGE_BLACK);
            this.mRepeatExposurePageBlackList = list;
            size = list != null ? list.size() : 0;
            try {
                this.mRepeatExposurePageWhiteList = (List) map.get(PAGE_WHITE);
                List list2 = (List) map.get(PAGE_ALL);
                if (list2 != null && list2.size() == 1 && PAGE_BLACK.equalsIgnoreCase((String) list2.get(0))) {
                    this.mAllBlack = true;
                } else {
                    this.mAllBlack = false;
                }
            } catch (Exception unused) {
                i11 = size;
                reset();
                size = i11;
                if (size < 1) {
                }
                RepeatExposureQueueMgr.getInstance().start();
            }
        } catch (Exception unused2) {
        }
        if (size < 1 || this.mAllBlack) {
            RepeatExposureQueueMgr.getInstance().start();
        } else {
            RepeatExposureQueueMgr.getInstance().stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getConfigFromSp() {
        Context contextM73314b = C23153a.m73312c().m73314b();
        if (contextM73314b == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = contextM73314b.getSharedPreferences(SP_REPEAT_EXPOSURE_NAME, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString("repeatExposure", null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static RepeatExposurePageMgr getInstance() {
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putConfigToSp(String str) {
        SharedPreferences.Editor editorEdit;
        Context contextM73314b = C23153a.m73312c().m73314b();
        if (contextM73314b == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = contextM73314b.getSharedPreferences(SP_REPEAT_EXPOSURE_NAME, 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                return;
            }
            editorEdit.putString("repeatExposure", str);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    private void reset() {
        try {
            List<String> list = this.mRepeatExposurePageBlackList;
            if (list != null) {
                list.clear();
            }
            List<String> list2 = this.mRepeatExposurePageWhiteList;
            if (list2 != null) {
                list2.clear();
            }
        } catch (Exception unused) {
        }
        this.mAllBlack = false;
    }

    public void init() {
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        C17475y.m57107c().m57110f(new Runnable() { // from class: com.ut.mini.RepeatExposurePageMgr.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (RepeatExposurePageMgr.this) {
                    try {
                        if (RepeatExposurePageMgr.this.mGetConfigFromServer) {
                            return;
                        }
                        String configFromSp = RepeatExposurePageMgr.this.getConfigFromSp();
                        AbstractC17461k.m57049f(RepeatExposurePageMgr.TAG, "getConfigFromSp", configFromSp);
                        RepeatExposurePageMgr.this.changeConfig(configFromSp);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
        C23356g.m73929d().m73933f(new C23356g.b() { // from class: com.ut.mini.RepeatExposurePageMgr.2
            @Override // p808z8.C23356g.b
            public String getKey() {
                return "repeatExposure";
            }

            @Override // p808z8.C23356g.b
            public void onChange(String str) {
                synchronized (RepeatExposurePageMgr.this) {
                    RepeatExposurePageMgr.this.mGetConfigFromServer = true;
                    AbstractC17461k.m57049f(RepeatExposurePageMgr.TAG, "getConfigFromServer", str);
                    RepeatExposurePageMgr.this.changeConfig(str);
                    RepeatExposurePageMgr.this.putConfigToSp(str);
                }
            }
        });
    }

    public boolean isRepeatExposurePage(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("http")) {
            try {
                List<String> list = this.mRepeatExposurePageBlackList;
                if (list != null && list.contains(str)) {
                    return true;
                }
                List<String> list2 = this.mRepeatExposurePageWhiteList;
                if (list2 != null) {
                    if (list2.contains(str)) {
                        return false;
                    }
                }
                return this.mAllBlack;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
