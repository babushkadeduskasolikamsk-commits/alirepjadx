package com.aliexpress.aer.inappupdate.dialog;

import android.content.Context;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.inappupdate.data.Update;
import com.aliexpress.aer.install.source.service.C5575a;
import com.google.android.play.core.appupdate.InterfaceC11126b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import p272hj.C15150b;
import p272hj.InterfaceC15149a;
import p300ij.InterfaceC15405b;
import p483p3.AbstractC20042a;

/* loaded from: classes4.dex */
public final class AppUpdateDialogViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final Update f18999d;

    /* renamed from: e */
    public final InterfaceC15405b f19000e;

    /* renamed from: f */
    public final InterfaceC15149a f19001f;

    /* renamed from: g */
    public final InterfaceC18210g f19002g;

    /* renamed from: h */
    public final InterfaceC18294d f19003h;

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$a */
    public static final class C5558a implements C2169q0.b {

        /* renamed from: a */
        public final Update f19004a;

        /* renamed from: b */
        public final Context f19005b;

        /* renamed from: c */
        public final InterfaceC11126b f19006c;

        public C5558a(Update update, Context context, InterfaceC11126b appUpdateManager) {
            Intrinsics.checkNotNullParameter(update, "update");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appUpdateManager, "appUpdateManager");
            this.f19004a = update;
            this.f19005b = context;
            this.f19006c = appUpdateManager;
        }

        @Override // androidx.view.C2169q0.b
        public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
            return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new AppUpdateDialogViewModel(this.f19004a, new C5575a(this.f19005b), new C15150b(this.f19006c));
        }
    }

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$b */
    public /* synthetic */ class C5559b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19007a;

        static {
            int[] iArr = new int[Update.values().length];
            try {
                iArr[Update.FORCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Update.SOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19007a = iArr;
        }
    }

    public AppUpdateDialogViewModel(Update update, InterfaceC15405b systemDataProvider, InterfaceC15149a appUpdatesManager) {
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(systemDataProvider, "systemDataProvider");
        Intrinsics.checkNotNullParameter(appUpdatesManager, "appUpdatesManager");
        this.f18999d = update;
        this.f19000e = systemDataProvider;
        this.f19001f = appUpdatesManager;
        InterfaceC18210g interfaceC18210gM58545b = AbstractC18212i.m58545b(-2, null, null, 6, null);
        this.f19002g = interfaceC18210gM58545b;
        this.f19003h = AbstractC18300f.m58802Z(interfaceC18210gM58545b);
    }

    /* renamed from: U */
    public final InterfaceC18294d m22401U() {
        return this.f19003h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        if (r2.mo11151B(r3, r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008e, code lost:
    
        if (r7.mo11151B(r2, r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m22402V(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startGoogleUpdate$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startGoogleUpdate$1 r0 = (com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startGoogleUpdate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startGoogleUpdate$1 r0 = new com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startGoogleUpdate$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r7)
            goto L91
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7d
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L3f:
            kotlin.ResultKt.throwOnFailure(r7)
            hj.a r7 = r6.f19001f
            r0.label = r5
            java.lang.Object r7 = r7.mo52885a(r0)
            if (r7 != r1) goto L4d
            goto L90
        L4d:
            com.google.android.play.core.appupdate.a r7 = (com.google.android.play.core.appupdate.C11124a) r7
            if (r7 == 0) goto L80
            int r2 = r7.m40386b()
            if (r2 != r4) goto L80
            com.aliexpress.aer.inappupdate.data.Update r2 = r6.f18999d
            int[] r3 = com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel.C5559b.f19007a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            if (r2 == r5) goto L6d
            if (r2 != r4) goto L67
            r5 = 0
            goto L6d
        L67:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L6d:
            kotlinx.coroutines.channels.g r2 = r6.f19002g
            com.aliexpress.aer.inappupdate.dialog.k$c r3 = new com.aliexpress.aer.inappupdate.dialog.k$c
            r3.<init>(r7, r5)
            r0.label = r4
            java.lang.Object r7 = r2.mo11151B(r3, r0)
            if (r7 != r1) goto L7d
            goto L90
        L7d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L80:
            kotlinx.coroutines.channels.g r7 = r6.f19002g
            com.aliexpress.aer.inappupdate.dialog.k$d r2 = new com.aliexpress.aer.inappupdate.dialog.k$d
            r4 = 0
            r2.<init>(r4, r4, r3, r4)
            r0.label = r3
            java.lang.Object r7 = r7.mo11151B(r2, r0)
            if (r7 != r1) goto L91
        L90:
            return r1
        L91:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel.m22402V(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: W */
    public final InterfaceC18512v1 m22403W() {
        return AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new AppUpdateDialogViewModel$startUpdate$1(this, null), 3, null);
    }
}
