package p151d9;

import android.text.TextUtils;
import com.p118ta.utdid2.device.UTDevice;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: d9.d */
/* loaded from: classes4.dex */
public class C13989d implements C23353d.a {

    /* renamed from: a */
    public int f41489a = 0;

    public C13989d() {
        m49533c(C23353d.m73898h().m73902g("sample_ipv6"));
    }

    /* renamed from: c */
    private void m49533c(String str) {
        AbstractC17461k.m57049f("SampleIpv6Listener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f41489a = Integer.parseInt(str);
        } catch (Exception unused) {
            this.f41489a = 0;
        }
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        m49533c(str2);
    }

    /* renamed from: b */
    public boolean m49534b() {
        String utdid = UTDevice.getUtdid(C23156d.m73331o().m73373k());
        if (utdid != null && !utdid.equals("ffffffffffffffffffffffff")) {
            int iAbs = Math.abs(AbstractC17472v.m57096d(utdid));
            AbstractC17461k.m57049f("SampleIpv6Listener", "hashcode", Integer.valueOf(iAbs), "sample", Integer.valueOf(this.f41489a));
            if (iAbs % 10000 < this.f41489a) {
                return true;
            }
        }
        return false;
    }
}
