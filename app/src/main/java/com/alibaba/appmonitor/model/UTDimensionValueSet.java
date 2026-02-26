package com.alibaba.appmonitor.model;

import com.alibaba.analytics.core.model.LogField;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import java.util.Map;
import p326j9.AbstractC17465o;
import p453o9.C19606a;

/* loaded from: classes4.dex */
public class UTDimensionValueSet extends DimensionValueSet {
    public static UTDimensionValueSet create(Map<String, String> map) {
        return (UTDimensionValueSet) C19606a.m62617a().m62620d(UTDimensionValueSet.class, map);
    }

    @Override // com.alibaba.mtl.appmonitor.model.DimensionValueSet, p453o9.InterfaceC19607b
    public void clean() {
        super.clean();
    }

    @Override // com.alibaba.mtl.appmonitor.model.DimensionValueSet, p453o9.InterfaceC19607b
    public void fill(Object... objArr) {
        super.fill(objArr);
    }

    public Integer getEventId() {
        int iM57072a;
        String str;
        Map<String, String> map = this.map;
        if (map == null || (str = map.get(LogField.EVENTID.toString())) == null) {
            iM57072a = 0;
        } else {
            try {
                iM57072a = AbstractC17465o.m57072a(str);
            } catch (NumberFormatException unused) {
            }
        }
        return Integer.valueOf(iM57072a);
    }
}
