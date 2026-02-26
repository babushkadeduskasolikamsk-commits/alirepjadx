package p600s4;

import kotlin.jvm.internal.Intrinsics;
import p615t4.AbstractC21745g;
import p667v4.C22387u;

/* renamed from: s4.a */
/* loaded from: classes.dex */
public final class C21416a extends AbstractC21418c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21416a(AbstractC21745g tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: b */
    public boolean mo68753b(C22387u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.f66487j.m13761g();
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo68754c(Object obj) {
        return m68755i(((Boolean) obj).booleanValue());
    }

    /* renamed from: i */
    public boolean m68755i(boolean z11) {
        return !z11;
    }
}
