package com.alibaba.appmonitor.pool;

import com.alibaba.fastjson.JSONArray;
import java.util.Iterator;
import p453o9.C19606a;
import p453o9.InterfaceC19607b;

/* loaded from: classes4.dex */
public class ReuseJSONArray extends JSONArray implements InterfaceC19607b {
    private static final long serialVersionUID = -4243576223670082606L;

    @Override // p453o9.InterfaceC19607b
    public void clean() {
        Iterator<Object> it = iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof InterfaceC19607b) {
                C19606a.m62617a().m62619c((InterfaceC19607b) next);
            }
        }
        super.clear();
    }

    @Override // p453o9.InterfaceC19607b
    public void fill(Object... objArr) {
    }
}
