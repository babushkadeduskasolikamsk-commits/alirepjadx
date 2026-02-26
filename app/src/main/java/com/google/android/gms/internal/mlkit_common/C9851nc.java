package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.os.AbstractC1588f;
import androidx.core.os.C1591i;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.AbstractC12458c;
import com.google.mlkit.common.sdkinternal.C12461f;
import com.google.mlkit.common.sdkinternal.C12465j;
import com.google.mlkit.common.sdkinternal.ModelType;
import d00.C13901j;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.mlkit_common.nc */
/* loaded from: classes5.dex */
public final class C9851nc {

    /* renamed from: k */
    public static zzao f30041k;

    /* renamed from: l */
    public static final zzar f30042l = zzar.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a */
    public final String f30043a;

    /* renamed from: b */
    public final String f30044b;

    /* renamed from: c */
    public final InterfaceC9733fc f30045c;

    /* renamed from: d */
    public final C12465j f30046d;

    /* renamed from: e */
    public final Task f30047e;

    /* renamed from: f */
    public final Task f30048f;

    /* renamed from: g */
    public final String f30049g;

    /* renamed from: h */
    public final int f30050h;

    /* renamed from: i */
    public final Map f30051i = new HashMap();

    /* renamed from: j */
    public final Map f30052j = new HashMap();

    public C9851nc(Context context, final C12465j c12465j, InterfaceC9733fc interfaceC9733fc, String str) {
        this.f30043a = context.getPackageName();
        this.f30044b = AbstractC12458c.m44881a(context);
        this.f30046d = c12465j;
        this.f30045c = interfaceC9733fc;
        C9659ad.m36255a();
        this.f30049g = str;
        this.f30047e = C12461f.m44884b().m44888c(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.jc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f29918a.m36363a();
            }
        });
        C12461f c12461fM44884b = C12461f.m44884b();
        c12465j.getClass();
        this.f30048f = c12461fM44884b.m44888c(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.kc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return c12465j.m44903f();
            }
        });
        zzar zzarVar = f30042l;
        this.f30050h = zzarVar.containsKey(str) ? DynamiteModule.m34208b(context, (String) zzarVar.get(str)) : -1;
    }

    /* renamed from: h */
    public static synchronized zzao m36362h() {
        try {
            zzao zzaoVar = f30041k;
            if (zzaoVar != null) {
                return zzaoVar;
            }
            C1591i c1591iM7075a = AbstractC1588f.m7075a(Resources.getSystem().getConfiguration());
            C9810l c9810l = new C9810l();
            for (int i11 = 0; i11 < c1591iM7075a.m7089g(); i11++) {
                c9810l.m36354d(AbstractC12458c.m44882b(c1591iM7075a.m7087d(i11)));
            }
            zzao zzaoVarM36355e = c9810l.m36355e();
            f30041k = zzaoVarM36355e;
            return zzaoVarM36355e;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public final /* synthetic */ String m36363a() {
        return C13901j.m49311a().m49312b(this.f30049g);
    }

    /* renamed from: b */
    public final /* synthetic */ void m36364b(InterfaceC9718ec interfaceC9718ec, zzkc zzkcVar, String str) {
        interfaceC9718ec.mo36331a(zzkcVar);
        interfaceC9718ec.mo36333c(m36370i(interfaceC9718ec.mo36334d(), str));
        this.f30045c.mo36338a(interfaceC9718ec);
    }

    /* renamed from: c */
    public final /* synthetic */ void m36365c(InterfaceC9718ec interfaceC9718ec, AbstractC9879pc abstractC9879pc, RemoteModel remoteModel) {
        interfaceC9718ec.mo36331a(zzkc.MODEL_DOWNLOAD);
        interfaceC9718ec.mo36333c(m36370i(abstractC9879pc.mo36325e(), m36371j()));
        interfaceC9718ec.mo36335e(AbstractC10019zc.m36478a(remoteModel, this.f30046d, abstractC9879pc));
        this.f30045c.mo36338a(interfaceC9718ec);
    }

    /* renamed from: d */
    public final void m36366d(final InterfaceC9718ec interfaceC9718ec, final zzkc zzkcVar) {
        final String strM36371j = m36371j();
        C12461f.m44885e().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_common.lc
            @Override // java.lang.Runnable
            public final void run() {
                this.f29985a.m36364b(interfaceC9718ec, zzkcVar, strM36371j);
            }
        });
    }

    /* renamed from: e */
    public final void m36367e(InterfaceC9718ec interfaceC9718ec, RemoteModel remoteModel, boolean z11, int i11) {
        AbstractC9865oc abstractC9865ocM36378h = AbstractC9879pc.m36378h();
        abstractC9865ocM36378h.mo36290f(false);
        abstractC9865ocM36378h.mo36288d(remoteModel.getModelType());
        abstractC9865ocM36378h.mo36285a(zzkh.FAILED);
        abstractC9865ocM36378h.mo36286b(zzkb.DOWNLOAD_FAILED);
        abstractC9865ocM36378h.mo36287c(i11);
        m36369g(interfaceC9718ec, remoteModel, abstractC9865ocM36378h.mo36291g());
    }

    /* renamed from: f */
    public final void m36368f(InterfaceC9718ec interfaceC9718ec, RemoteModel remoteModel, zzkb zzkbVar, boolean z11, ModelType modelType, zzkh zzkhVar) {
        AbstractC9865oc abstractC9865ocM36378h = AbstractC9879pc.m36378h();
        abstractC9865ocM36378h.mo36290f(z11);
        abstractC9865ocM36378h.mo36288d(modelType);
        abstractC9865ocM36378h.mo36286b(zzkbVar);
        abstractC9865ocM36378h.mo36285a(zzkhVar);
        m36369g(interfaceC9718ec, remoteModel, abstractC9865ocM36378h.mo36291g());
    }

    /* renamed from: g */
    public final void m36369g(final InterfaceC9718ec interfaceC9718ec, final RemoteModel remoteModel, final AbstractC9879pc abstractC9879pc) {
        C12461f.m44885e().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_common.mc
            @Override // java.lang.Runnable
            public final void run() {
                this.f30018a.m36365c(interfaceC9718ec, abstractC9879pc, remoteModel);
            }
        });
    }

    /* renamed from: i */
    public final C9672bb m36370i(String str, String str2) {
        C9672bb c9672bb = new C9672bb();
        c9672bb.m36273b(this.f30043a);
        c9672bb.m36274c(this.f30044b);
        c9672bb.m36279h(m36362h());
        c9672bb.m36278g(Boolean.TRUE);
        c9672bb.m36283l(str);
        c9672bb.m36281j(str2);
        c9672bb.m36280i(this.f30048f.mo37733q() ? (String) this.f30048f.mo37729m() : this.f30046d.m44903f());
        c9672bb.m36275d(10);
        c9672bb.m36282k(Integer.valueOf(this.f30050h));
        return c9672bb;
    }

    /* renamed from: j */
    public final String m36371j() {
        return this.f30047e.mo37733q() ? (String) this.f30047e.mo37729m() : C13901j.m49311a().m49312b(this.f30049g);
    }
}
