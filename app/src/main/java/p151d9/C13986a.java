package p151d9;

import android.text.TextUtils;
import p326j9.AbstractC17461k;
import p808z8.C23353d;

/* renamed from: d9.a */
/* loaded from: classes4.dex */
public class C13986a implements C23353d.a {

    /* renamed from: a */
    public boolean f41485a = false;

    public C13986a() {
        m49523c(C23353d.m73898h().m73902g("close_detect_ipv6"));
    }

    /* renamed from: c */
    private void m49523c(String str) {
        AbstractC17461k.m57049f("CloseDetectIpv6Listener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("1".equalsIgnoreCase(str)) {
            this.f41485a = true;
        } else {
            this.f41485a = false;
        }
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        m49523c(str2);
    }

    /* renamed from: b */
    public boolean m49525b() {
        return this.f41485a;
    }
}
