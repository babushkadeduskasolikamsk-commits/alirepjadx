package com.aliexpress.aer.core.mediapicker.presentation.p073v3;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.InterfaceC2069l0;
import com.aliexpress.aer.core.localization.LocaleActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import va0.AbstractC22453h;
import va0.C22471z;
import zd0.C23396b;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/presentation/v3/MediaPickerActivityV3;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "F", "Lkotlin/Lazy;", "p2", "()Ljava/lang/String;", "mixerId", "G", "a", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMediaPickerActivityV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPickerActivityV3.kt\ncom/aliexpress/aer/core/mediapicker/presentation/v3/MediaPickerActivityV3\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,46:1\n29#2,3:47\n*S KotlinDebug\n*F\n+ 1 MediaPickerActivityV3.kt\ncom/aliexpress/aer/core/mediapicker/presentation/v3/MediaPickerActivityV3\n*L\n25#1:47,3\n*E\n"})
/* loaded from: classes4.dex */
public final class MediaPickerActivityV3 extends LocaleActivity {

    /* renamed from: F, reason: from kotlin metadata */
    public final Lazy mixerId;

    public MediaPickerActivityV3() {
        super(0, 1, null);
        this.mixerId = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v3.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaPickerActivityV3.m20414q2(this.f17452a);
            }
        });
    }

    /* renamed from: p2 */
    private final String m20413p2() {
        return (String) this.mixerId.getValue();
    }

    /* renamed from: q2 */
    public static final String m20414q2(MediaPickerActivityV3 mediaPickerActivityV3) {
        Intent intent = mediaPickerActivityV3.getIntent();
        if (intent != null) {
            return intent.getStringExtra("mixerId");
        }
        return null;
    }

    /* renamed from: r2 */
    public static final void m20415r2(MediaPickerActivityV3 mediaPickerActivityV3, String str, Bundle result) {
        String string;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(result, "result");
        String strM20413p2 = mediaPickerActivityV3.m20413p2();
        if (strM20413p2 != null && (string = result.getString("pickedMediaFile")) != null) {
            C23396b c23396b = new C23396b(strM20413p2);
            C22471z c22471z = new C22471z();
            AbstractC22453h.m71697c(c22471z, "filePath", string);
            Unit unit = Unit.INSTANCE;
            C23396b.m74045g(c23396b, "mixer.filePicked", c22471z.m71745a(), null, 4, null);
        }
        mediaPickerActivityV3.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m9661l1().m9715I1("mediaRequest", this, new InterfaceC2069l0() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v3.a
            @Override // androidx.fragment.app.InterfaceC2069l0
            /* renamed from: a */
            public final void mo9842a(String str, Bundle bundle) {
                MediaPickerActivityV3.m20415r2(this.f17451a, str, bundle);
            }
        });
        if (savedInstanceState == null) {
            MediaPickerBottomSheetFragmentV3.INSTANCE.m20434a().mo75d5(m9661l1(), null);
        }
    }
}
