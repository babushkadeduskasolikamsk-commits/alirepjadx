package p749xl;

import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import kotlin.jvm.internal.Intrinsics;
import p670v7.C22424e;

/* renamed from: xl.a */
/* loaded from: classes4.dex */
public abstract class AbstractC23017a {
    /* renamed from: a */
    public static final void m72904a(ImageView imageView, String url) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        C22424e.m71564s().m71566B(imageView, RequestParams.m17213m().m17221H(true).m17251f0(url));
    }
}
