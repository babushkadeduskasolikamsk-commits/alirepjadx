package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.LinkedList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.qn */
/* loaded from: classes6.dex */
public final class C16541qn implements InterfaceC16566rn {
    @Override // io.appmetrica.analytics.impl.InterfaceC16566rn
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16516pn mo53754a(@Nullable List<C16516pn> list) {
        LinkedList linkedList = new LinkedList();
        boolean z11 = true;
        for (C16516pn c16516pn : list) {
            if (!c16516pn.f48365a) {
                linkedList.add(c16516pn.f48366b);
                z11 = false;
            }
        }
        return z11 ? new C16516pn(this, true, "") : new C16516pn(this, false, TextUtils.join(AVFSCacheConstants.COMMA_SEP, linkedList));
    }
}
