package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import java.util.Map;

/* renamed from: com.google.common.collect.w */
/* loaded from: classes5.dex */
public abstract class AbstractC11629w extends AbstractC11635z implements Map.Entry {
    /* renamed from: b */
    public abstract Map.Entry mo40767b();

    public boolean equals(Object obj) {
        return mo40767b().equals(obj);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return mo40767b().getKey();
    }

    public Object getValue() {
        return mo40767b().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return mo40767b().hashCode();
    }

    public Object setValue(Object obj) {
        return mo40767b().setValue(obj);
    }

    public boolean standardEquals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (AbstractC11264l.m40589a(getKey(), entry.getKey()) && AbstractC11264l.m40589a(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }
}
