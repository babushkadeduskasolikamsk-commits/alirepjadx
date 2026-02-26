package com.aliexpress.framework.pojo;

import androidx.annotation.NonNull;
import com.alibaba.analytics.core.model.Log;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p426n7.AbstractC19397a;

/* loaded from: classes4.dex */
public class DnsList {
    public static final boolean parseJsonMapper = false;
    public List<Dns> ruleList;

    public static class Dns implements Comparable<Dns> {

        /* renamed from: ip */
        public String f24513ip;
        public String netType;
        public String pattern;
        public int priority;

        public String toString() {
            return "Dns{ip='" + this.f24513ip + "', pattern='" + this.pattern + "', priority=" + this.priority + ", netType='" + this.netType + "'}";
        }

        @Override // java.lang.Comparable
        public int compareTo(@NonNull Dns dns) {
            if (dns == null) {
                return 1;
            }
            return dns.priority - this.priority;
        }
    }

    private static DnsList parsJsonMapper(String str) {
        return (DnsList) AbstractC19397a.m62158b(str, DnsList.class);
    }

    public static DnsList parse(String str) {
        return parseDirect(str);
    }

    private static DnsList parseDirect(String str) throws JSONException {
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("ruleList");
            DnsList dnsList = new DnsList();
            dnsList.ruleList = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i11);
                Dns dns = new Dns();
                dns.f24513ip = jSONObject.getString("ip");
                dns.pattern = jSONObject.getString("pattern");
                dns.priority = jSONObject.getInt(Log.FIELD_NAME_PRIORITY);
                dns.netType = jSONObject.getString("netType");
                dnsList.ruleList.add(dns);
            }
            return dnsList;
        } catch (JSONException e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return null;
        }
    }

    public String toString() {
        return "DnsList{ruleList=" + this.ruleList + '}';
    }
}
