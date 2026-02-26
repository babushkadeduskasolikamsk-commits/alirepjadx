package com.aliexpress.aer.search.image.result;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC2180w;
import androidx.view.OnBackPressedDispatcher;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import com.aliexpress.aer.search.image.AbstractC7421i;
import com.aliexpress.aer.search.image.C7415g;
import com.aliexpress.aer.search.image.InterfaceC7406c;
import com.aliexpress.aer.search.image.InterfaceC7419h;
import com.aliexpress.aer.search.image.RecommendationsFragment;
import com.aliexpress.aer.search.image.crop.CropOverlay;
import com.aliexpress.aer.search.image.mixer.events.BaseResponse;
import com.aliexpress.aer.search.image.mixer.events.UploadImageResponse;
import com.aliexpress.aer.search.image.widget.ImageCropVariants;
import com.aliexpress.module.share.service.ShareConstants;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kn.C17806f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.Regex;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kw.AbstractC18803m;
import kw.InterfaceC18801k;
import p252h.AbstractC14982b;
import p435nn.C19488a;
import p525qn.AbstractC20498b;
import p533qv.AbstractC20528c;
import p591rv.InterfaceC21305d;
import p649uj.AbstractC22253e;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000Á\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b*\u0001U\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001nB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u0017\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u000f*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0007J\u000f\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\u0007J\u000f\u00106\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010\u0007J\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\u0007R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR#\u0010O\u001a\n K*\u0004\u0018\u00010J0J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010F\u001a\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010F\u001a\u0004\ba\u0010bR\u0014\u0010f\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001a\u0010j\u001a\b\u0012\u0002\b\u0003\u0018\u00010g8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010m\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006o"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/result/SearchByPhotoResultsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/search/image/result/r;", "Lcom/aliexpress/aer/search/image/h;", "Lcom/aliexpress/aer/search/image/c;", "Lcom/aliexpress/aer/search/image/result/a;", "<init>", "()V", "", "u5", "j5", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "region", "t5", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;)V", "", "searchTrigger", "w5", "(Ljava/lang/String;)V", "imageBase64", "v5", "z5", "Lcom/bumptech/glide/i;", "Landroid/graphics/Bitmap;", "l5", "()Lcom/bumptech/glide/i;", "Landroid/net/Uri;", "s5", "(Landroid/net/Uri;)Ljava/lang/String;", "", "k5", "(Landroid/net/Uri;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlinx/serialization/json/JsonObject;", "value", "O1", "(Lkotlinx/serialization/json/JsonObject;)V", "Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;", IWaStat.KEY_VERIFY_RESULT, "r0", "(Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;)V", "p0", "z1", "d1", "", "offset", "y5", "(F)V", "v3", "Lkotlin/text/Regex;", "t0", "Lkotlin/text/Regex;", "protocolRegex", "Lkn/f;", "u0", "Lkn/f;", "_binding", "Ls30/i;", "v0", "Lkotlin/Lazy;", "f5", "()Ls30/i;", "crashlytics", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "w0", "h5", "()Landroid/content/SharedPreferences;", "prefs", "", "x0", "i5", "()I", "screenHeight", "com/aliexpress/aer/search/image/result/SearchByPhotoResultsFragment$b", "y0", "Lcom/aliexpress/aer/search/image/result/SearchByPhotoResultsFragment$b;", "bottomSheetCallback", "z0", "Z", "cropVariantsLoaded", "A0", "Landroid/graphics/Bitmap;", "currentBitmap", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "B0", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "d5", "()Lkn/f;", "binding", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "e5", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "g5", "()F", "imageSizeToContentRatio", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSearchByPhotoResultsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchByPhotoResultsFragment.kt\ncom/aliexpress/aer/search/image/result/SearchByPhotoResultsFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 5 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,429:1\n15#2,11:430\n262#3,2:441\n262#3,2:443\n262#3,2:445\n262#3,2:447\n262#3,2:449\n262#3,2:475\n28#4,12:451\n28#4,12:463\n28#4,12:501\n39#5,12:477\n39#5,12:489\n*S KotlinDebug\n*F\n+ 1 SearchByPhotoResultsFragment.kt\ncom/aliexpress/aer/search/image/result/SearchByPhotoResultsFragment\n*L\n125#1:430,11\n155#1:441,2\n230#1:443,2\n248#1:445,2\n275#1:447,2\n292#1:449,2\n312#1:475,2\n300#1:451,12\n308#1:463,12\n362#1:501,12\n350#1:477,12\n356#1:489,12\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchByPhotoResultsFragment extends Fragment implements InterfaceC7462r, InterfaceC7419h, InterfaceC7406c, InterfaceC7445a {

    /* renamed from: C0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: A0, reason: from kotlin metadata */
    public Bitmap currentBitmap;

    /* renamed from: u0, reason: from kotlin metadata */
    public C17806f _binding;

    /* renamed from: z0, reason: from kotlin metadata */
    public boolean cropVariantsLoaded;

    /* renamed from: t0, reason: from kotlin metadata */
    public final Regex protocolRegex = new Regex("(?:https|http)://.*");

    /* renamed from: v0, reason: from kotlin metadata */
    public final Lazy crashlytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.result.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SearchByPhotoResultsFragment.m28321c5();
        }
    });

    /* renamed from: w0, reason: from kotlin metadata */
    public final Lazy prefs = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.result.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SearchByPhotoResultsFragment.m28333r5(this.f23205a);
        }
    });

    /* renamed from: x0, reason: from kotlin metadata */
    public final Lazy screenHeight = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.result.q
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(SearchByPhotoResultsFragment.m28337x5(this.f23206a));
        }
    });

    /* renamed from: y0, reason: from kotlin metadata */
    public final C7441b bottomSheetCallback = new C7441b();

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy presenter = LazyKt.lazy(new C7444e(this, 0, this));

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final SearchByPhotoResultsFragment m28345a(Uri uri, String searchTrigger) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(searchTrigger, "searchTrigger");
            SearchByPhotoResultsFragment searchByPhotoResultsFragment = new SearchByPhotoResultsFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("imageurl", uri);
            bundle.putString("searchTrigger", searchTrigger);
            searchByPhotoResultsFragment.m9642z4(bundle);
            return searchByPhotoResultsFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsFragment$b */
    public static final class C7441b extends BottomSheetBehavior.AbstractC10821g {
        public C7441b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: b */
        public void mo28294b(View bottomSheet, float f11) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            SearchByPhotoResultsFragment.this.m28344y5(f11);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View bottomSheet, int i11) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            SearchByPhotoResultsFragment.this.m28339d5().f53158d.setEnabled(i11 != 3);
            ImageView closeButton = SearchByPhotoResultsFragment.this.m28339d5().f53157c.f53164b;
            Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
            closeButton.setVisibility(i11 == 3 ? 0 : 8);
            SearchByPhotoResultsFragment.this.m28339d5().f53156b.setEnabled(i11 != 3);
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsFragment$c */
    public static final class C7442c extends AbstractC20528c {
        public C7442c() {
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo28297f(Bitmap resource, InterfaceC21305d interfaceC21305d) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Bitmap bitmapM65508a = AbstractC20498b.m65508a(resource, 1920000);
            SearchByPhotoResultsFragment.this.currentBitmap = bitmapM65508a;
            SearchByPhotoResultsFragment.this.m28339d5().f53162h.setImageBitmap(bitmapM65508a);
            SearchByPhotoResultsFragment.this.m28335v5(AbstractC20498b.m65509b(bitmapM65508a));
            SearchByPhotoResultsFragment.this.m28326j5();
            SearchByPhotoResultsFragment.this.m28338z5();
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: e */
        public void mo28296e(Drawable drawable) {
            SearchByPhotoResultsFragment.this.m28339d5().f53162h.setImageDrawable(null);
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsFragment$d */
    public static final class C7443d extends AbstractC20528c {

        /* renamed from: d */
        public final /* synthetic */ SearchByPhotoResultsFragment f23190d;

        /* renamed from: e */
        public final /* synthetic */ RectF f23191e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7443d(int i11, int i12, SearchByPhotoResultsFragment searchByPhotoResultsFragment, RectF rectF) {
            super(i11, i12);
            this.f23190d = searchByPhotoResultsFragment;
            this.f23191e = rectF;
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo28297f(Bitmap resource, InterfaceC21305d interfaceC21305d) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.f23190d.m28334t5(new UploadImageResponse.Region(MathKt.roundToInt(this.f23191e.left * this.f23190d.m28324g5()), MathKt.roundToInt(this.f23191e.top * this.f23190d.m28324g5()), MathKt.roundToInt(this.f23191e.right * this.f23190d.m28324g5()), MathKt.roundToInt(this.f23191e.bottom * this.f23190d.m28324g5())));
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: e */
        public void mo28296e(Drawable drawable) {
            this.f23190d.m28339d5().f53162h.setImageDrawable(null);
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsFragment$e */
    public static final class C7444e implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f23192a;

        /* renamed from: b */
        public final /* synthetic */ int f23193b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f23194c;

        public C7444e(Fragment fragment, int i11, Fragment fragment2) {
            this.f23192a = fragment;
            this.f23193b = i11;
            this.f23194c = fragment2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20978d(InterfaceC5141d.f17912a, this.f23192a, this.f23194c.m9502A2(), this.f23193b);
        }
    }

    /* renamed from: C0 */
    private final InterfaceC5141d m28304C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public static final C21415i m28321c5() {
        return C21415i.m68740b();
    }

    /* renamed from: e5 */
    private final BottomSheetBehavior m28322e5() {
        ViewGroup.LayoutParams layoutParams = m28339d5().f53157c.getRoot().getLayoutParams();
        CoordinatorLayout.C1502e c1502e = layoutParams instanceof CoordinatorLayout.C1502e ? (CoordinatorLayout.C1502e) layoutParams : null;
        if (c1502e == null) {
            return null;
        }
        CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = c1502e.m6560f();
        if (abstractC1500cM6560f instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC1500cM6560f;
        }
        return null;
    }

    /* renamed from: f5 */
    private final C21415i m28323f5() {
        return (C21415i) this.crashlytics.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public final float m28324g5() {
        if (this.currentBitmap != null) {
            return Math.min(m28339d5().f53162h.getWidth() / r0.getWidth(), m28339d5().f53162h.getHeight() / r0.getHeight());
        }
        return 1.0f;
    }

    /* renamed from: i5 */
    private final int m28325i5() {
        return ((Number) this.screenHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public final void m28326j5() {
        BottomSheetBehavior bottomSheetBehaviorM28322e5 = m28322e5();
        if (bottomSheetBehaviorM28322e5 == null) {
            return;
        }
        bottomSheetBehaviorM28322e5.m38173S0(m28325i5() - AbstractC22253e.m70898d(24));
        bottomSheetBehaviorM28322e5.m38184c0(this.bottomSheetCallback);
    }

    /* renamed from: l5 */
    private final C8307i m28327l5() {
        Bundle bundleM9588h2 = m9588h2();
        Uri uri = bundleM9588h2 != null ? (Uri) bundleM9588h2.getParcelable("imageurl") : null;
        if (!AbstractC14982b.m52392a(uri)) {
            uri = null;
        }
        Boolean boolValueOf = uri != null ? Boolean.valueOf(m28341k5(uri)) : null;
        if (uri != null && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return ComponentCallbacks2C8299c.m31213y(this).mo31316j().mo31294S0(uri);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return ComponentCallbacks2C8299c.m31213y(this).mo31316j().mo31298W0(m28342s5(uri));
        }
        return null;
    }

    /* renamed from: m5 */
    public static final Unit m28328m5(SearchByPhotoResultsFragment searchByPhotoResultsFragment, String imageBase64, UploadImageResponse.Region region) {
        Intrinsics.checkNotNullParameter(imageBase64, "imageBase64");
        Intrinsics.checkNotNullParameter(region, "region");
        float width = searchByPhotoResultsFragment.m28339d5().f53162h.getWidth();
        Intrinsics.checkNotNull(searchByPhotoResultsFragment.currentBitmap);
        float width2 = (width - (r1.getWidth() * searchByPhotoResultsFragment.m28324g5())) / 2;
        searchByPhotoResultsFragment.m28339d5().f53158d.m28205a(new RectF((region.getTopLeftX() * searchByPhotoResultsFragment.m28324g5()) + width2, region.getTopLeftY() * searchByPhotoResultsFragment.m28324g5(), (region.getBottomRightX() * searchByPhotoResultsFragment.m28324g5()) + width2, region.getBottomRightY() * searchByPhotoResultsFragment.m28324g5()));
        searchByPhotoResultsFragment.m28335v5(imageBase64);
        searchByPhotoResultsFragment.m28334t5(region);
        return Unit.INSTANCE;
    }

    /* renamed from: n5 */
    public static final void m28329n5(SearchByPhotoResultsFragment searchByPhotoResultsFragment, View view) {
        searchByPhotoResultsFragment.mo28121d1();
    }

    /* renamed from: o5 */
    public static final void m28330o5(SearchByPhotoResultsFragment searchByPhotoResultsFragment, View view) {
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0;
        BottomSheetBehavior bottomSheetBehaviorM28322e5 = searchByPhotoResultsFragment.m28322e5();
        if (bottomSheetBehaviorM28322e5 == null || bottomSheetBehaviorM28322e5.m38212u0() != 4) {
            BottomSheetBehavior bottomSheetBehaviorM28322e52 = searchByPhotoResultsFragment.m28322e5();
            if (bottomSheetBehaviorM28322e52 != null) {
                bottomSheetBehaviorM28322e52.m38180Z0(4);
                return;
            }
            return;
        }
        FragmentActivity fragmentActivityM9576d2 = searchByPhotoResultsFragment.m9576d2();
        if (fragmentActivityM9576d2 == null || (onBackPressedDispatcherMo1132N0 = fragmentActivityM9576d2.mo1132N0()) == null) {
            return;
        }
        onBackPressedDispatcherMo1132N0.m1175l();
    }

    /* renamed from: p5 */
    public static final void m28331p5(SearchByPhotoResultsFragment searchByPhotoResultsFragment, View view) {
        BottomSheetBehavior bottomSheetBehaviorM28322e5 = searchByPhotoResultsFragment.m28322e5();
        if (bottomSheetBehaviorM28322e5 != null) {
            bottomSheetBehaviorM28322e5.m38180Z0(4);
        }
    }

    /* renamed from: q5 */
    public static final Unit m28332q5(SearchByPhotoResultsFragment searchByPhotoResultsFragment, RectF rect) {
        C8307i c8307i;
        C8307i c8307iMo31292P0;
        Intrinsics.checkNotNullParameter(rect, "rect");
        int measuredWidth = searchByPhotoResultsFragment.m28339d5().f53162h.getMeasuredWidth();
        int measuredHeight = searchByPhotoResultsFragment.m28339d5().f53162h.getMeasuredHeight();
        C8307i c8307iM28327l5 = searchByPhotoResultsFragment.m28327l5();
        if (c8307iM28327l5 != null && (c8307i = (C8307i) c8307iM28327l5.mo31885p()) != null && (c8307iMo31292P0 = c8307i.mo31292P0(new C19488a(searchByPhotoResultsFragment.m9588h2(), searchByPhotoResultsFragment.m28323f5()))) != null) {
        }
        return Unit.INSTANCE;
    }

    /* renamed from: r5 */
    public static final SharedPreferences m28333r5(SearchByPhotoResultsFragment searchByPhotoResultsFragment) {
        return searchByPhotoResultsFragment.m9619r4().getSharedPreferences("SearchByPhotoPreferences", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public final void m28334t5(UploadImageResponse.Region region) {
        Fragment fragmentM9792q0 = m9591i2().m9792q0("recs");
        RecommendationsFragment recommendationsFragment = fragmentM9792q0 instanceof RecommendationsFragment ? (RecommendationsFragment) fragmentM9792q0 : null;
        if (recommendationsFragment == null) {
            return;
        }
        recommendationsFragment.m28202s6(region);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public final void m28335v5(String imageBase64) {
        SharedPreferences sharedPreferencesM28340h5 = m28340h5();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM28340h5, "<get-prefs>(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM28340h5.edit();
        editorEdit.putString("imageBase64", imageBase64);
        editorEdit.apply();
    }

    /* renamed from: w5 */
    private final void m28336w5(String searchTrigger) {
        SharedPreferences sharedPreferencesM28340h5 = m28340h5();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM28340h5, "<get-prefs>(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM28340h5.edit();
        editorEdit.putString("searchTrigger", searchTrigger);
        editorEdit.apply();
    }

    /* renamed from: x5 */
    public static final int m28337x5(SearchByPhotoResultsFragment searchByPhotoResultsFragment) {
        Object systemService = searchByPhotoResultsFragment.m9619r4().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT < 30) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Intrinsics.checkNotNullExpressionValue(defaultDisplay, "getDefaultDisplay(...)");
            return defaultDisplay.getHeight();
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        WindowInsets windowInsets = currentWindowMetrics.getWindowInsets();
        Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        int i11 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return bounds.height() - i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public final void m28338z5() {
        FragmentManager fragmentManagerM9591i2 = m9591i2();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9591i2.m9794r();
        abstractC2075o0M9794r.m10028u(true);
        abstractC2075o0M9794r.m10025q(AbstractC7412e0.f23112i, RecommendationsFragment.INSTANCE.m28203a(), "recs");
        abstractC2075o0M9794r.mo9919h();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        String string;
        C8307i c8307iMo31292P0;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("searchTrigger")) == null) {
            string = "";
        }
        m28336w5(string);
        BottomSheetBehavior bottomSheetBehaviorM28322e5 = m28322e5();
        if (bottomSheetBehaviorM28322e5 != null) {
            bottomSheetBehaviorM28322e5.m38180Z0(4);
        }
        m28339d5().f53159e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.result.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchByPhotoResultsFragment.m28329n5(this.f23200a, view2);
            }
        });
        Bundle bundleM9588h22 = m9588h2();
        boolean z11 = bundleM9588h22 != null ? bundleM9588h22.getBoolean("imageAlreadySaved", false) : false;
        String string2 = m28340h5().getString("imageBase64", null);
        if (!z11 || string2 == null) {
            C8307i c8307iM28327l5 = m28327l5();
            if (c8307iM28327l5 == null || (c8307iMo31292P0 = c8307iM28327l5.mo31292P0(new C19488a(m9588h2(), m28323f5()))) == null || ((C7442c) c8307iMo31292P0.m31287K0(new C7442c())) == null) {
                m28304C0().mo20995d();
            }
        } else {
            byte[] bArrDecode = Base64.decode(string2, 0);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            this.currentBitmap = bitmapDecodeByteArray;
            m28339d5().f53162h.setImageBitmap(bitmapDecodeByteArray);
            CropOverlay cropOverlay = m28339d5().f53158d;
            Intrinsics.checkNotNullExpressionValue(cropOverlay, "cropOverlay");
            cropOverlay.setVisibility(0);
            Intrinsics.checkNotNull(bitmapDecodeByteArray);
            m28335v5(AbstractC20498b.m65509b(bitmapDecodeByteArray));
            m28326j5();
            m28338z5();
        }
        m28339d5().f53156b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.result.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchByPhotoResultsFragment.m28330o5(this.f23201a, view2);
            }
        });
        m28339d5().f53157c.f53164b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.result.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchByPhotoResultsFragment.m28331p5(this.f23202a, view2);
            }
        });
        m28339d5().f53158d.setOnCropCoordinateChanged(new Function1() { // from class: com.aliexpress.aer.search.image.result.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchByPhotoResultsFragment.m28332q5(this.f23203a, (RectF) obj);
            }
        });
        ImageView closeButton = m28339d5().f53157c.f53164b;
        Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
        closeButton.setVisibility(8);
    }

    @Override // com.aliexpress.aer.search.image.result.InterfaceC7445a
    /* renamed from: O1 */
    public void mo28285O1(JsonObject value) {
        Object objMo60471b;
        Intrinsics.checkNotNullParameter(value, "value");
        JsonElement jsonElement = (JsonElement) value.get(ShareConstants.SHARE_TITLE);
        if (jsonElement != null) {
            TextView textView = m28339d5().f53157c.f53168f;
            InterfaceC18801k interfaceC18801kM60501b = AbstractC18803m.m60501b(jsonElement);
            textView.setText((interfaceC18801kM60501b == null || (objMo60471b = interfaceC18801kM60501b.mo60471b()) == null) ? null : objMo60471b.toString());
        }
    }

    @Override // com.aliexpress.aer.search.image.InterfaceC7406c
    /* renamed from: d1 */
    public void mo28121d1() {
        m28343u5();
        m28304C0().mo20995d();
    }

    /* renamed from: d5 */
    public final C17806f m28339d5() {
        C17806f c17806f = this._binding;
        Intrinsics.checkNotNull(c17806f);
        return c17806f;
    }

    /* renamed from: h5 */
    public final SharedPreferences m28340h5() {
        return (SharedPreferences) this.prefs.getValue();
    }

    /* renamed from: k5 */
    public final boolean m28341k5(Uri uri) {
        return Intrinsics.areEqual(uri.getScheme(), "content") || Intrinsics.areEqual(uri.getScheme(), "file");
    }

    @Override // com.aliexpress.aer.search.image.InterfaceC7419h
    /* renamed from: p0 */
    public void mo28246p0() {
        FrameLayout dialogBackground = m28339d5().f53159e;
        Intrinsics.checkNotNullExpressionValue(dialogBackground, "dialogBackground");
        dialogBackground.setVisibility(0);
        Fragment fragmentM9792q0 = m9591i2().m9792q0("recs");
        if (fragmentM9792q0 != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                View viewM9549S2 = fragmentM9792q0.m9549S2();
                if (viewM9549S2 != null) {
                    AbstractC7421i.m28247a(viewM9549S2, true);
                }
            } else {
                m28339d5().f53157c.f53165c.setAlpha(0.0f);
            }
        }
        FragmentManager fragmentManagerM9591i2 = m9591i2();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9591i2.m9794r();
        abstractC2075o0M9794r.m10028u(true);
        abstractC2075o0M9794r.m10018c(AbstractC7412e0.f23116m, C7415g.INSTANCE.m28223a(), "AdultDialog");
        abstractC2075o0M9794r.mo9919h();
    }

    @Override // com.aliexpress.aer.search.image.result.InterfaceC7462r
    /* renamed from: r0 */
    public void mo28292r0(BaseResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Bitmap bitmap = this.currentBitmap;
        if (bitmap == null || this.cropVariantsLoaded) {
            return;
        }
        this.cropVariantsLoaded = true;
        CircularProgressIndicator progressBar = m28339d5().f53157c.f53167e;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(8);
        m28339d5().f53157c.f53165c.setAlpha(1.0f);
        if (result.getData() == null) {
            return;
        }
        ImageCropVariants imageCropVariants = m28339d5().f53157c.f53166d;
        imageCropVariants.m28354e(bitmap, result.getData().getAllRegions());
        imageCropVariants.setOnClickImageListener(new Function2() { // from class: com.aliexpress.aer.search.image.result.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SearchByPhotoResultsFragment.m28328m5(this.f23204a, (String) obj, (UploadImageResponse.Region) obj2);
            }
        });
        CropOverlay cropOverlay = m28339d5().f53158d;
        cropOverlay.setInitDefaultCropRegion(false);
        Intrinsics.checkNotNull(cropOverlay);
        cropOverlay.setVisibility(0);
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new SearchByPhotoResultsFragment$onUploadImageResult$2$1(this, cropOverlay, result, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = C17806f.m57985c(inflater, container, false);
        CoordinatorLayout root = m28339d5().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* renamed from: s5 */
    public final String m28342s5(Uri uri) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (this.protocolRegex.matches(string)) {
            return string;
        }
        return "https:" + string;
    }

    /* renamed from: u5 */
    public final void m28343u5() {
        Fragment fragmentM9792q0 = m9591i2().m9792q0("AdultDialog");
        if (fragmentM9792q0 != null) {
            FragmentManager fragmentManagerM9591i2 = m9591i2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
            AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9591i2.m9794r();
            abstractC2075o0M9794r.mo9925o(fragmentM9792q0);
            abstractC2075o0M9794r.mo9919h();
        }
        FrameLayout dialogBackground = m28339d5().f53159e;
        Intrinsics.checkNotNullExpressionValue(dialogBackground, "dialogBackground");
        dialogBackground.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.currentBitmap = null;
        this.cropVariantsLoaded = false;
        m28339d5().f53157c.f53166d.setOnClickImageListener(null);
        BottomSheetBehavior bottomSheetBehaviorM28322e5 = m28322e5();
        if (bottomSheetBehaviorM28322e5 != null) {
            bottomSheetBehaviorM28322e5.m38161F0(this.bottomSheetCallback);
        }
        this._binding = null;
    }

    /* renamed from: y5 */
    public final void m28344y5(float offset) {
        m28339d5().f53161g.setTranslationY(m28339d5().f53161g.getHeight() * (-0.2f) * offset);
        m28339d5().f53156b.setAlpha(1.0f - offset);
    }

    @Override // com.aliexpress.aer.search.image.InterfaceC7406c
    /* renamed from: z1 */
    public void mo28124z1() {
        m28343u5();
        Fragment fragmentM9792q0 = m9591i2().m9792q0("recs");
        if (fragmentM9792q0 != null) {
            if (Build.VERSION.SDK_INT < 31) {
                m28339d5().f53157c.f53165c.setAlpha(1.0f);
                return;
            }
            View viewM9549S2 = fragmentM9792q0.m9549S2();
            if (viewM9549S2 != null) {
                AbstractC7421i.m28247a(viewM9549S2, false);
            }
        }
    }
}
