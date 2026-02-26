package db0;

import ab0.C0172a;
import android.text.TextUtils;
import bb0.InterfaceC3343b;
import mtopsdk.mtop.util.C19231e;
import sb0.InterfaceC21504a;
import yb0.C23175a;

/* renamed from: db0.c */
/* loaded from: classes3.dex */
public class C14006c implements InterfaceC3343b {

    /* renamed from: a */
    public InterfaceC21504a f41512a;

    public C14006c(InterfaceC21504a interfaceC21504a) {
        this.f41512a = interfaceC21504a;
    }

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        C23175a c23175aMo69020a = this.f41512a.mo69020a(c0172a);
        C19231e c19231e = c0172a.f435g;
        c23175aMo69020a.f68805q = c19231e.f56261v0;
        c23175aMo69020a.f68806r = c19231e.f56263w0;
        String strM61702r = c19231e.m61702r();
        if (!TextUtils.isEmpty(strM61702r)) {
            c23175aMo69020a.f68791c.put("c-launch-info", strM61702r);
        }
        c0172a.f439k = c23175aMo69020a;
        c0172a.f435g.f56265x0 = c23175aMo69020a.f68789a;
        return "CONTINUE";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.NetworkConvertBeforeFilter";
    }
}
