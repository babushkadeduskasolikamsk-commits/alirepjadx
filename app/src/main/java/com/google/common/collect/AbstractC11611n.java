package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.common.collect.n */
/* loaded from: classes5.dex */
public abstract class AbstractC11611n {
    /* renamed from: a */
    public static boolean m41495a(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static StringBuilder m41496b(int i11) {
        AbstractC11609m.m41460b(i11, "size");
        return new StringBuilder((int) Math.min(i11 * 8, 1073741824L));
    }

    /* renamed from: c */
    public static boolean m41497c(Collection collection, Object obj) {
        AbstractC11267o.m40615p(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m41498d(Collection collection, Object obj) {
        AbstractC11267o.m40615p(collection);
        try {
            return collection.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static String m41499e(Collection collection) {
        StringBuilder sbM41496b = m41496b(collection.size());
        sbM41496b.append('[');
        boolean z11 = true;
        for (Object obj : collection) {
            if (!z11) {
                sbM41496b.append(AVFSCacheConstants.COMMA_SEP);
            }
            if (obj == collection) {
                sbM41496b.append("(this Collection)");
            } else {
                sbM41496b.append(obj);
            }
            z11 = false;
        }
        sbM41496b.append(']');
        return sbM41496b.toString();
    }
}
