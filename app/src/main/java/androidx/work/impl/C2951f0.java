package androidx.work.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p008a4.AbstractC0109b;
import p050c4.InterfaceC3594d;
import p697w4.AbstractC22655i;
import p697w4.C22660n;

/* renamed from: androidx.work.impl.f0 */
/* loaded from: classes.dex */
public final class C2951f0 extends AbstractC0109b {

    /* renamed from: c */
    public final Context f10708c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2951f0(Context context) {
        super(9, 10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10708c = context;
    }

    @Override // p008a4.AbstractC0109b
    /* renamed from: b */
    public void mo382b(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo12945B("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        C22660n.m72197c(this.f10708c, db2);
        AbstractC22655i.m72188c(this.f10708c, db2);
    }
}
