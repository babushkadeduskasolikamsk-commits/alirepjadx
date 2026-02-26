package p776yb;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.mailru.MailruUserPlugin;
import p513qb.InterfaceC20440b;

/* renamed from: yb.b */
/* loaded from: classes4.dex */
public final /* synthetic */ class C23173b implements InterfaceC20440b {
    @Override // p513qb.InterfaceC20440b
    /* renamed from: a */
    public final void mo596a(Object obj) {
        MailruUserPlugin.onSnsAuthFailed((SnsAuthErrorInfo) obj);
    }
}
