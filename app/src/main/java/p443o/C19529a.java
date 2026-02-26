package p443o;

import android.text.TextUtils;
import com.taobao.orange.OConstant;
import p142d0.AbstractC13873f;
import p235g0.AbstractC14671l;
import p317j0.C17378k;
import p317j0.InterfaceC17370c;

/* renamed from: o.a */
/* loaded from: classes3.dex */
public class C19529a extends AbstractC13873f {
    @Override // p142d0.AbstractC13873f
    /* renamed from: d */
    public C17378k mo49187d(InterfaceC17370c interfaceC17370c, String str) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVSecurityFilter", "WVSecurityFilter shouldInterceptRequest url =" + str);
        }
        return (TextUtils.isEmpty(str) || str.length() <= 6 || !str.substring(0, 7).toLowerCase().startsWith("file://")) ? super.mo49187d(interfaceC17370c, str) : new C17378k("", OConstant.UTF_8, null, null);
    }
}
