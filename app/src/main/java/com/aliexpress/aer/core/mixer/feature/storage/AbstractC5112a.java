package com.aliexpress.aer.core.mixer.feature.storage;

import android.support.v4.media.AbstractC0272a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.feature.storage.a */
/* loaded from: classes4.dex */
public abstract class AbstractC5112a implements InterfaceC5115d {

    /* renamed from: a */
    public final Set f17871a = new LinkedHashSet();

    /* renamed from: d */
    public final void m20944d(Set updateKeys) {
        Intrinsics.checkNotNullParameter(updateKeys, "updateKeys");
        if (updateKeys.isEmpty()) {
            return;
        }
        Iterator it = this.f17871a.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }
}
