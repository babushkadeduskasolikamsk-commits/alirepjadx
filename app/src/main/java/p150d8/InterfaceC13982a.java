package p150d8;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import java.io.File;
import p211f8.InterfaceC14452a;

/* renamed from: d8.a */
/* loaded from: classes4.dex */
public interface InterfaceC13982a {
    /* renamed from: a */
    boolean mo49507a(String str, File file);

    /* renamed from: b */
    void mo49508b(boolean z11);

    /* renamed from: c */
    void mo49509c(ImageView imageView, RequestParams requestParams);

    /* renamed from: d */
    void mo49510d(NetworkSpeed networkSpeed);

    /* renamed from: e */
    void mo49511e(InterfaceC14452a interfaceC14452a);

    /* renamed from: f */
    void mo49512f(ImageView imageView);

    /* renamed from: g */
    void mo49513g(boolean z11);

    /* renamed from: h */
    void mo49514h(boolean z11);

    /* renamed from: i */
    void mo49515i(Bitmap.Config config);

    /* renamed from: j */
    void mo49516j(int i11);

    /* renamed from: k */
    boolean mo49517k();

    /* renamed from: l */
    void mo49518l();

    /* renamed from: m */
    void mo49519m(boolean z11);

    void onLowMemory();
}
