package com.aliexpress.aer.core.mediapicker.presentation;

import android.content.Intent;
import android.os.Bundle;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.aer.core.mediapicker.AbstractC4934r;
import com.aliexpress.aer.core.mediapicker.ExtensionsKt;
import com.aliexpress.aer.core.mediapicker.InterfaceC4891d;
import com.aliexpress.aer.core.mediapicker.InterfaceC4892e;
import com.aliexpress.aer.core.mediapicker.InterfaceC4902o;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaInputType;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.core.mediapicker.presentation.MediaPickerActivity;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import va0.AbstractC22453h;
import va0.C22471z;
import zd0.C23396b;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/presentation/MediaPickerActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lcom/aliexpress/aer/core/mediapicker/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "F", "Lkotlin/Lazy;", "p2", "()Ljava/lang/String;", "mixerId", "Lcom/aliexpress/aer/core/mediapicker/e;", "G", "Lcom/aliexpress/aer/core/mediapicker/e;", "j0", "()Lcom/aliexpress/aer/core/mediapicker/e;", "mediaRequestLauncher", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMediaPickerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPickerActivity.kt\ncom/aliexpress/aer/core/mediapicker/presentation/MediaPickerActivity\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,46:1\n29#2,3:47\n*S KotlinDebug\n*F\n+ 1 MediaPickerActivity.kt\ncom/aliexpress/aer/core/mediapicker/presentation/MediaPickerActivity\n*L\n26#1:47,3\n*E\n"})
/* loaded from: classes4.dex */
public final class MediaPickerActivity extends LocaleActivity implements InterfaceC4891d {

    /* renamed from: F, reason: from kotlin metadata */
    public final Lazy mixerId;

    /* renamed from: G, reason: from kotlin metadata */
    public final InterfaceC4892e mediaRequestLauncher;

    public MediaPickerActivity() {
        super(AbstractC4934r.f17478b);
        this.mixerId = LazyKt.lazy(new Function0() { // from class: yf.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaPickerActivity.m20385r2(this.f69155a);
            }
        });
        this.mediaRequestLauncher = ExtensionsKt.m20353j(this, new InterfaceC4902o() { // from class: yf.b
            @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4902o
            /* renamed from: u */
            public final void mo20381u(MediaResult mediaResult) {
                MediaPickerActivity.m20384q2(this.f69156a, mediaResult);
            }
        });
    }

    /* renamed from: q2 */
    public static final void m20384q2(MediaPickerActivity mediaPickerActivity, MediaResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof MediaResult.Success) {
            MediaResult.Success success = (MediaResult.Success) result;
            if (!success.getFiles().isEmpty()) {
                C23396b c23396b = new C23396b(mediaPickerActivity.m20386p2());
                C22471z c22471z = new C22471z();
                AbstractC22453h.m71697c(c22471z, "filePath", ((MediaFile) CollectionsKt.first((List) success.getFiles())).getFile().getPath());
                Unit unit = Unit.INSTANCE;
                C23396b.m74045g(c23396b, "mixer.filePicked", c22471z.m71745a(), null, 4, null);
            }
        }
        mediaPickerActivity.finish();
    }

    /* renamed from: r2 */
    public static final String m20385r2(MediaPickerActivity mediaPickerActivity) {
        String stringExtra;
        Intent intent = mediaPickerActivity.getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("mixerId")) == null) ? "" : stringExtra;
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4891d
    /* renamed from: j0, reason: from getter */
    public InterfaceC4892e getMediaRequestLauncher() {
        return this.mediaRequestLauncher;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            ExtensionsKt.m20348e(this, this, CollectionsKt.listOf(MediaInputType.IMAGE), false, null, 12, null).mo75d5(m9661l1(), "PhotoSelectorPopup");
        }
    }

    /* renamed from: p2 */
    public final String m20386p2() {
        return (String) this.mixerId.getValue();
    }
}
