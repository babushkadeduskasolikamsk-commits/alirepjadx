package p615t4;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p732x4.InterfaceC22905c;

/* renamed from: t4.n */
/* loaded from: classes.dex */
public final class C21752n {

    /* renamed from: a */
    public final AbstractC21745g f64175a;

    /* renamed from: b */
    public final C21741c f64176b;

    /* renamed from: c */
    public final AbstractC21745g f64177c;

    /* renamed from: d */
    public final AbstractC21745g f64178d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21752n(Context context, InterfaceC22905c taskExecutor) {
        this(context, taskExecutor, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
    }

    /* renamed from: a */
    public final AbstractC21745g m69588a() {
        return this.f64175a;
    }

    /* renamed from: b */
    public final C21741c m69589b() {
        return this.f64176b;
    }

    /* renamed from: c */
    public final AbstractC21745g m69590c() {
        return this.f64177c;
    }

    /* renamed from: d */
    public final AbstractC21745g m69591d() {
        return this.f64178d;
    }

    public C21752n(Context context, InterfaceC22905c taskExecutor, AbstractC21745g batteryChargingTracker, C21741c batteryNotLowTracker, AbstractC21745g networkStateTracker, AbstractC21745g storageNotLowTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(networkStateTracker, "networkStateTracker");
        Intrinsics.checkNotNullParameter(storageNotLowTracker, "storageNotLowTracker");
        this.f64175a = batteryChargingTracker;
        this.f64176b = batteryNotLowTracker;
        this.f64177c = networkStateTracker;
        this.f64178d = storageNotLowTracker;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ C21752n(android.content.Context r8, p732x4.InterfaceC22905c r9, p615t4.AbstractC21745g r10, p615t4.C21741c r11, p615t4.AbstractC21745g r12, p615t4.AbstractC21745g r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r7 = this;
            r0 = r14 & 4
            java.lang.String r1 = "context.applicationContext"
            if (r0 == 0) goto L14
            t4.a r0 = new t4.a
            android.content.Context r3 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            r0.<init>(r3, r9)
            r3 = r0
            goto L15
        L14:
            r3 = r10
        L15:
            r0 = r14 & 8
            if (r0 == 0) goto L27
            t4.c r0 = new t4.c
            android.content.Context r4 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            r0.<init>(r4, r9)
            r4 = r0
            goto L28
        L27:
            r4 = r11
        L28:
            r0 = r14 & 16
            if (r0 == 0) goto L39
            android.content.Context r0 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            t4.g r0 = p615t4.AbstractC21748j.m69581a(r0, r9)
            r5 = r0
            goto L3a
        L39:
            r5 = r12
        L3a:
            r0 = r14 & 32
            if (r0 == 0) goto L4f
            t4.l r0 = new t4.l
            android.content.Context r6 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            r0.<init>(r6, r9)
            r6 = r0
            r1 = r8
            r2 = r9
            r0 = r7
            goto L53
        L4f:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
        L53:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p615t4.C21752n.<init>(android.content.Context, x4.c, t4.g, t4.c, t4.g, t4.g, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
