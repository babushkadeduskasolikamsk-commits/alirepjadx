package com.aliexpress.aer.search.image;

import android.os.Bundle;
import android.widget.Toast;
import androidx.camera.core.CameraSelector;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/MainCameraActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "o2", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMainCameraActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainCameraActivity.kt\ncom/aliexpress/aer/search/image/MainCameraActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,40:1\n28#2,12:41\n*S KotlinDebug\n*F\n+ 1 MainCameraActivity.kt\ncom/aliexpress/aer/search/image/MainCameraActivity\n*L\n31#1:41,12\n*E\n"})
/* loaded from: classes4.dex */
public final class MainCameraActivity extends LocaleActivity {
    public MainCameraActivity() {
        super(AbstractC7414f0.f23134d);
    }

    /* renamed from: p2 */
    public static final void m28126p2(InterfaceFutureC11769o interfaceFutureC11769o, MainCameraActivity mainCameraActivity) {
        ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) interfaceFutureC11769o.get();
        CameraSelector DEFAULT_BACK_CAMERA = CameraSelector.f3283d;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_BACK_CAMERA, "DEFAULT_BACK_CAMERA");
        if (!processCameraProvider.m4807w(DEFAULT_BACK_CAMERA)) {
            Toast.makeText(mainCameraActivity, AbstractC7416g0.f23142c, 1).show();
            mainCameraActivity.finish();
            return;
        }
        FragmentManager fragmentManagerM9661l1 = mainCameraActivity.m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
        abstractC2075o0M9794r.m10028u(true);
        abstractC2075o0M9794r.m10017b(AbstractC7412e0.f23117n, MainCameraFragment.INSTANCE.m28195a());
        abstractC2075o0M9794r.mo9919h();
    }

    /* renamed from: o2 */
    public final void m28127o2() {
        final InterfaceFutureC11769o interfaceFutureC11769oM4813b = ProcessCameraProvider.f4177i.m4813b(this);
        interfaceFutureC11769oM4813b.mo5612b(new Runnable() { // from class: com.aliexpress.aer.search.image.j
            @Override // java.lang.Runnable
            public final void run() {
                MainCameraActivity.m28126p2(interfaceFutureC11769oM4813b, this);
            }
        }, ContextCompat.m6906j(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            m28127o2();
        }
    }
}
