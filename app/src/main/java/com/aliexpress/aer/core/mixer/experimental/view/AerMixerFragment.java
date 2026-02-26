package com.aliexpress.aer.core.mixer.experimental.view;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1707u0;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.paging.AbstractC2394o;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4703a0;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.AbstractC4960b;
import com.aliexpress.aer.core.mixer.experimental.presentation.AbstractC4972h;
import com.aliexpress.aer.core.mixer.experimental.presentation.C4969e;
import com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel;
import com.aliexpress.aer.core.mixer.experimental.view.delegates.SystemBarSavedState;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5026a;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5029d;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5033h;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5035j;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5036k;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5037l;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5038m;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5046q;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5047r;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5048s;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5065u;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5066v;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5069y;
import com.aliexpress.aer.core.mixer.experimental.view.functions.permissions.PermissionRequestFunction;
import com.aliexpress.aer.core.mixer.experimental.view.functions.shareImage.ShareImageFunction;
import com.aliexpress.aer.core.mixer.experimental.view.functions.system.C5063i;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.android.aerPaymentService.fusionFunctions.PaymentStartYandexPayFunction;
import eg.C14239c;
import ge0.C14821c;
import ge0.C14823e;
import gg.AbstractC14837a;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kd0.InterfaceC17746e;
import kd0.InterfaceC17752k;
import kg.C17766c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.android.agoo.common.AgooConstants;
import p219fg.AbstractC14488g;
import p332jg.C17501b;
import p364kf.C17759a;
import p487p7.InterfaceC20091a;
import p754xq.C23030d;
import qd0.AbstractC20463a;
import rd0.C20766f;
import rd0.InterfaceC20767g;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;
import se.AbstractC21520b;
import va0.AbstractC22454i;
import va0.C22471z;
import zd0.C23396b;

