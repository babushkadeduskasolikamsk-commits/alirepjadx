package gi;

import android.app.Activity;
import com.alibaba.aliexpress.masonry.track.AbstractC4082a;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.aliexpress.service.app.AbstractC8160a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p546r7.AbstractC20679a;

/* renamed from: gi.a */
/* loaded from: classes4.dex */
public final class C14874a implements InterfaceC4085d {

    /* renamed from: a */
    public final Activity f43986a;

    /* renamed from: b */
    public boolean f43987b;

    /* renamed from: c */
    public String f43988c;

    /* renamed from: d */
    public String f43989d;

    /* renamed from: e */
    public String f43990e;

    /* renamed from: f */
    public final Map f43991f;

    /* renamed from: g */
    public final C4086e f43992g;

    public C14874a(Activity hostActivity, boolean z11, String str, String str2, String str3, Map map) {
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        this.f43986a = hostActivity;
        this.f43987b = z11;
        this.f43988c = str;
        this.f43989d = str2;
        this.f43990e = str3;
        this.f43991f = map;
        this.f43992g = new C4086e(this);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: B0 */
    public String mo17154B0() {
        return "a2g2l";
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        return this.f43991f;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: I0 */
    public /* synthetic */ boolean mo17155I0() {
        return AbstractC4084c.m17153c(this);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: N1 */
    public Activity mo17147N1() {
        return this.f43986a;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: S0 */
    public String mo17148S0() {
        if (this.f43990e == null) {
            mo17150w1();
        }
        String str = this.f43990e;
        return str == null ? "" : str;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return this.f43989d;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return this.f43988c;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: n1 */
    public /* synthetic */ Object mo17149n1() {
        return AbstractC4082a.m17145a(this);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return this.f43987b;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: r1 */
    public C4086e mo17156r1() {
        return this.f43992g;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: w1 */
    public void mo17150w1() {
        this.f43990e = AbstractC20679a.m66168b(AbstractC8160a.m30717b());
    }

    public /* synthetic */ C14874a(Activity activity, boolean z11, String str, String str2, String str3, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : map);
    }
}
