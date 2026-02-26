package p367kl;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import p015ab.C0170f;
import p337jl.C17527a;

/* renamed from: kl.b */
/* loaded from: classes.dex */
public final class C17799b implements InterfaceC17798a {

    /* renamed from: a */
    public final SharedPreferences f53120a;

    public C17799b() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        this.f53120a = new C17527a(contextM30717b).m57261a();
    }

    @Override // p367kl.InterfaceC17798a
    /* renamed from: a */
    public synchronized void mo57968a(SnsLoginInfo snsLoginInfo) {
        Intrinsics.checkNotNullParameter(snsLoginInfo, "snsLoginInfo");
        C0170f.f416g.m586b().m580w(null, snsLoginInfo);
        C7039f.f22165a.m26854n();
    }

    @Override // p367kl.InterfaceC17798a
    /* renamed from: b */
    public void mo57969b(String str) {
        this.f53120a.edit().putString("encrypted_tracker_context", str).apply();
    }

    @Override // p367kl.InterfaceC17798a
    /* renamed from: c */
    public void mo57970c(UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        C0170f.f416g.m586b().m582y(userInfo);
        C7039f.f22165a.m26854n();
    }

    @Override // p367kl.InterfaceC17798a
    /* renamed from: d */
    public LoginInfo mo57971d() {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(C0170f.f416g.m586b().m567h());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (LoginInfo) objM74317constructorimpl;
    }

    @Override // p367kl.InterfaceC17798a
    /* renamed from: e */
    public String mo57972e() {
        return this.f53120a.getString("encrypted_tracker_context", null);
    }

    @Override // p367kl.InterfaceC17798a
    /* renamed from: f */
    public void mo57973f(SafeAuthLoginInfo authLoginInfo) {
        Intrinsics.checkNotNullParameter(authLoginInfo, "authLoginInfo");
        C0170f.f416g.m586b().m575q(authLoginInfo);
    }
}
