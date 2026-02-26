package p600s4;

import android.os.Build;
import androidx.work.AbstractC2995m;
import androidx.work.NetworkType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p543r4.C20652b;
import p615t4.AbstractC21745g;
import p667v4.C22387u;

/* renamed from: s4.f */
/* loaded from: classes.dex */
public final class C21421f extends AbstractC21418c {

    /* renamed from: f */
    public static final a f63412f = new a(null);

    /* renamed from: g */
    public static final String f63413g;

    /* renamed from: s4.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        String strM14049i = AbstractC2995m.m14049i("NetworkNotRoamingCtrlr");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f63413g = strM14049i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21421f(AbstractC21745g tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: b */
    public boolean mo68753b(C22387u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.f66487j.m13758d() == NetworkType.NOT_ROAMING;
    }

    @Override // p600s4.AbstractC21418c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean mo68754c(C20652b value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Build.VERSION.SDK_INT >= 24) {
            return (value.m66091a() && value.m66093c()) ? false : true;
        }
        AbstractC2995m.m14047e().mo14050a(f63413g, "Not-roaming network constraint is not supported before API 24, only checking for connected state.");
        return !value.m66091a();
    }
}
