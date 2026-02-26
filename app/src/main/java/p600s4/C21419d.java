package p600s4;

import android.os.Build;
import androidx.work.NetworkType;
import kotlin.jvm.internal.Intrinsics;
import p543r4.C20652b;
import p615t4.AbstractC21745g;
import p667v4.C22387u;

/* renamed from: s4.d */
/* loaded from: classes.dex */
public final class C21419d extends AbstractC21418c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21419d(AbstractC21745g tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: b */
    public boolean mo68753b(C22387u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.f66487j.m13758d() == NetworkType.CONNECTED;
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean mo68754c(C20652b value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return Build.VERSION.SDK_INT >= 26 ? (value.m66091a() && value.m66094d()) ? false : true : !value.m66091a();
    }
}
