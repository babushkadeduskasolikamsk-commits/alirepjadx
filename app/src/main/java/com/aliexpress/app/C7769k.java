package com.aliexpress.app;

import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import lr.C18979d;
import p035b7.AbstractC3320k;
import p035b7.C3314e;
import p035b7.C3317h;
import p242g7.AbstractC14769a;

/* renamed from: com.aliexpress.app.k */
/* loaded from: classes.dex */
public class C7769k implements C3314e.b {
    @Override // p035b7.C3314e.b
    /* renamed from: a */
    public void mo15022a(AbstractC3320k abstractC3320k, C3314e c3314e, C3317h.a aVar) {
        String strSubstring = TrackUtil.curPage;
        if (!TextUtils.isEmpty(strSubstring)) {
            if (strSubstring.length() > 100) {
                strSubstring = strSubstring.substring(0, 100);
            }
            String strM51924b = AbstractC14769a.m51924b(strSubstring);
            aVar.m15034b("p", strM51924b);
            aVar.m15034b("scenario", strM51924b);
        }
        if (C18979d.m60878f().m60880e() >= 0) {
            aVar.m15034b("ae_u_p_s", Integer.toString(C18979d.m60878f().m60880e()));
        }
    }
}
