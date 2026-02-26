package p295ib;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import kotlin.Metadata;
import org.android.agoo.message.MessageService;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\r¨\u0006\u0012"}, m57991d2 = {"Lib/a;", "Lcom/alibaba/aliexpress/gundam/ocean/netscene/GdmOceanNetScene;", "Lcom/alibaba/sky/auth/user/pojo/AuthInfo;", "<init>", "()V", "", "checkLogin", "()Z", "needToken", "", "refreshToken", "", "d", "(Ljava/lang/String;)V", "memberSeq", "c", "appkey", "b", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: ib.a */
/* loaded from: classes4.dex */
public final class C15349a extends GdmOceanNetScene<AuthInfo> {
    public C15349a() {
        super("askAccessToken", "member.askAccessToken", MessageService.MSG_DB_COMPLETE, "POST");
    }

    /* renamed from: b */
    public final void m53396b(@Nullable String appkey) {
        putRequest("appkey", appkey);
    }

    /* renamed from: c */
    public final void m53397c(@Nullable String memberSeq) {
        putRequest("memberSeq", memberSeq);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return true;
    }

    /* renamed from: d */
    public final void m53398d(@Nullable String refreshToken) {
        putRequest("refreshToken", refreshToken);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return false;
    }
}
