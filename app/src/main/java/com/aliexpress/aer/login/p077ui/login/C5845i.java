package com.aliexpress.aer.login.p077ui.login;

import android.app.Activity;
import android.content.Context;
import com.alibaba.aliexpress.masonry.track.AbstractC4082a;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.mixer.p074ab.domain.AbstractC4944c;
import com.aliexpress.aer.core.mixer.p074ab.storage.InterfaceC4948c;
import com.aliexpress.aer.login.p077ui.AbstractC5793b;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p546r7.AbstractC20679a;

/* renamed from: com.aliexpress.aer.login.ui.login.i */
/* loaded from: classes4.dex */
public final class C5845i extends AbstractC5793b implements InterfaceC5844h {

    /* renamed from: a */
    public final Activity f19947a;

    /* renamed from: b */
    public final InterfaceC4948c f19948b;

    /* renamed from: c */
    public String f19949c;

    /* renamed from: d */
    public boolean f19950d;

    /* renamed from: e */
    public final InterfaceC4085d f19951e;

    /* renamed from: f */
    public C4086e f19952f;

    /* renamed from: com.aliexpress.aer.login.ui.login.i$a */
    public static final class a implements InterfaceC4085d {
        public a() {
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        /* renamed from: B0 */
        public String mo17154B0() {
            return "a2g2l";
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: H0 */
        public Map mo17146H0() {
            Map mapM20475b = AbstractC4944c.m20475b(C5845i.this.f19948b.get());
            mapM20475b.put(ShareConstants.SHARE_TITLE, C5845i.this.f19950d ? "relogin" : "login");
            return mapM20475b;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        /* renamed from: I0 */
        public /* synthetic */ boolean mo17155I0() {
            return AbstractC4084c.m17153c(this);
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: N1 */
        public Activity mo17147N1() {
            return C5845i.this.f19947a;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: S0 */
        public String mo17148S0() {
            if (AbstractC8194m.m30883d(C5845i.this.f19949c)) {
                mo17150w1();
            }
            return C5845i.this.f19949c;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        public String getPage() {
            return "AccountAccess";
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        public String getSPM_B() {
            return "account_access";
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: n1 */
        public /* synthetic */ Object mo17149n1() {
            return AbstractC4082a.m17145a(this);
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        public boolean needTrack() {
            return true;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        /* renamed from: r1 */
        public C4086e mo17156r1() {
            return C5845i.this.f19952f;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: w1 */
        public void mo17150w1() {
            Context applicationContext = C5845i.this.f19947a.getApplicationContext();
            C5845i c5845i = C5845i.this;
            String strM66168b = AbstractC20679a.m66168b(applicationContext);
            Intrinsics.checkNotNullExpressionValue(strM66168b, "getUuid(...)");
            c5845i.f19949c = strM66168b;
        }
    }

    public C5845i(Activity activity, InterfaceC4948c abValuesStorage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(abValuesStorage, "abValuesStorage");
        this.f19947a = activity;
        this.f19948b = abValuesStorage;
        this.f19949c = "";
        a aVar = new a();
        this.f19951e = aVar;
        this.f19952f = new C4086e(aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.login.InterfaceC5844h
    /* renamed from: Q */
    public void mo23500Q() {
        TrackUtil.onPageLeave(this.f19951e, false);
    }

    @Override // com.aliexpress.aer.login.p077ui.login.InterfaceC5844h
    /* renamed from: c */
    public void mo23501c(boolean z11) {
        this.f19950d = z11;
        InterfaceC4085d interfaceC4085d = this.f19951e;
        TrackUtil.onPageEnter(interfaceC4085d, false, interfaceC4085d.mo17146H0());
    }
}
