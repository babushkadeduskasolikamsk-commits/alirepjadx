package p435nn;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC8447f;
import in.AbstractC15421a;
import kotlin.jvm.internal.Intrinsics;
import p533qv.InterfaceC20534i;
import s30.C21415i;

/* renamed from: nn.b */
/* loaded from: classes4.dex */
public final class C19489b implements InterfaceC8447f {

    /* renamed from: a */
    public final Intent f57153a;

    /* renamed from: b */
    public final C21415i f57154b;

    public C19489b(Intent intent, C21415i crashlytics) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f57153a = intent;
        this.f57154b = crashlytics;
    }

    /* renamed from: a */
    public final Uri m62451a(Intent intent) {
        Uri uri;
        String stringExtra = intent.getStringExtra("imageurl");
        return (stringExtra == null || (uri = Uri.parse(stringExtra)) == null) ? this.f57153a.getData() : uri;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo17584j(Bitmap resource, Object model, InterfaceC20534i interfaceC20534i, DataSource dataSource, boolean z11) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return false;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: c */
    public boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i target, boolean z11) {
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC15421a.m53531a(this.f57154b, m62451a(this.f57153a));
        return false;
    }
}
