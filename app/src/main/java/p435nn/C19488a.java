package p435nn;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC8447f;
import in.AbstractC15421a;
import kotlin.jvm.internal.Intrinsics;
import p533qv.InterfaceC20534i;
import s30.C21415i;

/* renamed from: nn.a */
/* loaded from: classes4.dex */
public final class C19488a implements InterfaceC8447f {

    /* renamed from: a */
    public final Bundle f57151a;

    /* renamed from: b */
    public final C21415i f57152b;

    public C19488a(Bundle bundle, C21415i crashlytics) {
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f57151a = bundle;
        this.f57152b = crashlytics;
    }

    /* renamed from: a */
    public final Uri m62449a(Bundle bundle) {
        Parcelable parcelable = bundle.getParcelable("imageurl");
        if (parcelable instanceof Uri) {
            return (Uri) parcelable;
        }
        return null;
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
        C21415i c21415i = this.f57152b;
        Bundle bundle = this.f57151a;
        AbstractC15421a.m53531a(c21415i, bundle != null ? m62449a(bundle) : null);
        return false;
    }
}
