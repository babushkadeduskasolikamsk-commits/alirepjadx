package p600s4;

import android.os.Build;
import androidx.work.AbstractC2995m;
import androidx.work.NetworkType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p543r4.C20652b;
import p615t4.AbstractC21745g;
import p667v4.C22387u;

/* renamed from: s4.e */
/* loaded from: classes.dex */
public final class C21420e extends AbstractC21418c {

    /* renamed from: f */
    public static final a f63410f = new a(null);

    /* renamed from: g */
    public static final String f63411g;

    /* renamed from: s4.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        String strM14049i = AbstractC2995m.m14049i("NetworkMeteredCtrlr");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"NetworkMeteredCtrlr\")");
        f63411g = strM14049i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21420e(AbstractC21745g tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: b */
    public boolean mo68753b(C22387u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.f66487j.m13758d() == NetworkType.METERED;
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean mo68754c(C20652b value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Build.VERSION.SDK_INT >= 26) {
            return (value.m66091a() && value.m66092b()) ? false : true;
        }
        AbstractC2995m.m14047e().mo14050a(f63411g, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !value.m66091a();
    }
}
