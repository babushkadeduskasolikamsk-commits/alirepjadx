package no;

import android.app.Activity;
import android.content.Intent;
import androidx.core.content.FileProvider;
import com.aliexpress.aer.core.mediapicker.InterfaceC4892e;
import com.aliexpress.aer.core.mediapicker.model.GalleryInput;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import p350k0.C17622e;

/* renamed from: no.b */
/* loaded from: classes4.dex */
public final class C19491b implements InterfaceC19490a {

    /* renamed from: a */
    public final InterfaceC18927a f57155a;

    /* renamed from: b */
    public final InterfaceC4892e f57156b;

    public C19491b(InterfaceC18927a activityNavigationHost, InterfaceC4892e mediaRequestLauncher) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(mediaRequestLauncher, "mediaRequestLauncher");
        this.f57155a = activityNavigationHost;
        this.f57156b = mediaRequestLauncher;
    }

    @Override // no.InterfaceC19490a
    /* renamed from: a */
    public void mo28871a(GalleryInput galleryInput) {
        Intrinsics.checkNotNullParameter(galleryInput, "galleryInput");
        this.f57156b.mo20358a(galleryInput);
    }

    @Override // no.InterfaceC19490a
    /* renamed from: b */
    public void mo28872b() {
        this.f57156b.mo20359b();
    }

    @Override // no.InterfaceC19490a
    /* renamed from: c */
    public void mo28873c(C17622e.d mediaType, boolean z11) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.f57156b.mo20360c(mediaType, z11);
    }

    /* renamed from: d */
    public void m62453d(File file, String mimeType) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Activity activityMo19378P1 = this.f57155a.mo19378P1();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(FileProvider.getUriForFile(activityMo19378P1, activityMo19378P1.getApplicationContext().getPackageName() + ".aer-in-app-browser.file-provider", file), mimeType);
        intent.addFlags(1);
        activityMo19378P1.startActivity(intent);
    }
}
