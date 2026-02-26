package p769y4;

import android.os.Build;
import androidx.work.AbstractC2995m;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p667v4.AbstractC22390x;
import p667v4.C22375i;
import p667v4.C22387u;
import p667v4.InterfaceC22376j;
import p667v4.InterfaceC22381o;
import p667v4.InterfaceC22392z;

/* renamed from: y4.d */
/* loaded from: classes3.dex */
public abstract class AbstractC23136d {

    /* renamed from: a */
    public static final String f68608a;

    static {
        String strM14049i = AbstractC2995m.m14049i("DiagnosticsWrkr");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f68608a = strM14049i;
    }

    /* renamed from: c */
    public static final String m73263c(C22387u c22387u, String str, Integer num, String str2) {
        return '\n' + c22387u.f66478a + "\t " + c22387u.f66480c + "\t " + num + "\t " + c22387u.f66479b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* renamed from: d */
    public static final String m73264d(InterfaceC22381o interfaceC22381o, InterfaceC22392z interfaceC22392z, InterfaceC22376j interfaceC22376j, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n Id \t Class Name\t " + (Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id") + "\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C22387u c22387u = (C22387u) it.next();
            C22375i c22375iMo71315e = interfaceC22376j.mo71315e(AbstractC22390x.m71375a(c22387u));
            sb2.append(m73263c(c22387u, CollectionsKt.joinToString$default(interfaceC22381o.mo71328b(c22387u.f66478a), ",", null, null, 0, null, null, 62, null), c22375iMo71315e != null ? Integer.valueOf(c22375iMo71315e.f66451c) : null, CollectionsKt.joinToString$default(interfaceC22392z.mo71282a(c22387u.f66478a), ",", null, null, 0, null, null, 62, null)));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
