package com.aliexpress.aer.search.image.result;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC2180w;
import by.kirich1409.viewbindingdelegate.AbstractC3465b;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import com.aliexpress.aer.search.image.AbstractC7414f0;
import com.aliexpress.aer.search.image.AdultDialogActivity;
import com.aliexpress.aer.search.image.C7411e;
import com.aliexpress.aer.search.image.InterfaceC7419h;
import com.aliexpress.aer.search.image.RecommendationsFragment;
import com.aliexpress.aer.search.image.crop.CropOverlay;
import com.aliexpress.aer.search.image.mixer.events.BaseResponse;
import com.aliexpress.aer.search.image.mixer.events.UploadImageResponse;
import com.aliexpress.aer.search.image.widget.ImageCropVariants;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.app.AbstractC8160a;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kn.C17805e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kw.AbstractC18803m;
import kw.InterfaceC18801k;
import mn.AbstractC19198a;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p435nn.C19489b;
import p525qn.AbstractC20498b;
import p533qv.AbstractC20528c;
import p591rv.InterfaceC21305d;
import p649uj.AbstractC22253e;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t*\u0001M\u0018\u0000 ^2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001_B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u000e*\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0007J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0007J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0007J\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\u0007J\u000f\u0010.\u001a\u00020\bH\u0014¢\u0006\u0004\b.\u0010\u0007J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010B\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010G\u001a\n D*\u0004\u0018\u00010C0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010?\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010Z\u001a\b\u0012\u0002\b\u0003\u0018\u00010W8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006`"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/result/SearchByPhotoResultsActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lcom/aliexpress/aer/search/image/result/r;", "Lcom/aliexpress/aer/search/image/h;", "Lcom/aliexpress/aer/search/image/result/a;", "Lcom/aliexpress/aer/search/image/e$a;", "<init>", "()V", "", "H2", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "region", "P2", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;)V", "", "searchTrigger", "R2", "(Ljava/lang/String;)V", "imageBase64", "Q2", "U2", "Lcom/bumptech/glide/i;", "Landroid/graphics/Bitmap;", "J2", "()Lcom/bumptech/glide/i;", "O2", "(Ljava/lang/String;)Ljava/lang/String;", "", "I2", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lkotlinx/serialization/json/JsonObject;", "value", "O1", "(Lkotlinx/serialization/json/JsonObject;)V", "Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;", IWaStat.KEY_VERIFY_RESULT, "r0", "(Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;)V", "p0", "A0", "v0", "onBackPressed", "onDestroy", "", "offset", "T2", "(F)V", "Lkotlin/text/Regex;", "F", "Lkotlin/text/Regex;", "protocolRegex", "Lkn/e;", "G", "Lby/kirich1409/viewbindingdelegate/f;", "C2", "()Lkn/e;", "binding", "Ls30/i;", "H", "Lkotlin/Lazy;", "E2", "()Ls30/i;", "crashlytics", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "I", "Landroid/content/SharedPreferences;", "prefs", "", "J", "G2", "()I", "screenHeight", "com/aliexpress/aer/search/image/result/SearchByPhotoResultsActivity$b", "K", "Lcom/aliexpress/aer/search/image/result/SearchByPhotoResultsActivity$b;", "bottomSheetCallback", "L", "Z", "cropVariantsLoaded", "M", "Landroid/graphics/Bitmap;", "currentBitmap", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "D2", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "F2", "()F", "imageSizeToContentRatio", "N", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSearchByPhotoResultsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchByPhotoResultsActivity.kt\ncom/aliexpress/aer/search/image/result/SearchByPhotoResultsActivity\n+ 2 ActivityViewBindings.kt\nby/kirich1409/viewbindingdelegate/ActivityViewBindings\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 5 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,392:1\n44#2,3:393\n262#3,2:396\n262#3,2:398\n262#3,2:400\n262#3,2:402\n28#4,12:404\n29#5:416\n*S KotlinDebug\n*F\n+ 1 SearchByPhotoResultsActivity.kt\ncom/aliexpress/aer/search/image/result/SearchByPhotoResultsActivity\n*L\n61#1:393,3\n135#1:396,2\n193#1:398,2\n211#1:400,2\n238#1:402,2\n316#1:404,12\n324#1:416\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchByPhotoResultsActivity extends LocaleActivity implements InterfaceC7462r, InterfaceC7419h, InterfaceC7445a, C7411e.a {

    /* renamed from: F, reason: from kotlin metadata */
    public final Regex protocolRegex;

    /* renamed from: G, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: H, reason: from kotlin metadata */
    public final Lazy crashlytics;

    /* renamed from: I, reason: from kotlin metadata */
    public final SharedPreferences prefs;

    /* renamed from: J, reason: from kotlin metadata */
    public final Lazy screenHeight;

    /* renamed from: K, reason: from kotlin metadata */
    public final C7437b bottomSheetCallback;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean cropVariantsLoaded;

    /* renamed from: M, reason: from kotlin metadata */
    public Bitmap currentBitmap;

    /* renamed from: O */
    public static final /* synthetic */ KProperty[] f23164O = {Reflection.property1(new PropertyReference1Impl(SearchByPhotoResultsActivity.class, "binding", "getBinding()Lcom/aliexpress/aer/search/image/databinding/PreviewActivityBinding;", 0))};

    /* renamed from: N, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m28293a(Context context, Uri uri, String searchTrigger) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(searchTrigger, "searchTrigger");
            Intent intent = new Intent(context, (Class<?>) SearchByPhotoResultsActivity.class);
            intent.setData(uri);
            intent.putExtra("searchTrigger", searchTrigger);
            intent.addFlags(1);
            return intent;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$b */
    public static final class C7437b extends AbstractC19198a {
        public C7437b() {
        }

        @Override // mn.AbstractC19198a, com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: b */
        public void mo28294b(View bottomSheet, float f11) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            SearchByPhotoResultsActivity.this.m28290T2(f11);
        }

        @Override // mn.AbstractC19198a, com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View bottomSheet, int i11) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            super.mo28196c(bottomSheet, i11);
            SearchByPhotoResultsActivity.this.m28277C2().f53152d.setEnabled(i11 != 3);
            ImageView closeButton = SearchByPhotoResultsActivity.this.m28277C2().f53151c.f53164b;
            Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
            closeButton.setVisibility(i11 == 3 ? 0 : 8);
            SearchByPhotoResultsActivity.this.m28277C2().f53150b.setEnabled(i11 != 3);
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$c */
    public static final class C7438c extends AbstractC20528c {
        public C7438c() {
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo28297f(Bitmap resource, InterfaceC21305d interfaceC21305d) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Bitmap bitmapM65508a = AbstractC20498b.m65508a(resource, 1920000);
            SearchByPhotoResultsActivity.this.currentBitmap = bitmapM65508a;
            SearchByPhotoResultsActivity.this.m28277C2().f53154f.setImageBitmap(bitmapM65508a);
            SearchByPhotoResultsActivity.this.m28288Q2(AbstractC20498b.m65509b(bitmapM65508a));
            SearchByPhotoResultsActivity.this.m28282H2();
            SearchByPhotoResultsActivity.this.m28291U2();
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: e */
        public void mo28296e(Drawable drawable) {
            SearchByPhotoResultsActivity.this.m28277C2().f53154f.setImageDrawable(null);
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$d */
    public static final class C7439d extends AbstractC20528c {

        /* renamed from: d */
        public final /* synthetic */ SearchByPhotoResultsActivity f23175d;

        /* renamed from: e */
        public final /* synthetic */ RectF f23176e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7439d(int i11, int i12, SearchByPhotoResultsActivity searchByPhotoResultsActivity, RectF rectF) {
            super(i11, i12);
            this.f23175d = searchByPhotoResultsActivity;
            this.f23176e = rectF;
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo28297f(Bitmap resource, InterfaceC21305d interfaceC21305d) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.f23175d.m28287P2(new UploadImageResponse.Region(MathKt.roundToInt(this.f23176e.left * this.f23175d.m28280F2()), MathKt.roundToInt(this.f23176e.top * this.f23175d.m28280F2()), MathKt.roundToInt(this.f23176e.right * this.f23175d.m28280F2()), MathKt.roundToInt(this.f23176e.bottom * this.f23175d.m28280F2())));
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: e */
        public void mo28296e(Drawable drawable) {
            this.f23175d.m28277C2().f53154f.setImageDrawable(null);
        }
    }

    public SearchByPhotoResultsActivity() {
        super(AbstractC7414f0.f23136f);
        this.protocolRegex = new Regex("(?:https|http)://.*");
        this.binding = AbstractC3465b.m15362a(this, new Function1<SearchByPhotoResultsActivity, C17805e>() { // from class: com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$special$$inlined$viewBindingActivity$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C17805e invoke(@NotNull SearchByPhotoResultsActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return C17805e.m57982a(AbstractC15050a.m52595a(activity));
            }
        });
        this.crashlytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.result.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchByPhotoResultsActivity.m28258B2();
            }
        });
        this.prefs = AbstractC8160a.m30717b().getSharedPreferences("SearchByPhotoPreferences", 0);
        this.screenHeight = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.result.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SearchByPhotoResultsActivity.m28263S2(this.f23199a));
            }
        });
        this.bottomSheetCallback = new C7437b();
    }

    /* renamed from: B2 */
    public static final C21415i m28258B2() {
        return C21415i.m68740b();
    }

    /* renamed from: K2 */
    public static final void m28259K2(SearchByPhotoResultsActivity searchByPhotoResultsActivity, View view) {
        searchByPhotoResultsActivity.onBackPressed();
    }

    /* renamed from: L2 */
    public static final void m28260L2(SearchByPhotoResultsActivity searchByPhotoResultsActivity, View view) {
        BottomSheetBehavior bottomSheetBehaviorM28278D2 = searchByPhotoResultsActivity.m28278D2();
        if (bottomSheetBehaviorM28278D2 != null) {
            bottomSheetBehaviorM28278D2.m38180Z0(4);
        }
    }

    /* renamed from: M2 */
    public static final Unit m28261M2(SearchByPhotoResultsActivity searchByPhotoResultsActivity, RectF rect) {
        C8307i c8307i;
        Intrinsics.checkNotNullParameter(rect, "rect");
        int measuredWidth = searchByPhotoResultsActivity.m28277C2().f53154f.getMeasuredWidth();
        int measuredHeight = searchByPhotoResultsActivity.m28277C2().f53154f.getMeasuredHeight();
        C8307i c8307iM28284J2 = searchByPhotoResultsActivity.m28284J2();
        if (c8307iM28284J2 != null && (c8307i = (C8307i) c8307iM28284J2.mo31885p()) != null) {
            Intent intent = searchByPhotoResultsActivity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            C8307i c8307iMo31292P0 = c8307i.mo31292P0(new C19489b(intent, searchByPhotoResultsActivity.m28279E2()));
            if (c8307iMo31292P0 != null) {
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: N2 */
    public static final Unit m28262N2(SearchByPhotoResultsActivity searchByPhotoResultsActivity, String imageBase64, UploadImageResponse.Region region) {
        Intrinsics.checkNotNullParameter(imageBase64, "imageBase64");
        Intrinsics.checkNotNullParameter(region, "region");
        float width = searchByPhotoResultsActivity.m28277C2().f53154f.getWidth();
        Intrinsics.checkNotNull(searchByPhotoResultsActivity.currentBitmap);
        float width2 = (width - (r1.getWidth() * searchByPhotoResultsActivity.m28280F2())) / 2;
        searchByPhotoResultsActivity.m28277C2().f53152d.m28205a(new RectF((region.getTopLeftX() * searchByPhotoResultsActivity.m28280F2()) + width2, region.getTopLeftY() * searchByPhotoResultsActivity.m28280F2(), (region.getBottomRightX() * searchByPhotoResultsActivity.m28280F2()) + width2, region.getBottomRightY() * searchByPhotoResultsActivity.m28280F2()));
        searchByPhotoResultsActivity.m28288Q2(imageBase64);
        searchByPhotoResultsActivity.m28287P2(region);
        return Unit.INSTANCE;
    }

    /* renamed from: S2 */
    public static final int m28263S2(SearchByPhotoResultsActivity searchByPhotoResultsActivity) {
        Object systemService = searchByPhotoResultsActivity.getSystemService("window");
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

    @Override // com.aliexpress.aer.search.image.C7411e.a
    /* renamed from: A0 */
    public void mo28217A0() {
    }

    /* renamed from: C2 */
    public final C17805e m28277C2() {
        return (C17805e) this.binding.getValue(this, f23164O[0]);
    }

    /* renamed from: D2 */
    public final BottomSheetBehavior m28278D2() {
        ViewGroup.LayoutParams layoutParams = m28277C2().f53151c.getRoot().getLayoutParams();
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

    /* renamed from: E2 */
    public final C21415i m28279E2() {
        return (C21415i) this.crashlytics.getValue();
    }

    /* renamed from: F2 */
    public final float m28280F2() {
        if (this.currentBitmap != null) {
            return Math.min(m28277C2().f53154f.getWidth() / r0.getWidth(), m28277C2().f53154f.getHeight() / r0.getHeight());
        }
        return 1.0f;
    }

    /* renamed from: G2 */
    public final int m28281G2() {
        return ((Number) this.screenHeight.getValue()).intValue();
    }

    /* renamed from: H2 */
    public final void m28282H2() {
        BottomSheetBehavior bottomSheetBehaviorM28278D2 = m28278D2();
        if (bottomSheetBehaviorM28278D2 == null) {
            return;
        }
        bottomSheetBehaviorM28278D2.m38173S0(m28281G2() - AbstractC22253e.m70898d(24));
        bottomSheetBehaviorM28278D2.m38184c0(this.bottomSheetCallback);
    }

    /* renamed from: I2 */
    public final boolean m28283I2(String str) {
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "content://", false, 2, (Object) null);
    }

    /* renamed from: J2 */
    public final C8307i m28284J2() {
        String stringExtra = getIntent().getStringExtra("imageurl");
        Uri uri = stringExtra != null ? Uri.parse(stringExtra) : null;
        Boolean boolValueOf = stringExtra != null ? Boolean.valueOf(m28283I2(stringExtra)) : null;
        if (uri == null && getIntent().getData() != null) {
            return ComponentCallbacks2C8299c.m31214z(this).mo31316j().mo31294S0(getIntent().getData());
        }
        if (uri != null && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return ComponentCallbacks2C8299c.m31214z(this).mo31316j().mo31294S0(uri);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return ComponentCallbacks2C8299c.m31214z(this).mo31316j().mo31298W0(m28286O2(stringExtra));
        }
        return null;
    }

    @Override // com.aliexpress.aer.search.image.result.InterfaceC7445a
    /* renamed from: O1 */
    public void mo28285O1(JsonObject value) {
        Object objMo60471b;
        Intrinsics.checkNotNullParameter(value, "value");
        JsonElement jsonElement = (JsonElement) value.get(ShareConstants.SHARE_TITLE);
        if (jsonElement != null) {
            TextView textView = m28277C2().f53151c.f53168f;
            InterfaceC18801k interfaceC18801kM60501b = AbstractC18803m.m60501b(jsonElement);
            textView.setText((interfaceC18801kM60501b == null || (objMo60471b = interfaceC18801kM60501b.mo60471b()) == null) ? null : objMo60471b.toString());
        }
    }

    /* renamed from: O2 */
    public final String m28286O2(String str) {
        if (this.protocolRegex.matches(str)) {
            return str;
        }
        return "https:" + str;
    }

    /* renamed from: P2 */
    public final void m28287P2(UploadImageResponse.Region region) {
        Fragment fragmentM9792q0 = m9661l1().m9792q0("recs");
        RecommendationsFragment recommendationsFragment = fragmentM9792q0 instanceof RecommendationsFragment ? (RecommendationsFragment) fragmentM9792q0 : null;
        if (recommendationsFragment == null) {
            return;
        }
        recommendationsFragment.m28202s6(region);
    }

    /* renamed from: Q2 */
    public final void m28288Q2(String imageBase64) {
        this.prefs.edit().putString("imageBase64", imageBase64).apply();
    }

    /* renamed from: R2 */
    public final void m28289R2(String searchTrigger) {
        this.prefs.edit().putString("searchTrigger", searchTrigger).apply();
    }

    /* renamed from: T2 */
    public final void m28290T2(float offset) {
        m28277C2().f53153e.setTranslationY(m28277C2().f53153e.getHeight() * (-0.2f) * offset);
        m28277C2().f53150b.setAlpha(1.0f - offset);
    }

    /* renamed from: U2 */
    public final void m28291U2() {
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
        abstractC2075o0M9794r.m10028u(true);
        abstractC2075o0M9794r.m10025q(AbstractC7412e0.f23112i, RecommendationsFragment.INSTANCE.m28203a(), "recs");
        abstractC2075o0M9794r.mo9919h();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BottomSheetBehavior bottomSheetBehaviorM28278D2 = m28278D2();
        if (bottomSheetBehaviorM28278D2 != null && bottomSheetBehaviorM28278D2.m38212u0() == 4) {
            super.onBackPressed();
            return;
        }
        BottomSheetBehavior bottomSheetBehaviorM28278D22 = m28278D2();
        if (bottomSheetBehaviorM28278D22 != null) {
            bottomSheetBehaviorM28278D22.m38180Z0(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0099  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            super.onCreate(r5)
            com.aliexpress.aer.search.image.e r5 = com.aliexpress.aer.search.image.C7411e.f23098a
            r5.m28213a(r4)
            android.content.Intent r5 = r4.getIntent()
            java.lang.String r0 = "searchTrigger"
            java.lang.String r5 = r5.getStringExtra(r0)
            if (r5 != 0) goto L16
            java.lang.String r5 = ""
        L16:
            r4.m28289R2(r5)
            com.google.android.material.bottomsheet.BottomSheetBehavior r5 = r4.m28278D2()
            if (r5 == 0) goto L23
            r0 = 4
            r5.m38180Z0(r0)
        L23:
            android.content.Intent r5 = r4.getIntent()
            java.lang.String r0 = "imageAlreadySaved"
            r1 = 0
            boolean r5 = r5.getBooleanExtra(r0, r1)
            android.content.SharedPreferences r0 = r4.prefs
            java.lang.String r2 = "imageBase64"
            r3 = 0
            java.lang.String r0 = r0.getString(r2, r3)
            if (r5 == 0) goto L6e
            if (r0 == 0) goto L6e
            byte[] r5 = android.util.Base64.decode(r0, r1)
            int r0 = r5.length
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeByteArray(r5, r1, r0)
            r4.currentBitmap = r5
            kn.e r0 = r4.m28277C2()
            android.widget.ImageView r0 = r0.f53154f
            r0.setImageBitmap(r5)
            kn.e r0 = r4.m28277C2()
            com.aliexpress.aer.search.image.crop.CropOverlay r0 = r0.f53152d
            java.lang.String r2 = "cropOverlay"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r0.setVisibility(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r5 = p525qn.AbstractC20498b.m65509b(r5)
            r4.m28288Q2(r5)
            r4.m28282H2()
            r4.m28291U2()
            goto L9c
        L6e:
            com.bumptech.glide.i r5 = r4.m28284J2()
            if (r5 == 0) goto L99
            nn.b r0 = new nn.b
            android.content.Intent r1 = r4.getIntent()
            java.lang.String r2 = "getIntent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            s30.i r2 = r4.m28279E2()
            r0.<init>(r1, r2)
            com.bumptech.glide.i r5 = r5.mo31292P0(r0)
            if (r5 == 0) goto L99
            com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$c r0 = new com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$c
            r0.<init>()
            qv.i r5 = r5.m31287K0(r0)
            com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity$c r5 = (com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity.C7438c) r5
            if (r5 != 0) goto L9c
        L99:
            r4.finish()
        L9c:
            kn.e r5 = r4.m28277C2()
            android.widget.ImageView r5 = r5.f53150b
            com.aliexpress.aer.search.image.result.b r0 = new com.aliexpress.aer.search.image.result.b
            r0.<init>()
            r5.setOnClickListener(r0)
            kn.e r5 = r4.m28277C2()
            kn.g r5 = r5.f53151c
            android.widget.ImageView r5 = r5.f53164b
            com.aliexpress.aer.search.image.result.c r0 = new com.aliexpress.aer.search.image.result.c
            r0.<init>()
            r5.setOnClickListener(r0)
            kn.e r5 = r4.m28277C2()
            com.aliexpress.aer.search.image.crop.CropOverlay r5 = r5.f53152d
            com.aliexpress.aer.search.image.result.d r0 = new com.aliexpress.aer.search.image.result.d
            r0.<init>()
            r5.setOnCropCoordinateChanged(r0)
            kn.e r5 = r4.m28277C2()
            kn.g r5 = r5.f53151c
            android.widget.ImageView r5 = r5.f53164b
            java.lang.String r0 = "closeButton"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r0 = 8
            r5.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.search.image.result.SearchByPhotoResultsActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C7411e.f23098a.m28214b(this);
        this.currentBitmap = null;
        m28277C2().f53151c.f53166d.setOnClickImageListener(null);
        BottomSheetBehavior bottomSheetBehaviorM28278D2 = m28278D2();
        if (bottomSheetBehaviorM28278D2 != null) {
            bottomSheetBehaviorM28278D2.m38161F0(this.bottomSheetCallback);
        }
        super.onDestroy();
    }

    @Override // com.aliexpress.aer.search.image.InterfaceC7419h
    /* renamed from: p0 */
    public void mo28246p0() {
        startActivity(new Intent(this, (Class<?>) AdultDialogActivity.class));
        overridePendingTransition(0, 0);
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
        CircularProgressIndicator progressBar = m28277C2().f53151c.f53167e;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(8);
        m28277C2().f53151c.f53165c.setAlpha(1.0f);
        if (result.getData() == null) {
            return;
        }
        ImageCropVariants imageCropVariants = m28277C2().f53151c.f53166d;
        imageCropVariants.m28354e(bitmap, result.getData().getAllRegions());
        imageCropVariants.setOnClickImageListener(new Function2() { // from class: com.aliexpress.aer.search.image.result.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SearchByPhotoResultsActivity.m28262N2(this.f23198a, (String) obj, (UploadImageResponse.Region) obj2);
            }
        });
        CropOverlay cropOverlay = m28277C2().f53152d;
        cropOverlay.setInitDefaultCropRegion(false);
        Intrinsics.checkNotNull(cropOverlay);
        cropOverlay.setVisibility(0);
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new SearchByPhotoResultsActivity$onUploadImageResult$2$1(this, cropOverlay, result, null), 3, null);
    }

    @Override // com.aliexpress.aer.search.image.C7411e.a
    /* renamed from: v0 */
    public void mo28218v0() {
        finish();
    }
}