@Metadata(m57990d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002\u0093\u0001\b\u0016\u0018\u0000 ª\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004«\u0001¬\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\u000b\u001a\u00020\b*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0007J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J-\u00102\u001a\u0004\u0018\u0001012\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0006\u0012\u0004\u0018\u00010604H\u0014¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u0002012\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0007J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\u0007J\u0019\u0010C\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\bH\u0004¢\u0006\u0004\bF\u0010\u0007J\u000f\u0010G\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\u0007J\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010\u0007J\u000f\u0010I\u001a\u00020\bH\u0014¢\u0006\u0004\bI\u0010\u0007R\u001b\u0010O\u001a\u00020J8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001d\u0010S\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010L\u001a\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010TR\u001b\u0010Z\u001a\u00020V8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bW\u0010L\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010L\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010L\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010L\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010L\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010L\u001a\u0004\bq\u0010rR!\u0010y\u001a\b\u0012\u0004\u0012\u00020u0t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010L\u001a\u0004\bw\u0010xR\u001b\u0010}\u001a\u00020\u00128DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bz\u0010L\u001a\u0004\b{\u0010|R\u001f\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\bE\u0010L\u001a\u0005\b\u007f\u0010\u0080\u0001R!\u0010\u0084\u0001\u001a\u0004\u0018\u00010~8DX\u0084\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010L\u001a\u0006\b\u0083\u0001\u0010\u0080\u0001R*\u0010\u008a\u0001\u001a\u0004\u0018\u00010\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010$\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001d\u0010\u008d\u0001\u001a\u00020\u00128\u0014X\u0094D¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010T\u001a\u0005\b\u008c\u0001\u0010|R \u0010\u0092\u0001\u001a\u00030\u008e\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010L\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R.\u0010 \u0001\u001a\u0004\u0018\u0001052\t\u0010\u009b\u0001\u001a\u0004\u0018\u0001058B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R(\u0010£\u0001\u001a\u00020\u00122\u0007\u0010\u009b\u0001\u001a\u00020\u00128B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b¡\u0001\u0010|\"\u0005\b¢\u0001\u0010>R\u0016\u0010¥\u0001\u001a\u00020\u00128TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010|R\u0018\u0010©\u0001\u001a\u00030¦\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001¨\u0006\u00ad\u0001"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lkd0/k;", "Lcom/aliexpress/aer/core/mixer/experimental/view/r0;", "Lcom/aliexpress/aer/core/navigation/presenter/j;", "Lrd0/g;", "<init>", "()V", "", "h6", "Landroid/view/Window;", "c6", "(Landroid/view/Window;)V", "b6", "W5", "X5", "Landroidx/fragment/app/Fragment;", "parentFragment", "", "R5", "(Landroidx/fragment/app/Fragment;)Z", "f6", "e6", "d6", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "l6", "(Lcom/aliexpress/aer/core/mixer/experimental/view/o0;)V", "B5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "C5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "a6", "Lcom/aliexpress/aer/core/mixer/experimental/view/NewAerMixerView;", "h1", "()Lcom/aliexpress/aer/core/mixer/experimental/view/NewAerMixerView;", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "", "", "T4", "()Ljava/util/Map;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "isHandled", "G", "(Z)V", "K3", "L3", "Lp7/a;", "lifecycleOwner", "W0", "(Lp7/a;)V", "L0", "S5", "v3", "t3", "D5", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "A0", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "B0", "M5", "()Ljava/lang/Boolean;", "reloadOnAppear", "Z", "isViewCreatedJustNow", "Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;", "D0", "Q5", "()Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;", "viewModel", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/i;", "E0", "P5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/i;", "systemBarChanger", "Lcom/aliexpress/aer/core/mixer/experimental/view/delegates/SystemBarSavedState;", "F0", "O5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/delegates/SystemBarSavedState;", "statusBarState", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/k;", "G0", "G5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/functions/k;", "colorForStatusBar", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/j;", "H0", "F5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/functions/j;", "colorForNavigationBar", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/l;", "I0", "H5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/functions/l;", "colorForSystemElements", "", "Lcom/fusion/functions/c;", "J0", "L5", "()Ljava/util/List;", "nativeFunctions", "K0", "T5", "()Z", "isAutoMeasureEnabled", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "J5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "mixerArgsState", "M0", "E5", "args", "N0", "Lcom/aliexpress/aer/core/mixer/experimental/view/NewAerMixerView;", "K5", "i6", "(Lcom/aliexpress/aer/core/mixer/experimental/view/NewAerMixerView;)V", "mixerView", "O0", "a5", "isNative", "Lcom/aliexpress/aer/core/analytics/h;", "P0", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "com/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment$e", "Q0", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment$e;", "templateObserver", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment$b;", "R0", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment$b;", "windowState", "value", "N5", "()Ljava/lang/String;", "j6", "(Ljava/lang/String;)V", "reloadOnReturnPolicy", "I5", "g6", "forceReload", "Z4", "isModal", "Lkd0/e;", "A1", "()Lkd0/e;", "performanceAnalytics", "S0", "b", "a", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerMixerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerMixerFragment.kt\ncom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 FusionMixerViewModel.kt\nru/aliexpress/mixer/experimental/components/fusion/FusionMixerViewModelKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,592:1\n15#2,11:593\n130#3,2:604\n29#4,3:606\n1#5:609\n*S KotlinDebug\n*F\n+ 1 AerMixerFragment.kt\ncom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment\n*L\n88#1:593,11\n249#1:604,2\n544#1:606,3\n*E\n"})
/* loaded from: classes.dex */
public class AerMixerFragment extends AbstractC4774e implements InterfaceC17752k, InterfaceC5097r0, InterfaceC5175j, InterfaceC20767g {

    /* renamed from: S0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: T0 */
    public static final JsonPrimitive f17614T0 = AbstractC22454i.m71700c("");

    /* renamed from: A0, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy reloadOnAppear;

    /* renamed from: C0, reason: from kotlin metadata */
    public boolean isViewCreatedJustNow;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy systemBarChanger;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy statusBarState;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy colorForStatusBar;

    /* renamed from: H0, reason: from kotlin metadata */
    public final Lazy colorForNavigationBar;

    /* renamed from: I0, reason: from kotlin metadata */
    public final Lazy colorForSystemElements;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Lazy nativeFunctions;

    /* renamed from: K0, reason: from kotlin metadata */
    public final Lazy isAutoMeasureEnabled;

    /* renamed from: L0, reason: from kotlin metadata */
    public final Lazy mixerArgsState;

    /* renamed from: M0, reason: from kotlin metadata */
    public final Lazy args;

    /* renamed from: N0, reason: from kotlin metadata */
    public NewAerMixerView mixerView;

    /* renamed from: O0, reason: from kotlin metadata */
    public final boolean isNative;

    /* renamed from: P0, reason: from kotlin metadata */
    public final Lazy analytics;

    /* renamed from: Q0, reason: from kotlin metadata */
    public final C4984e templateObserver;

    /* renamed from: R0, reason: from kotlin metadata */
    public C4981b windowState;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ AerMixerFragment m20700b(Companion companion, MixerArgs mixerArgs, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            if ((i11 & 4) != 0) {
                z12 = false;
            }
            return companion.m20701a(mixerArgs, z11, z12);
        }

        /* renamed from: a */
        public final AerMixerFragment m20701a(MixerArgs args, boolean z11, boolean z12) {
            Intrinsics.checkNotNullParameter(args, "args");
            AerMixerFragment aerMixerFragment = new AerMixerFragment();
            JsonObject jsonObject = args.get_paramsJsonElement();
            if (jsonObject != null ? Intrinsics.areEqual(AbstractC14837a.m52028a(jsonObject, "analyticsNeedTrackPage"), Boolean.FALSE) : false) {
                args.putToParams("analyticsPageName", TrackUtil.curPage);
            }
            Bundle bundle = new Bundle();
            AbstractC4960b.m20546c(bundle, args);
            bundle.putBoolean("use_auto_measure_key", z11);
            bundle.putBoolean("isModal", z12);
            aerMixerFragment.m9642z4(bundle);
            AbstractC21520b.m69059d(aerMixerFragment, args.getOriginalUrl());
            return aerMixerFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$b */
    public static final class C4981b {

        /* renamed from: a */
        public final boolean f17633a;

        /* renamed from: b */
        public final Integer f17634b;

        /* renamed from: c */
        public final int f17635c;

        /* renamed from: d */
        public final int f17636d;

        /* renamed from: e */
        public final int f17637e;

        /* renamed from: f */
        public final boolean f17638f;

        /* renamed from: g */
        public final boolean f17639g;

        public C4981b(boolean z11, Integer num, int i11, int i12, int i13, boolean z12, boolean z13) {
            this.f17633a = z11;
            this.f17634b = num;
            this.f17635c = i11;
            this.f17636d = i12;
            this.f17637e = i13;
            this.f17638f = z12;
            this.f17639g = z13;
        }

        /* renamed from: a */
        public final boolean m20702a() {
            return this.f17633a;
        }

        /* renamed from: b */
        public final Integer m20703b() {
            return this.f17634b;
        }

        /* renamed from: c */
        public final int m20704c() {
            return this.f17636d;
        }

        /* renamed from: d */
        public final int m20705d() {
            return this.f17637e;
        }

        /* renamed from: e */
        public final int m20706e() {
            return this.f17635c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4981b)) {
                return false;
            }
            C4981b c4981b = (C4981b) obj;
            return this.f17633a == c4981b.f17633a && Intrinsics.areEqual(this.f17634b, c4981b.f17634b) && this.f17635c == c4981b.f17635c && this.f17636d == c4981b.f17636d && this.f17637e == c4981b.f17637e && this.f17638f == c4981b.f17638f && this.f17639g == c4981b.f17639g;
        }

        /* renamed from: f */
        public final boolean m20707f() {
            return this.f17639g;
        }

        /* renamed from: g */
        public final boolean m20708g() {
            return this.f17638f;
        }

        public int hashCode() {
            int iM11299a = AbstractC2394o.m11299a(this.f17633a) * 31;
            Integer num = this.f17634b;
            return ((((((((((iM11299a + (num == null ? 0 : num.hashCode())) * 31) + this.f17635c) * 31) + this.f17636d) * 31) + this.f17637e) * 31) + AbstractC2394o.m11299a(this.f17638f)) * 31) + AbstractC2394o.m11299a(this.f17639g);
        }

        public String toString() {
            return "WindowState(decorFitsSystemWindows=" + this.f17633a + ", layoutInDisplayCutoutMode=" + this.f17634b + ", systemBarsBehavior=" + this.f17635c + ", navigationBarColor=" + this.f17636d + ", statusBarColor=" + this.f17637e + ", isStatusBarVisible=" + this.f17638f + ", isNavigationBarVisible=" + this.f17639g + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$c */
    public static final class C4982c extends C4777h {

        /* renamed from: l */
        public boolean f17640l;

        public C4982c(AerMixerFragment aerMixerFragment, String str) {
            JsonObject jsonObject;
            Boolean boolM52028a;
            super(str);
            MixerArgs mixerArgsM20670E5 = aerMixerFragment.m20670E5();
            this.f17640l = (mixerArgsM20670E5 == null || (jsonObject = mixerArgsM20670E5.get_paramsJsonElement()) == null || (boolM52028a = AbstractC14837a.m52028a(jsonObject, "analyticsNeedTrackPage")) == null) ? true : boolM52028a.booleanValue();
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f17640l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f17640l;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$d */
    /* loaded from: classes4.dex */
    public static final class C4983d implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f17641a;

        /* renamed from: b */
        public final /* synthetic */ int f17642b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f17643c;

        public C4983d(Fragment fragment, int i11, Fragment fragment2) {
            this.f17641a = fragment;
            this.f17642b = i11;
            this.f17643c = fragment2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20978d(InterfaceC5141d.f17912a, this.f17641a, this.f17643c.m9502A2(), this.f17642b);
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$e */
    /* loaded from: classes4.dex */
    public static final class C4984e implements InterfaceC20943a {

        /* renamed from: a */
        public boolean f17644a;

        public C4984e() {
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: a */
        public void mo15927a(C20919c response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.f17644a = true;
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: b */
        public void mo15928b(C20919c source) {
            Intrinsics.checkNotNullParameter(source, "source");
            m20710g();
            if (this.f17644a) {
                this.f17644a = false;
                AbstractC4774e.m19931g5(AerMixerFragment.this, AbstractC14488g.m50989b(new C14823e(source)), false, false, 2, null);
            }
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: c */
        public void mo15929c(MixerResponseBody source) {
            Intrinsics.checkNotNullParameter(source, "source");
            m20710g();
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: d */
        public void mo15930d(Integer num, String str) {
            this.f17644a = false;
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: e */
        public void mo15931e(C20919c c20919c) {
            InterfaceC20943a.a.m67171e(this, c20919c);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: f */
        public void mo15932f(Integer num, String str) {
            AbstractC4774e.m19931g5(AerMixerFragment.this, AbstractC14488g.m50989b(new C14821c(num, str)), false, false, 2, null);
        }

        /* renamed from: g */
        public final void m20710g() {
            AerMixerFragment aerMixerFragment = AerMixerFragment.this;
            C23030d.m72944c(aerMixerFragment, aerMixerFragment.mo19544R4().m19967x());
        }
    }

    public AerMixerFragment() {
        super(0, 1, null);
        this.presenter = LazyKt.lazy(new C4983d(this, 0, this));
        this.reloadOnAppear = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20644Z5(this.f17854a);
            }
        });
        this.isViewCreatedJustNow = true;
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20653n6(this.f17857a);
            }
        });
        this.systemBarChanger = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20651m6(this.f17858a);
            }
        });
        this.statusBarState = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20648k6(this.f17682a);
            }
        });
        this.colorForStatusBar = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20665z5(this.f17684a);
            }
        });
        this.colorForNavigationBar = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20664y5(this.f17686a);
            }
        });
        this.colorForSystemElements = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20640A5(this.f17849a);
            }
        });
        this.nativeFunctions = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20643Y5(this.f17850a);
            }
        });
        this.isAutoMeasureEnabled = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AerMixerFragment.m20641U5(this.f17851a));
            }
        });
        this.mixerArgsState = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20642V5(this.f17852a);
            }
        });
        this.args = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20663x5(this.f17855a);
            }
        });
        this.analytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20661v5(this.f17856a);
            }
        });
        this.templateObserver = new C4984e();
    }

    /* renamed from: A5 */
    public static final C5037l m20640A5(AerMixerFragment aerMixerFragment) {
        return new C5037l(aerMixerFragment.m20680O5());
    }

    /* renamed from: U5 */
    public static final boolean m20641U5(AerMixerFragment aerMixerFragment) {
        Bundle bundleM9588h2 = aerMixerFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getBoolean("use_auto_measure_key");
        }
        return false;
    }

    /* renamed from: V5 */
    public static final MixerArgs m20642V5(AerMixerFragment aerMixerFragment) {
        Bundle bundleM9588h2 = aerMixerFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return AbstractC4960b.m20545b(bundleM9588h2);
        }
        return null;
    }

    /* renamed from: Y5 */
    public static final List m20643Y5(AerMixerFragment aerMixerFragment) {
        C5026a c5026a = new C5026a(aerMixerFragment.mo19544R4());
        InterfaceC5095q0 interfaceC5095q0M20668C5 = aerMixerFragment.m20668C5();
        byte b11 = 0;
        byte b12 = 0;
        C5029d c5029d = new C5029d(interfaceC5095q0M20668C5 != null ? interfaceC5095q0M20668C5.mo17727z0() : null, aerMixerFragment);
        Context contextM9619r4 = aerMixerFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        C5069y c5069y = new C5069y(contextM9619r4);
        Context contextM9619r42 = aerMixerFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r42, "requireContext(...)");
        C5048s c5048s = new C5048s(contextM9619r42);
        C5047r c5047r = new C5047r(new WeakReference(aerMixerFragment.m9613p4()));
        Context contextM9619r43 = aerMixerFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r43, "requireContext(...)");
        C5065u c5065u = new C5065u(contextM9619r43);
        C5033h c5033h = new C5033h(b12 == true ? 1 : 0, 1, b11 == true ? 1 : 0);
        InterfaceC5095q0 interfaceC5095q0M20668C52 = aerMixerFragment.m20668C5();
        C5038m c5038m = new C5038m(interfaceC5095q0M20668C52 != null ? interfaceC5095q0M20668C52.mo17727z0() : null);
        C5036k c5036kM20672G5 = aerMixerFragment.m20672G5();
        C5035j c5035jM20671F5 = aerMixerFragment.m20671F5();
        C5037l c5037lM20673H5 = aerMixerFragment.m20673H5();
        Context contextM9619r44 = aerMixerFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r44, "requireContext(...)");
        return CollectionsKt.mutableListOf(c5026a, c5029d, c5069y, c5048s, c5047r, c5065u, c5033h, c5038m, c5036kM20672G5, c5035jM20671F5, c5037lM20673H5, new ShareImageFunction(contextM9619r44, AbstractC2180w.m10425a(aerMixerFragment)), new C5046q(new WeakReference(aerMixerFragment)), new C17766c(new WeakReference(aerMixerFragment.mo20627C0())), new PaymentStartYandexPayFunction(new WeakReference(aerMixerFragment)), new C17501b(new WeakReference(aerMixerFragment)), new C5066v(new WeakReference(aerMixerFragment)));
    }

    /* renamed from: Z5 */
    public static final Boolean m20644Z5(AerMixerFragment aerMixerFragment) {
        JsonObject jsonObject;
        MixerArgs mixerArgsM20670E5 = aerMixerFragment.m20670E5();
        if (mixerArgsM20670E5 == null || (jsonObject = mixerArgsM20670E5.get_paramsJsonElement()) == null) {
            return null;
        }
        return AbstractC14837a.m52028a(jsonObject, "reloadOnAppear");
    }

    /* renamed from: k6 */
    public static final SystemBarSavedState m20648k6(AerMixerFragment aerMixerFragment) {
        Lifecycle lifecycleMo1133U1 = aerMixerFragment.mo1133U1();
        Intrinsics.checkNotNullExpressionValue(lifecycleMo1133U1, "<get-lifecycle>(...)");
        return new SystemBarSavedState(lifecycleMo1133U1, aerMixerFragment.m20681P5(), aerMixerFragment.mo20682Q5().m20564r1());
    }

    /* renamed from: m6 */
    public static final C5063i m20651m6(AerMixerFragment aerMixerFragment) {
        return new C5063i(aerMixerFragment);
    }

    /* renamed from: n6 */
    public static final NewAerMixerViewModel m20653n6(AerMixerFragment aerMixerFragment) {
        MixerArgs mixerArgsM20670E5 = aerMixerFragment.m20670E5();
        if (mixerArgsM20670E5 != null) {
            return (NewAerMixerViewModel) new C2169q0(aerMixerFragment, new C4969e(mixerArgsM20670E5)).m10405a(NewAerMixerViewModel.class);
        }
        throw new IllegalArgumentException("MixerArgs are required");
    }

    /* renamed from: v5 */
    public static final C4982c m20661v5(final AerMixerFragment aerMixerFragment) {
        String path;
        JsonObject jsonObject;
        MixerArgs mixerArgsM20670E5 = aerMixerFragment.m20670E5();
        if (mixerArgsM20670E5 == null || (jsonObject = mixerArgsM20670E5.get_paramsJsonElement()) == null || (path = AbstractC14837a.m52029b(jsonObject, "analyticsPageName")) == null) {
            MixerArgs mixerArgsM20670E52 = aerMixerFragment.m20670E5();
            path = mixerArgsM20670E52 != null ? mixerArgsM20670E52.getPath() : null;
            if (path == null) {
                path = "AerMixerPageNotSpecified";
            }
        }
        C4982c c4982c = new C4982c(aerMixerFragment, path);
        c4982c.m19959J(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerFragment.m20662w5(this.f17853a);
            }
        });
        return c4982c;
    }

    /* renamed from: w5 */
    public static final AerMixerFragment m20662w5(AerMixerFragment aerMixerFragment) {
        return aerMixerFragment;
    }

    /* renamed from: x5 */
    public static final MixerArgs m20663x5(AerMixerFragment aerMixerFragment) {
        return aerMixerFragment.m20675J5();
    }

    /* renamed from: y5 */
    public static final C5035j m20664y5(AerMixerFragment aerMixerFragment) {
        return new C5035j(aerMixerFragment.m20680O5());
    }

    /* renamed from: z5 */
    public static final C5036k m20665z5(AerMixerFragment aerMixerFragment) {
        return new C5036k(aerMixerFragment.m20680O5());
    }

    @Override // kd0.InterfaceC17752k
    /* renamed from: A1 */
    public InterfaceC17746e mo20666A1() {
        return mo20682Q5();
    }

    /* renamed from: B5 */
    public final InterfaceC5091o0 m20667B5() {
        InterfaceC5095q0 interfaceC5095q0M20668C5;
        LayoutInflater.Factory factoryM9613p4 = m9613p4();
        InterfaceC5091o0 interfaceC5091o0 = factoryM9613p4 instanceof InterfaceC5091o0 ? (InterfaceC5091o0) factoryM9613p4 : null;
        if (interfaceC5091o0 != null) {
            return interfaceC5091o0;
        }
        if (!C5291c.m21537t().m21498c() || (interfaceC5095q0M20668C5 = m20668C5()) == null) {
            return null;
        }
        return interfaceC5095q0M20668C5.mo17727z0();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* renamed from: C5 */
    public final InterfaceC5095q0 m20668C5() {
        Fragment fragmentM9640z2 = m9640z2();
        AerMixerBottomSheetFragment aerMixerBottomSheetFragment = fragmentM9640z2 instanceof AerMixerBottomSheetFragment ? (AerMixerBottomSheetFragment) fragmentM9640z2 : null;
        if (aerMixerBottomSheetFragment != null) {
            return aerMixerBottomSheetFragment;
        }
        LayoutInflater.Factory factoryM9613p4 = m9613p4();
        if (factoryM9613p4 instanceof InterfaceC5095q0) {
            return (InterfaceC5095q0) factoryM9613p4;
        }
        return null;
    }

    /* renamed from: D5 */
    public void mo20669D5() {
        if (C17759a.m57828X()) {
            NewMixerViewModel.m67060Q0(mo20682Q5(), false, null, null, null, null, null, false, 127, null);
            return;
        }
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        AerMixerActivity aerMixerActivity = fragmentActivityM9576d2 instanceof AerMixerActivity ? (AerMixerActivity) fragmentActivityM9576d2 : null;
        if (aerMixerActivity != null) {
            aerMixerActivity.m20588p2();
        } else {
            NewMixerViewModel.m67060Q0(mo20682Q5(), false, null, null, null, null, null, false, 127, null);
        }
    }

    /* renamed from: E5 */
    public final MixerArgs m20670E5() {
        return (MixerArgs) this.args.getValue();
    }

    /* renamed from: F5 */
    public final C5035j m20671F5() {
        return (C5035j) this.colorForNavigationBar.getValue();
    }

    @Override // rd0.InterfaceC20767g
    /* renamed from: G */
    public void mo20628G(boolean isHandled) {
        InterfaceC2770e interfaceC2770eM9640z2 = m9640z2();
        InterfaceC20767g interfaceC20767g = interfaceC2770eM9640z2 instanceof InterfaceC20767g ? (InterfaceC20767g) interfaceC2770eM9640z2 : null;
        if (interfaceC20767g != null) {
            interfaceC20767g.mo20628G(isHandled);
        }
        if (isHandled) {
            C20766f.f61365a.m66501e(this);
        } else {
            C20766f.f61365a.m66500d(this);
        }
    }

    /* renamed from: G5 */
    public final C5036k m20672G5() {
        return (C5036k) this.colorForStatusBar.getValue();
    }

    /* renamed from: H5 */
    public final C5037l m20673H5() {
        return (C5037l) this.colorForSystemElements.getValue();
    }

    /* renamed from: I5 */
    public final boolean m20674I5() {
        return mo20682Q5().m20561o1();
    }

    /* renamed from: J5 */
    public final MixerArgs m20675J5() {
        return (MixerArgs) this.mixerArgsState.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        JsonObject jsonObject;
        super.mo788K3();
        MixerArgs mixerArgsM20670E5 = m20670E5();
        if ((mixerArgsM20670E5 == null || (jsonObject = mixerArgsM20670E5.get_paramsJsonElement()) == null) ? false : Intrinsics.areEqual(AbstractC14837a.m52028a(jsonObject, "immersiveMode"), Boolean.TRUE)) {
            m20696h6();
        }
        mo20682Q5().m67093K0();
    }

    /* renamed from: K5, reason: from getter */
    public NewAerMixerView getMixerView() {
        return this.mixerView;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: L0 */
    public void mo17185L0(InterfaceC20091a lifecycleOwner) {
        super.mo17185L0(lifecycleOwner);
        m20687X5();
        m20692e6();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        m20689b6();
        super.mo9535L3();
        mo20682Q5().m67094L0();
        if (AbstractC20463a.m65446a(this) && C17759a.m57808F0()) {
            m20691d6();
        }
    }

    /* renamed from: L5 */
    public final List m20677L5() {
        return (List) this.nativeFunctions.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        this.isViewCreatedJustNow = true;
        Fragment fragmentM9640z2 = m9640z2();
        if (fragmentM9640z2 != null) {
            AerMixerBottomSheetFragment aerMixerBottomSheetFragment = fragmentM9640z2 instanceof AerMixerBottomSheetFragment ? (AerMixerBottomSheetFragment) fragmentM9640z2 : null;
            if (aerMixerBottomSheetFragment != null) {
                aerMixerBottomSheetFragment.m20633f6(mo20695h1());
            }
        }
        m20684S5();
    }

    /* renamed from: M5 */
    public final Boolean m20678M5() {
        return (Boolean) this.reloadOnAppear.getValue();
    }

    /* renamed from: N5 */
    public final String m20679N5() {
        return mo20682Q5().m20563q1();
    }

    /* renamed from: O5 */
    public final SystemBarSavedState m20680O5() {
        return (SystemBarSavedState) this.statusBarState.getValue();
    }

    /* renamed from: P5 */
    public final C5063i m20681P5() {
        return (C5063i) this.systemBarChanger.getValue();
    }

    /* renamed from: Q5 */
    public NewAerMixerViewModel mo20682Q5() {
        return (NewAerMixerViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4 */
    public C4777h mo19544R4() {
        return (C4777h) this.analytics.getValue();
    }

    /* renamed from: R5 */
    public final boolean m20683R5(Fragment parentFragment) {
        if (parentFragment == null) {
            return false;
        }
        if (parentFragment instanceof DialogInterfaceOnCancelListenerC2066k) {
            return true;
        }
        return m20683R5(parentFragment.m9640z2());
    }

    /* renamed from: S5 */
    public final void m20684S5() {
        InterfaceC5091o0 interfaceC5091o0M20667B5 = m20667B5();
        m20699l6(interfaceC5091o0M20667B5);
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new AerMixerFragment$initMixerScreenHostListeners$1(this, interfaceC5091o0M20667B5, null), 3, null);
        InterfaceC2178v interfaceC2178vM9551T22 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T22, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T22), null, null, new AerMixerFragment$initMixerScreenHostListeners$2(this, interfaceC5091o0M20667B5, null), 3, null);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: T4 */
    public Map mo19937T4() {
        String path;
        String strRemovePrefix;
        MixerArgs mixerArgsM20670E5 = m20670E5();
        if (mixerArgsM20670E5 == null || (path = mixerArgsM20670E5.getPath()) == null || (strRemovePrefix = StringsKt.removePrefix(path, (CharSequence) "/")) == null) {
            return MapsKt.emptyMap();
        }
        C4703a0 c4703a0 = C4703a0.f16986c;
        MixerArgs mixerArgsM20670E52 = m20670E5();
        Pair pairM57998to = TuplesKt.m57998to(AgooConstants.MESSAGE_BODY, mixerArgsM20670E52 != null ? mixerArgsM20670E52.getBodyJsonElement() : null);
        MixerArgs mixerArgsM20670E53 = m20670E5();
        Pair pairM57998to2 = TuplesKt.m57998to("params", mixerArgsM20670E53 != null ? mixerArgsM20670E53.get_paramsJsonElement() : null);
        MixerArgs mixerArgsM20670E54 = m20670E5();
        return c4703a0.m20170a(strRemovePrefix, MapsKt.mapOf(pairM57998to, pairM57998to2, TuplesKt.m57998to("query", mixerArgsM20670E54 != null ? mixerArgsM20670E54.getQuery() : null)));
    }

    /* renamed from: T5 */
    public final boolean m20685T5() {
        return ((Boolean) this.isAutoMeasureEnabled.getValue()).booleanValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: W0 */
    public void mo17186W0(InterfaceC20091a lifecycleOwner) {
        super.mo17186W0(lifecycleOwner);
        m20686W5();
        m20693f6();
        if (!this.isViewCreatedJustNow || m20679N5() != null || m20674I5()) {
            m20688a6();
        }
        this.isViewCreatedJustNow = false;
        m20698j6(null);
    }

    /* renamed from: W5 */
    public final void m20686W5() {
        mo20682Q5().m20569z1();
    }

    /* renamed from: X5 */
    public final void m20687X5() {
        mo20682Q5().m20568y1();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: Z4 */
    public boolean getIsModal() {
        Bundle bundleM9588h2 = m9588h2();
        return (bundleM9588h2 == null || bundleM9588h2.getBoolean("isModal")) && needTrack();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: a5, reason: from getter */
    public boolean getIsNative() {
        return this.isNative;
    }

    /* renamed from: a6 */
    public final void m20688a6() {
        if (Intrinsics.areEqual(m20679N5(), "never")) {
            return;
        }
        if (Intrinsics.areEqual(m20679N5(), "manual")) {
            C23396b c23396bM67121z0 = mo20682Q5().m67121z0();
            C22471z c22471z = new C22471z();
            Unit unit = Unit.INSTANCE;
            C23396b.m74045g(c23396bM67121z0, "mixer.manualReloadOnReturn", c22471z.m71745a(), null, 4, null);
            return;
        }
        if (Intrinsics.areEqual(m20679N5(), "screen") || Intrinsics.areEqual(m20678M5(), Boolean.TRUE) || m20674I5()) {
            mo20669D5();
            m20694g6(false);
        }
    }

    /* renamed from: b6 */
    public final void m20689b6() {
        Window window = m9613p4().getWindow();
        C4981b c4981b = this.windowState;
        if (c4981b == null) {
            return;
        }
        window.setStatusBarColor(c4981b.m20705d());
        window.setNavigationBarColor(c4981b.m20704c());
        AbstractC1691m0.m7661b(window, c4981b.m20702a());
        C1707u0 c1707u0 = new C1707u0(window, window.getDecorView());
        if (c4981b.m20708g()) {
            c1707u0.m7712g(WindowInsetsCompat.Type.m7482f());
        }
        if (c4981b.m20707f()) {
            c1707u0.m7712g(WindowInsetsCompat.Type.m7481e());
        }
        c1707u0.m7711f(c4981b.m20706e());
        if (Build.VERSION.SDK_INT < 28 || c4981b.m20703b() == null) {
            return;
        }
        window.getAttributes().layoutInDisplayCutoutMode = c4981b.m20703b().intValue();
    }

    /* renamed from: c6 */
    public final void m20690c6(Window window) {
        boolean zM7203E = ViewCompat.m7203E(window.getDecorView());
        C1707u0 c1707u0 = new C1707u0(window, window.getDecorView());
        WindowInsetsCompat windowInsetsCompatM7225P = ViewCompat.m7225P(window.getDecorView());
        boolean zM7470q = windowInsetsCompatM7225P != null ? windowInsetsCompatM7225P.m7470q(WindowInsetsCompat.Type.m7482f()) : true;
        boolean zM7470q2 = windowInsetsCompatM7225P != null ? windowInsetsCompatM7225P.m7470q(WindowInsetsCompat.Type.m7481e()) : true;
        Integer numValueOf = Build.VERSION.SDK_INT >= 28 ? Integer.valueOf(window.getAttributes().layoutInDisplayCutoutMode) : null;
        this.windowState = new C4981b(zM7203E, numValueOf, c1707u0.m7706a(), window.getNavigationBarColor(), window.getStatusBarColor(), zM7470q, zM7470q2);
    }

    /* renamed from: d6 */
    public final void m20691d6() {
        C23396b.m74045g(mo20682Q5().m67121z0(), "screenDidCloseMixerEvent", f17614T0, null, 4, null);
    }

    /* renamed from: e6 */
    public final void m20692e6() {
        C23396b.m74045g(mo20682Q5().m67121z0(), "mixer.visibility.screenDidBecomeInvisible", f17614T0, null, 4, null);
    }

    /* renamed from: f6 */
    public final void m20693f6() {
        C23396b.m74045g(mo20682Q5().m67121z0(), "mixer.visibility.screenDidBecomeVisible", f17614T0, null, 4, null);
    }

    /* renamed from: g6 */
    public final void m20694g6(boolean z11) {
        mo20682Q5().m20566w1(z11);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5097r0
    /* renamed from: h1 */
    public NewAerMixerView mo20695h1() {
        NewAerMixerView mixerView = getMixerView();
        Intrinsics.checkNotNull(mixerView);
        return mixerView;
    }

    /* renamed from: h6 */
    public final void m20696h6() {
        Window window = m9613p4().getWindow();
        Intrinsics.checkNotNull(window);
        m20690c6(window);
        if (Build.VERSION.SDK_INT >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
        }
        C1707u0 c1707u0 = new C1707u0(window, window.getDecorView());
        c1707u0.m7711f(1);
        c1707u0.m7707b(WindowInsetsCompat.Type.m7482f() | WindowInsetsCompat.Type.m7481e());
        AbstractC1691m0.m7661b(window, false);
        window.setNavigationBarColor(0);
        window.setStatusBarColor(0);
    }

    /* renamed from: i6 */
    public void m20697i6(NewAerMixerView newAerMixerView) {
        this.mixerView = newAerMixerView;
    }

    /* renamed from: j6 */
    public final void m20698j6(String str) {
        mo20682Q5().m20567x1(str);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        if (m20683R5(m9640z2())) {
            mo19544R4().mo19494G(false);
        }
    }

    /* renamed from: l6 */
    public final void m20699l6(InterfaceC5091o0 mixerNavigationController) {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new AerMixerFragment$subscribeToCloseFlow$1(this, mixerNavigationController, null), 3, null);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        mo20682Q5().m67115s0(C5089n0.class, new C5089n0(this, mo20682Q5(), mo19544R4(), CollectionsKt.plus((Collection<? extends PermissionRequestFunction>) m20677L5(), new PermissionRequestFunction(this))));
        mo20682Q5().m67114r0(this.templateObserver);
        AbstractC4972h.m20579a(mo20682Q5(), m20670E5());
        m20680O5().m20840e(getVisibilityLifecycle());
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C14239c c14239cM50304c = C14239c.m50304c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(c14239cM50304c, "inflate(...)");
        m20697i6(c14239cM50304c.f42063b);
        c14239cM50304c.f42063b.setViewModel(mo20682Q5());
        c14239cM50304c.f42063b.setAutoMeasureEnabled(m20685T5());
        return c14239cM50304c.getRoot();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        super.mo9624t3();
        mo20682Q5().m67099R0(this.templateObserver);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        Fragment fragmentM9640z2 = m9640z2();
        if (fragmentM9640z2 != null) {
            AerMixerBottomSheetFragment aerMixerBottomSheetFragment = fragmentM9640z2 instanceof AerMixerBottomSheetFragment ? (AerMixerBottomSheetFragment) fragmentM9640z2 : null;
            if (aerMixerBottomSheetFragment != null) {
                aerMixerBottomSheetFragment.m20632e6(mo20695h1());
            }
        }
        m20697i6(null);
        super.mo792v3();
    }
}
