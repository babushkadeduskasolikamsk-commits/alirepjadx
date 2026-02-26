package com.p129ut.mini.multiprocess.tbadapter;

import android.content.Intent;
import com.alibaba.analytics.core.model.LogField;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy;
import com.taobao.process.interaction.extension.ExtensionPoint;
import com.taobao.process.interaction.utils.ProcessUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;

/* loaded from: classes.dex */
public class UTSubProcessProxyImpl implements IUTSubProcessProxy {
    private static final String TAG = "UTSubProcessProxyImpl";

    private int getPid() {
        return ProcessUtils.getPid();
    }

    private HashMap<String, String> transStringToMap(String str) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!AbstractC17472v.m57098f(next)) {
                    String string = jSONObject.getString(next);
                    if (!AbstractC17472v.m57098f(string)) {
                        map.put(next, string);
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void pageAppear(int i11, String str, boolean z11, Intent intent) {
        AbstractC17461k.m57049f(TAG, "pageAppear pageObjectHashCode", Integer.valueOf(i11), "customPageName", str, "isDoNotSkipFlag", Boolean.valueOf(z11));
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).pageAppear(getPid(), i11, str, z11, intent);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void pageDisAppear(int i11) {
        AbstractC17461k.m57049f(TAG, "pageDisAppear pageObjectHashCode", Integer.valueOf(i11));
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).pageDisAppear(getPid(), i11);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void send(Map<String, String> map) {
        if (map == null) {
            return;
        }
        try {
            if (Integer.valueOf(map.get(LogField.EVENTID.toString())).intValue() == 2001) {
                ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).sendUi(map);
            } else {
                ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).sendNormal(map);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void setH5Url(String str) {
        AbstractC17461k.m57049f(TAG, "setH5Url url", str);
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).setH5Url(str);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void setPageStatusCode(int i11, int i12) {
        AbstractC17461k.m57049f(TAG, "setPageStatusCode pageObjectHashCode", Integer.valueOf(i11), "pageStatusCode", Integer.valueOf(i12));
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).setPageStatusCode(getPid(), i11, i12);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void skipPage(int i11) {
        AbstractC17461k.m57049f(TAG, "skipPage pageObjectHashCode", Integer.valueOf(i11));
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).skipPage(getPid(), i11);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void skipPageBack(int i11) {
        AbstractC17461k.m57049f(TAG, "skipPageBack pageObjectHashCode", Integer.valueOf(i11));
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).skipPageBack(getPid(), i11);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void toUT(int i11, String str) throws JSONException {
        AbstractC17461k.m57049f(TAG, "toUT pageObjectHashCode", Integer.valueOf(i11), "params", str);
        HashMap<String, String> mapTransStringToMap = transStringToMap(str);
        if (mapTransStringToMap == null || mapTransStringToMap.size() == 0) {
            AbstractC17461k.m57052i(TAG, "dataMap is empty");
            return;
        }
        String str2 = mapTransStringToMap.get("functype");
        if (str2 == null) {
            AbstractC17461k.m57052i(TAG, "funcType is null");
        } else if (str2.equals("2001")) {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUTUi(getPid(), i11, mapTransStringToMap);
        } else {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUTNormal(mapTransStringToMap);
        }
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void toUT2(int i11, String str) throws JSONException {
        AbstractC17461k.m57049f(TAG, "toUT2 pageObjectHashCode", Integer.valueOf(i11), "params", str);
        HashMap<String, String> mapTransStringToMap = transStringToMap(str);
        if (mapTransStringToMap == null || mapTransStringToMap.size() == 0) {
            AbstractC17461k.m57052i(TAG, "dataMap is empty");
            return;
        }
        String str2 = mapTransStringToMap.get("functype");
        if (str2 == null) {
            AbstractC17461k.m57052i(TAG, "funcType is null");
        } else if (str2.equals("page")) {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUT2Ui(getPid(), i11, mapTransStringToMap);
        } else if (str2.equals("ctrl")) {
            ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).toUT2Normal(mapTransStringToMap);
        }
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updateNextPageProperties(Map<String, String> map) {
        AbstractC17461k.m57049f(TAG, "updateNextPageProperties");
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updateNextPageProperties(map);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updateNextPageUtparam(String str) {
        AbstractC17461k.m57049f(TAG, "updateNextPageUtparam pageUtparam", str);
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updateNextPageUtparam(str);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updateNextPageUtparamCnt(String str) {
        AbstractC17461k.m57049f(TAG, "updateNextPageUtparamCnt pageUtparamCnt", str);
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updateNextPageUtparamCnt(str);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageName(int i11, String str) {
        AbstractC17461k.m57049f(TAG, "updatePageName pageObjectHashCode", Integer.valueOf(i11), DictionaryKeys.V2_PAGENAME, str);
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageName(getPid(), i11, str);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageProperties(int i11, Map<String, String> map) {
        AbstractC17461k.m57049f(TAG, "updatePageProperties pageObjectHashCode", Integer.valueOf(i11));
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageProperties(getPid(), i11, map);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageStatus(int i11, int i12) {
        AbstractC17461k.m57049f(TAG, "updatePageStatus pageObjectHashCode", Integer.valueOf(i11), "pageStatus", Integer.valueOf(i12));
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageStatus(getPid(), i11, i12);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageUrl(int i11, String str) {
        AbstractC17461k.m57049f(TAG, "updatePageUrl pageObjectHashCode", Integer.valueOf(i11), "url", str);
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageUrl(getPid(), i11, str);
    }

    @Override // com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy
    public void updatePageUtparam(int i11, String str) {
        AbstractC17461k.m57049f(TAG, "updatePageUtparam pageObjectHashCode", Integer.valueOf(i11), "pageUtparam", str);
        ((IUTSubProcessProxy.UTSubProcessMethod) ExtensionPoint.m46641as(IUTSubProcessProxy.UTSubProcessMethod.class).create()).updatePageUtparam(getPid(), i11, str);
    }
}
