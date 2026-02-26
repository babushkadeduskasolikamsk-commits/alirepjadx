package com.aliexpress.framework.pojo;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p426n7.AbstractC19397a;

/* loaded from: classes.dex */
public class ABTestConfig {
    public static final String CONFIG_DETAIL_DESCRIPTION_V2 = "product_detail_description_v2";
    public static final String CONFIG_DETAIL_ORCHESTRATION = "product_detail_orches_api";
    public static final String CONFIG_DETAIL_RECYCLER_VIEW = "product_detail_recyclerview";
    public static final String CONFIG_DETAIL_V2 = "product_detail_v2";
    private static final boolean parseJsonMapper = false;
    public List<Config> data;

    public static class Config {
        public String key;
        public String value;

        public Config() {
        }

        public Config(String str, String str2) {
            this.key = str;
            this.value = str2;
        }
    }

    private static ABTestConfig parsJsonMapper(String str) {
        return (ABTestConfig) AbstractC19397a.m62158b(str, ABTestConfig.class);
    }

    public static ABTestConfig parse(String str) {
        return parseDirect(str);
    }

    private static ABTestConfig parseDirect(String str) throws JSONException {
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("data");
            ABTestConfig aBTestConfig = new ABTestConfig();
            aBTestConfig.data = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i11);
                Config config = new Config();
                config.key = jSONObject.getString(ExperimentGroupDO.COLUMN_KEY);
                config.value = jSONObject.getString("value");
                aBTestConfig.data.add(config);
            }
            return aBTestConfig;
        } catch (JSONException e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return null;
        }
    }

    public boolean addConfigForTest(String str, boolean z11) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (this.data == null) {
            synchronized (this) {
                try {
                    if (this.data == null) {
                        this.data = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (this) {
            try {
                Iterator<Config> it = this.data.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        this.data.add(new Config(str, Boolean.toString(z11)));
                        break;
                    }
                    Config next = it.next();
                    if (next != null && str.equals(next.key)) {
                        next.value = Boolean.toString(z11);
                        break;
                    }
                }
            } finally {
            }
        }
        return true;
    }

    public boolean getValue(String str, boolean z11) {
        if (this.data != null && str != null && str.length() != 0) {
            for (Config config : this.data) {
                if (config != null && str.equals(config.key)) {
                    if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(config.value)) {
                        return true;
                    }
                    if ("false".equals(config.value)) {
                        return false;
                    }
                }
            }
        }
        return z11;
    }

    public int getValue(String str, int i11) {
        if (this.data != null && str != null && str.length() != 0) {
            for (Config config : this.data) {
                if (config != null && str.equals(config.key)) {
                    try {
                        return Integer.parseInt(config.value);
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return i11;
    }

    public String getValue(String str, String str2) {
        if (this.data != null && str != null && str.length() != 0) {
            for (Config config : this.data) {
                if (config != null && str.equals(config.key)) {
                    try {
                        return config.value;
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return str2;
    }
}
