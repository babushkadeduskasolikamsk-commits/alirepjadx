package com.aliexpress.framework.pojo;

import com.aliexpress.service.utils.AbstractC8190i;
import java.io.Serializable;
import p426n7.AbstractC19397a;

/* loaded from: classes4.dex */
public class HealthStatStrategy implements Serializable {
    private static final String TAG = "HealthStatStrategy";
    public MemoryStat memoryStat;

    public static class MemoryStat extends Switch {
    }

    public boolean isMemoryStatEnabled() {
        MemoryStat memoryStat = this.memoryStat;
        if (memoryStat != null) {
            return memoryStat.isEnabled();
        }
        return false;
    }

    public String toString() {
        try {
            return AbstractC19397a.m62159c(this);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(TAG, e11, new Object[0]);
            return "";
        }
    }
}
