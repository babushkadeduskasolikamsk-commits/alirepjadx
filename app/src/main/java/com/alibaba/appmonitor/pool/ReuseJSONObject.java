package com.alibaba.appmonitor.pool;

import com.alibaba.fastjson.JSONObject;
import p453o9.C19606a;
import p453o9.InterfaceC19607b;

/* loaded from: classes4.dex */
public class ReuseJSONObject extends JSONObject implements InterfaceC19607b {
    private static final long serialVersionUID = 1465414806753619992L;

    @Override // p453o9.InterfaceC19607b
    public void clean() {
        for (Object obj : values()) {
            if (obj instanceof InterfaceC19607b) {
                C19606a.m62617a().m62619c((InterfaceC19607b) obj);
            }
        }
        super.clear();
    }

    @Override // p453o9.InterfaceC19607b
    public void fill(Object... objArr) {
    }
}
