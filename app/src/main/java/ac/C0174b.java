package ac;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.tiktok.TiktokUserPlugin;
import p513qb.InterfaceC20440b;

/* renamed from: ac.b */
/* loaded from: classes4.dex */
public final /* synthetic */ class C0174b implements InterfaceC20440b {
    @Override // p513qb.InterfaceC20440b
    /* renamed from: a */
    public final void mo596a(Object obj) {
        TiktokUserPlugin.onSnsAuthFailedCallback((SnsAuthErrorInfo) obj);
    }
}
