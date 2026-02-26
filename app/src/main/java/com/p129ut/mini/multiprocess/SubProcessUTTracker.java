package com.p129ut.mini.multiprocess;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.p129ut.mini.UTPageStatus;
import com.p129ut.mini.UTTracker;
import com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy;
import com.taobao.process.interaction.common.PRProxy;
import java.util.Map;
import p808z8.C23367r;

/* loaded from: classes5.dex */
public class SubProcessUTTracker extends UTTracker {
    private static final String TAG = "SubProcessUTTracker";
    private IUTSubProcessProxy subProcessProxy = (IUTSubProcessProxy) PRProxy.get(IUTSubProcessProxy.class);

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void addTPKCache(String str, String str2) {
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void commitExposureData() {
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public synchronized String getGlobalProperty(String str) {
        return "";
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public Map<String, String> getPageAllProperties(Activity activity) {
        return null;
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public Map<String, String> getPageProperties(Object obj) {
        return null;
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public String getPageScmPre(Activity activity) {
        return "";
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public String getPageSpmPre(Activity activity) {
        return "";
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public String getPageSpmUrl(Activity activity) {
        return "";
    }

    @Override // com.p129ut.mini.UTTracker
    public void pageAppear(Object obj) {
        pageAppear(obj, null, false);
    }

    @Override // com.p129ut.mini.UTTracker
    public void pageAppearDonotSkip(Object obj) {
        pageAppear(obj, null, true);
    }

    @Override // com.p129ut.mini.UTTracker
    public void pageDisAppear(Object obj) {
        if (obj != null) {
            this.subProcessProxy.pageDisAppear(obj.hashCode());
        }
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void refreshExposureData() {
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void refreshExposureDataByViewId(String str, String str2) {
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public synchronized void removeGlobalProperty(String str) {
    }

    @Override // com.p129ut.mini.UTTracker
    public void send(Map<String, String> map) {
        this.subProcessProxy.send(map);
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void setAppKey(String str) {
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void setCommitImmediatelyExposureBlock(String str) {
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void setExposureTag(View view, String str, String str2, Map<String, String> map) {
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public synchronized void setGlobalProperty(String str, String str2) {
    }

    @Override // com.p129ut.mini.UTTracker
    public void setH5Url(String str) {
        if (str != null) {
            this.subProcessProxy.setH5Url(str);
        }
    }

    @Override // com.p129ut.mini.UTTracker
    public void setPageStatusCode(Object obj, int i11) {
        if (obj != null) {
            this.subProcessProxy.setPageStatusCode(obj.hashCode(), i11);
        }
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void skipNextPageBack() {
    }

    @Override // com.p129ut.mini.UTTracker
    public void skipPage(Object obj) {
        if (obj != null) {
            this.subProcessProxy.skipPage(obj.hashCode());
        }
    }

    @Override // com.p129ut.mini.UTTracker
    public void skipPageBack(Activity activity) {
        if (activity != null) {
            this.subProcessProxy.skipPageBack(activity.hashCode());
        }
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void skipPageBackForever(Activity activity, boolean z11) {
    }

    @Override // com.p129ut.mini.UTTracker
    public void updateNextPageProperties(Map<String, String> map) {
        this.subProcessProxy.updateNextPageProperties(map);
    }

    @Override // com.p129ut.mini.UTTracker
    public void updateNextPageUtparam(String str) {
        this.subProcessProxy.updateNextPageUtparam(str);
    }

    @Override // com.p129ut.mini.UTTracker
    public void updateNextPageUtparamCnt(String str) {
        this.subProcessProxy.updateNextPageUtparamCnt(str);
    }

    @Override // com.p129ut.mini.UTTracker
    public void updatePageName(Object obj, String str) {
        if (obj != null) {
            this.subProcessProxy.updatePageName(obj.hashCode(), str);
        }
    }

    @Override // com.p129ut.mini.UTTracker
    public void updatePageProperties(Object obj, Map<String, String> map) {
        if (obj != null) {
            this.subProcessProxy.updatePageProperties(obj.hashCode(), map);
        }
    }

    @Override // com.p129ut.mini.UTTracker
    public void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        if (obj != null) {
            if (UTPageStatus.UT_H5_IN_WebView == uTPageStatus) {
                this.subProcessProxy.updatePageStatus(obj.hashCode(), 1);
            } else {
                this.subProcessProxy.updatePageStatus(obj.hashCode(), 0);
            }
        }
    }

    @Override // com.p129ut.mini.UTTracker
    public void updatePageUrl(Object obj, Uri uri) {
        if (obj != null) {
            this.subProcessProxy.updatePageUrl(obj.hashCode(), uri != null ? uri.toString() : "");
        }
    }

    @Override // com.p129ut.mini.UTTracker
    public void updatePageUtparam(Object obj, String str) {
        if (obj != null) {
            this.subProcessProxy.updatePageUtparam(obj.hashCode(), str);
        }
    }

    @Override // com.p129ut.mini.UTTracker
    public void pageAppear(Object obj, String str) {
        pageAppear(obj, str, false);
    }

    @Override // com.p129ut.mini.UTTracker
    public void pageAppearDonotSkip(Object obj, String str) {
        pageAppear(obj, str, true);
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void refreshExposureData(String str) {
    }

    @Override // com.p129ut.mini.UTTracker
    public void pageAppear(Object obj, String str, boolean z11) {
        if (obj != null) {
            if (obj instanceof Activity) {
                this.subProcessProxy.pageAppear(obj.hashCode(), str, z11, ((Activity) obj).getIntent());
            } else {
                this.subProcessProxy.pageAppear(obj.hashCode(), str, z11, null);
            }
        }
    }

    @Override // com.p129ut.mini.UTTracker
    @Deprecated
    public void addTPKItem(C23367r c23367r) {
    }
}
