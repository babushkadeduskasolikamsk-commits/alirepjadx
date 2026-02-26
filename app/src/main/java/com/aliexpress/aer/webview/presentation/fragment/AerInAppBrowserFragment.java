package com.aliexpress.aer.webview.presentation.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.util.TypedValueCompat;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.view.AbstractC0472t;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.Lifecycle;
import bo.C3436a;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.AbstractC4769b0;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4835z;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.analytics.crashlytics.GcpWasOpenedException;
import com.aliexpress.aer.core.analytics.crashlytics.TryingToOpenGcpException;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.firebase.utils.AbstractC4884d;
import com.aliexpress.aer.core.firebase.utils.WebViewKnownCallLocationException;
import com.aliexpress.aer.core.mediapicker.ExtensionsKt;
import com.aliexpress.aer.core.mediapicker.InterfaceC4892e;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.webview.domain.bridge.LoginEventHandler;
import com.aliexpress.aer.webview.domain.interceptors.InterceptionError;
import com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters;
import com.aliexpress.aer.webview.domain.usecase.C7544a;
import com.aliexpress.aer.webview.domain.usecase.C7545b;
import com.aliexpress.aer.webview.domain.usecase.C7558o;
import com.aliexpress.aer.webview.domain.usecase.C7564u;
import com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity;
import com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel;
import com.aliexpress.aer.webview.presentation.utils.WebViewSslErrorProcessor;
import com.aliexpress.aer.webview.presentation.view.AerCustomWebView;
import com.aliexpress.aer.webview.presentation.view.AerInAppBrowserToolbar;
import com.aliexpress.aer.webview.presentation.view.AerSwipeRefreshLayout;
import com.aliexpress.aer.webview.presentation.webview.AbstractC7623i;
import com.aliexpress.aer.webview.presentation.webview.AerWebViewClient;
import com.aliexpress.aer.webview.presentation.webview.InterfaceC7618d;
import com.aliexpress.module.webview.SimpleWebViewActivity;
import com.aliexpress.service.nav.Nav;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import fo.C14525g;
import io.AbstractC16832h;
import io.C15422a;
import io.C16828d;
import io.C16833i;
import io.InterfaceC16835k;
import java.io.File;
import java.util.ArrayList;
import kd0.C17742a;
import kd0.InterfaceC17746e;
import kd0.InterfaceC17752k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18514w;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import no.C19491b;
import org.jetbrains.annotations.NotNull;
import p194eo.AbstractC14282g;
import p194eo.C14280e;
import p194eo.C14283h;
import p248go.C14936a;
import p248go.C14940e;
import p248go.InterfaceC14937b;
import p268hf.C15113a;
import p268hf.InterfaceC15115c;
import p364kf.C17759a;
import p368ko.InterfaceC17808a;
import p460og.C19661b;
import p462oi.AbstractC19674a;
import p467oo.C19840a;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p598s2.C21374c;
import p607sp.AbstractC21585b;
import p649uj.AbstractC22255g;
import p715wn.AbstractC22788b;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p818zj.C23423c;
import pe.C20167d;
import rd0.C20766f;
import ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\u0097\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b*\u0005P§\u0001ô\u0001\b\u0007\u0018\u0000 \u008d\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0006\u008e\u0002\u008f\u0002\u0090\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u001d\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J'\u0010%\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010,\u001a\u00020\u000b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010\bJ'\u00102\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0004\b4\u0010\bJ\u000f\u00105\u001a\u00020\u000bH\u0002¢\u0006\u0004\b5\u0010\bJ\u0017\u00106\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u0010\u0018J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u0015H\u0002¢\u0006\u0004\b<\u0010\u0018J\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0004\bA\u0010\bJ\u000f\u0010B\u001a\u00020\u000bH\u0002¢\u0006\u0004\bB\u0010\bJ\u000f\u0010C\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010\bJ\u000f\u0010D\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010\bJ\u0017\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u000bH\u0002¢\u0006\u0004\bI\u0010\bJ\u000f\u0010J\u001a\u00020\u000bH\u0002¢\u0006\u0004\bJ\u0010\bJ\u000f\u0010K\u001a\u00020\u000bH\u0002¢\u0006\u0004\bK\u0010\bJ\u0017\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020LH\u0003¢\u0006\u0004\bN\u0010OJ\u000f\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u000bH\u0002¢\u0006\u0004\bS\u0010\bJ)\u0010X\u001a\u00020\u000b2\u0018\u0010W\u001a\u0014\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020V0TH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0019\u0010^\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b^\u0010\u0018J\u001b\u0010_\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010c\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u000bH\u0002¢\u0006\u0004\be\u0010\bJ\u001f\u0010f\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020hH\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\tH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u0019\u0010t\u001a\u00020\u000b2\b\u0010s\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0004\bt\u0010uJ+\u0010z\u001a\u00020U2\u0006\u0010w\u001a\u00020v2\b\u0010y\u001a\u0004\u0018\u00010x2\b\u0010s\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0004\bz\u0010{J!\u0010}\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020U2\b\u0010s\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\u00020\u000b2\u0006\u0010\u007f\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\rJ\u0013\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\"\u0010\u0084\u0001\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J$\u0010\u0088\u0001\u001a\u00020\u000b2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J-\u0010\u008c\u0001\u001a\u00020\u000b2\u0007\u0010\u008a\u0001\u001a\u00020\u00152\b\u0010\u008b\u0001\u001a\u00030\u0086\u00012\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J$\u0010\u0090\u0001\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0011\u0010\u0092\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0092\u0001\u0010\bJ\u0011\u0010\u0093\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\bJ\u0011\u0010\u0094\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0094\u0001\u0010\bJ\u0011\u0010\u0095\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0095\u0001\u0010\bR\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R!\u0010¦\u0001\u001a\u00030¡\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010ª\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R+\u0010\u00ad\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u000b0T8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0018\u0010±\u0001\u001a\u00030®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010µ\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¹\u0001\u001a\u00030¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R \u0010½\u0001\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0001\u0010£\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010Á\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R!\u0010Æ\u0001\u001a\u00030Â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÃ\u0001\u0010£\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001a\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R!\u0010Ñ\u0001\u001a\u00030Í\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010£\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001a\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001a\u0010Ü\u0001\u001a\u00030Ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R!\u0010á\u0001\u001a\u00030Ý\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÞ\u0001\u0010£\u0001\u001a\u0006\bß\u0001\u0010à\u0001R\u001a\u0010å\u0001\u001a\u00030â\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u001c\u0010é\u0001\u001a\u0005\u0018\u00010æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u0019\u0010ì\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R!\u0010ñ\u0001\u001a\u00030í\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bî\u0001\u0010£\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R-\u0010ó\u0001\u001a\u0016\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020V\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010¬\u0001R\u0018\u0010÷\u0001\u001a\u00030ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0018\u0010û\u0001\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u0016\u0010ý\u0001\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bü\u0001\u0010mR\u0018\u0010\u0080\u0002\u001a\u00030Ç\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0018\u0010\u0084\u0002\u001a\u00030\u0081\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0016\u0010\u0086\u0002\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010mR\u0018\u0010\u0088\u0002\u001a\u00030\u0086\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bê\u0001\u0010\u0087\u0002R\u0018\u0010\u008c\u0002\u001a\u00030\u0089\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002¨\u0006\u0091\u0002"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lio/k;", "", "Lli/a;", "Lli/b;", "Lkd0/k;", "<init>", "()V", "", "isCold", "", "h6", "(Z)V", "D6", "Lkotlin/coroutines/Continuation;", "Leo/b;", "permissionContinuation", "Q6", "(Lkotlin/coroutines/Continuation;)V", "E6", "", "url", "B6", "(Ljava/lang/String;)V", "", "postData", "O6", "(Ljava/lang/String;[B)V", "Leo/h;", "share", "g7", "(Leo/h;)V", "h7", "Ljava/io/File;", "file", "mimeType", "f7", "(Leo/h;Ljava/io/File;Ljava/lang/String;)V", "v7", "(Leo/h;)Leo/h;", "Lkotlinx/coroutines/w;", "Lcom/aliexpress/aer/webview/domain/bridge/LoginEventHandler$LoginResult;", IWaStat.KEY_VERIFY_RESULT, "l7", "(Lkotlinx/coroutines/w;)V", "m7", "Leo/g;", "reason", "toolbarColorHex", "N6", "(Leo/g;Ljava/lang/String;Ljava/lang/String;)V", "H6", "F6", "J6", "Lcom/aliexpress/aer/webview/domain/usecase/AerWebViewParameters$c;", "config", "n6", "(Lcom/aliexpress/aer/webview/domain/usecase/AerWebViewParameters$c;)V", "text", "o6", "Landroid/net/Uri;", "phoneNumber", "m6", "(Landroid/net/Uri;)V", "M6", "G6", "K6", "L6", "Lcom/aliexpress/aer/core/mediapicker/model/MediaResult;", "mediaResult", "I6", "(Lcom/aliexpress/aer/core/mediapicker/model/MediaResult;)V", "P6", "X6", "T6", "Lcom/aliexpress/aer/webview/presentation/view/AerCustomWebView;", "webView", "d7", "(Lcom/aliexpress/aer/webview/presentation/view/AerCustomWebView;)V", "com/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment$d", "z6", "()Lcom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment$d;", "n7", "Lkotlin/Function2;", "Landroid/view/View;", "Landroidx/core/view/WindowInsetsCompat;", "handler", "k6", "(Lkotlin/jvm/functions/Function2;)V", "Ls2/c;", "systemInsets", "S6", "(Ls2/c;)V", "p7", "A6", "(Ljava/lang/String;)Z", "Lcom/aliexpress/aer/kernel/design/errorviews/a;", "errorType", "k7", "(Lcom/aliexpress/aer/kernel/design/errorviews/a;)V", "y6", "x6", "(Ljava/lang/String;Ljava/lang/String;)V", "Leo/e;", "pageAnalyticsParams", "o7", "(Leo/e;)V", "j7", "()Z", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "hidden", "y3", "Landroidx/fragment/app/FragmentManager;", "l1", "()Landroidx/fragment/app/FragmentManager;", "v0", "(Leo/g;Ljava/lang/String;)V", "", "statusCode", "y0", "(ILjava/lang/String;)V", "description", "errorCode", "q0", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/aliexpress/aer/webview/domain/interceptors/InterceptionError;", "error", "F1", "(Ljava/lang/String;Lcom/aliexpress/aer/webview/domain/interceptors/InterceptionError;)V", "E3", "v3", "t3", "w3", "Lgo/a;", "A0", "Lgo/a;", "analyticsService", "Lcom/aliexpress/aer/webview/presentation/webview/AerWebViewClient;", "B0", "Lcom/aliexpress/aer/webview/presentation/webview/AerWebViewClient;", "webViewClient", "C0", "Ljava/lang/String;", "currentUrl", "Lio/a;", "D0", "Lkotlin/Lazy;", "p6", "()Lio/a;", "analytics", "com/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment$e", "E0", "Lcom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment$e;", "navigationTracker", "F0", "Lkotlin/jvm/functions/Function2;", "sendMessageToWebView", "Lcom/aliexpress/aer/webview/domain/usecase/a;", "G0", "Lcom/aliexpress/aer/webview/domain/usecase/a;", "buildCustomTabsIntent", "Lcom/aliexpress/aer/webview/domain/usecase/b;", "H0", "Lcom/aliexpress/aer/webview/domain/usecase/b;", "buildCustomTabsIntentForVideo", "Lcom/aliexpress/aer/webview/domain/usecase/u;", "I0", "Lcom/aliexpress/aer/webview/domain/usecase/u;", "updateAbTestIdCookie", "J0", "u6", "()Landroid/net/Uri;", "uri", "Lio/d;", "K0", "Lio/d;", "contactsPermissionHandler", "Loo/a;", "L0", "t6", "()Loo/a;", "sharing", "Lbo/a;", "M0", "Lbo/a;", "_binding", "N0", "Lcom/aliexpress/aer/webview/presentation/view/AerCustomWebView;", "Lcom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserViewModel;", "O0", "v6", "()Lcom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserViewModel;", "viewModel", "P0", "Landroid/os/Bundle;", "webViewBundle", "Lgo/b;", "Q0", "Lgo/b;", "geolocationService", "Lcom/aliexpress/aer/core/mediapicker/e;", "R0", "Lcom/aliexpress/aer/core/mediapicker/e;", "mediaRequestLauncher", "Lno/b;", "S0", "s6", "()Lno/b;", "mediaProvider", "Landroid/webkit/WebChromeClient;", "T0", "Landroid/webkit/WebChromeClient;", "webChromeClient", "Lio/i;", "U0", "Lio/i;", "mediaRequestHandler", "V0", "Z", "isFinishing", "Lcom/aliexpress/aer/webview/presentation/utils/WebViewSslErrorProcessor;", "W0", "w6", "()Lcom/aliexpress/aer/webview/presentation/utils/WebViewSslErrorProcessor;", "webViewSslErrorProcessor", "X0", "currentInsetsHandler", "com/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment$c", "Y0", "Lcom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment$c;", "backPressedCallback", "Lcom/aliexpress/aer/webview/domain/usecase/o;", "Z0", "Lcom/aliexpress/aer/webview/domain/usecase/o;", "isUrlInPullToRefreshBlacklist", "r6", "fragmentNotRemovingOrDetached", "q6", "()Lbo/a;", "binding", "Lkd0/e;", "A1", "()Lkd0/e;", "performanceAnalytics", "W4", "reportLocalAnalyticsPageEvents", "()I", "fragmentContainerId", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "a1", "a", "WebViewBackPressException", "b", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
@SourceDebugExtension({"SMAP\nAerInAppBrowserFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerInAppBrowserFragment.kt\ncom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 GcpExceptionHandler.kt\ncom/aliexpress/aer/core/analytics/GcpExceptionHandler\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CoroutineExtensions.kt\ncom/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt\n+ 6 Uri.kt\nandroidx/core/net/UriKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1035:1\n106#2,15:1036\n26#3,18:1051\n1#4:1069\n30#5,6:1070\n12#5,13:1076\n29#6:1089\n262#7,2:1090\n262#7,2:1092\n262#7,2:1094\n*S KotlinDebug\n*F\n+ 1 AerInAppBrowserFragment.kt\ncom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment\n*L\n197#1:1036,15\n278#1:1051,18\n382#1:1070,6\n426#1:1076,13\n467#1:1089\n577#1:1090,2\n964#1:1092,2\n970#1:1094,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AerInAppBrowserFragment extends AbstractC4774e implements InterfaceC16835k, InterfaceC18927a, InterfaceC18928b, InterfaceC17752k {

    /* renamed from: a1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: A0, reason: from kotlin metadata */
    public final C14936a analyticsService;

    /* renamed from: B0, reason: from kotlin metadata */
    public AerWebViewClient webViewClient;

    /* renamed from: C0, reason: from kotlin metadata */
    public String currentUrl;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy analytics;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C7575e navigationTracker;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Function2 sendMessageToWebView;

    /* renamed from: G0, reason: from kotlin metadata */
    public final C7544a buildCustomTabsIntent;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C7545b buildCustomTabsIntentForVideo;

    /* renamed from: I0, reason: from kotlin metadata */
    public final C7564u updateAbTestIdCookie;

    /* renamed from: J0, reason: from kotlin metadata */
    public final Lazy uri;

    /* renamed from: K0, reason: from kotlin metadata */
    public final C16828d contactsPermissionHandler;

    /* renamed from: L0, reason: from kotlin metadata */
    public final Lazy sharing;

    /* renamed from: M0, reason: from kotlin metadata */
    public C3436a _binding;

    /* renamed from: N0, reason: from kotlin metadata */
    public AerCustomWebView webView;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: P0, reason: from kotlin metadata */
    public Bundle webViewBundle;

    /* renamed from: Q0, reason: from kotlin metadata */
    public InterfaceC14937b geolocationService;

    /* renamed from: R0, reason: from kotlin metadata */
    public InterfaceC4892e mediaRequestLauncher;

    /* renamed from: S0, reason: from kotlin metadata */
    public final Lazy mediaProvider;

    /* renamed from: T0, reason: from kotlin metadata */
    public WebChromeClient webChromeClient;

    /* renamed from: U0, reason: from kotlin metadata */
    public C16833i mediaRequestHandler;

    /* renamed from: V0, reason: from kotlin metadata */
    public boolean isFinishing;

    /* renamed from: W0, reason: from kotlin metadata */
    public final Lazy webViewSslErrorProcessor;

    /* renamed from: X0, reason: from kotlin metadata */
    public Function2 currentInsetsHandler;

    /* renamed from: Y0, reason: from kotlin metadata */
    public final C7573c backPressedCallback;

    /* renamed from: Z0, reason: from kotlin metadata */
    public final C7558o isUrlInPullToRefreshBlacklist;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment$WebViewBackPressException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class WebViewBackPressException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebViewBackPressException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$a */
    public static final class C7571a implements AerWebViewClient.InterfaceC7610b {

        /* renamed from: a */
        public final AbstractC0472t f23480a;

        public C7571a(AbstractC0472t backPressedCallback) {
            Intrinsics.checkNotNullParameter(backPressedCallback, "backPressedCallback");
            this.f23480a = backPressedCallback;
        }

        @Override // com.aliexpress.aer.webview.presentation.webview.AerWebViewClient.InterfaceC7610b
        /* renamed from: a */
        public void mo28768a(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            this.f23480a.m1271j(view.canGoBack());
        }

        @Override // com.aliexpress.aer.webview.presentation.webview.AerWebViewClient.InterfaceC7610b
        /* renamed from: b */
        public void mo28769b(WebView view, String url, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            this.f23480a.m1271j(view.canGoBack());
        }

        @Override // com.aliexpress.aer.webview.presentation.webview.AerWebViewClient.InterfaceC7610b
        public void onPageCommitVisible(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            this.f23480a.m1271j(view.canGoBack());
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AerInAppBrowserFragment m28770a(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            AerInAppBrowserFragment aerInAppBrowserFragment = new AerInAppBrowserFragment();
            Bundle bundle = new Bundle();
            bundle.putString("url", url);
            aerInAppBrowserFragment.m9642z4(bundle);
            return aerInAppBrowserFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$c */
    public static final class C7573c extends AbstractC0472t {
        public C7573c() {
            super(false);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            AerCustomWebView aerCustomWebView = AerInAppBrowserFragment.this.webView;
            if (aerCustomWebView == null) {
                C21415i c21415iM68740b = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b, new WebViewBackPressException("Webview is null"), null, 2, null);
                return;
            }
            if (aerCustomWebView.canGoBack()) {
                aerCustomWebView.goBack();
            } else {
                WebBackForwardList webBackForwardListCopyBackForwardList = aerCustomWebView.copyBackForwardList();
                Intrinsics.checkNotNullExpressionValue(webBackForwardListCopyBackForwardList, "copyBackForwardList(...)");
                int size = webBackForwardListCopyBackForwardList.getSize();
                ArrayList arrayList = new ArrayList(size);
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList.add(webBackForwardListCopyBackForwardList.getItemAtIndex(i11).getUrl());
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " -> ", null, null, 0, null, null, 62, null);
                C21415i c21415iM68740b2 = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b2, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b2, new WebViewBackPressException("Webview can not go back. History: " + strJoinToString$default + " (at " + webBackForwardListCopyBackForwardList.getCurrentIndex() + ")"), null, 2, null);
            }
            C15113a.m52823c(AerInAppBrowserFragment.this, "AerInappBrowserWebView", new InterfaceC15115c.a("goBack"));
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$d */
    public static final class C7574d implements InterfaceC17808a {
        public C7574d() {
        }

        @Override // p368ko.InterfaceC17808a
        /* renamed from: a */
        public void mo28771a(String str, PerformanceAnalyticsWebPage.ErrorType type) {
            String strM62812b;
            Intrinsics.checkNotNullParameter(type, "type");
            if (str == null || (strM62812b = AbstractC19674a.m62812b(str)) == null) {
                strM62812b = "unknown";
            }
            AerInAppBrowserFragment.this.m28761v6().m28833P0().mo66820b(strM62812b, type);
        }

        @Override // p368ko.InterfaceC17808a
        /* renamed from: b */
        public void mo28772b(String str) {
            AerInAppBrowserFragment.this.m28761v6().mo20556c().m57774d().mo67237i();
        }

        @Override // p368ko.InterfaceC17808a
        /* renamed from: c */
        public void mo28773c(String str) {
            String strM62812b;
            if (str == null || (strM62812b = AbstractC19674a.m62812b(str)) == null) {
                strM62812b = "unknown";
            }
            AerInAppBrowserFragment.this.m28761v6().m28833P0().m66827i(strM62812b, AerInAppBrowserViewModel.f23487C.m28869a());
        }

        @Override // p368ko.InterfaceC17808a
        /* renamed from: d */
        public void mo28774d(String str) {
            String strM62812b;
            if (str == null || (strM62812b = AbstractC19674a.m62812b(str)) == null) {
                strM62812b = "unknown";
            }
            AerInAppBrowserFragment.this.m28761v6().m28833P0().m66822d(strM62812b);
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$e */
    public static final class C7575e implements InterfaceC7618d {
        public C7575e() {
        }

        @Override // com.aliexpress.aer.webview.presentation.webview.InterfaceC7618d
        /* renamed from: a */
        public void mo28775a() {
            AerInAppBrowserFragment.this.getAnalytics().m53533P();
            AerInAppBrowserFragment.this.m19946e5();
            AerInAppBrowserFragment.this.analyticsService.m52294e("sourceID", "");
        }

        @Override // com.aliexpress.aer.webview.presentation.webview.InterfaceC7618d
        /* renamed from: b */
        public void mo28776b(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            AerInAppBrowserFragment.this.getAnalytics().m53532O(url);
            Uri uri = Uri.parse(url);
            AerInAppBrowserFragment.this.analyticsService.m52294e("sourceID", uri.getHost() + uri.getPath());
            AerInAppBrowserFragment.this.m19944c5();
            AerInAppBrowserFragment.this.m19945d5();
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$f */
    public static final class C7576f extends WebChromeClient {
        public C7576f() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if ((consoleMessage != null ? consoleMessage.messageLevel() : null) == ConsoleMessage.MessageLevel.ERROR) {
                String strSourceId = consoleMessage.sourceId();
                Intrinsics.checkNotNullExpressionValue(strSourceId, "sourceId(...)");
                String strM62812b = AbstractC19674a.m62812b(strSourceId);
                Exception exc = new Exception("AERWebViewProblem Console message: [line=" + consoleMessage.lineNumber() + "]");
                AerInAppBrowserFragment.this.analyticsService.m52290a("sourceId=" + consoleMessage.sourceId());
                AerInAppBrowserFragment.this.analyticsService.m52290a("message=" + consoleMessage.message());
                AerInAppBrowserFragment.this.analyticsService.m52291b(exc);
                AerInAppBrowserFragment.this.m28761v6().m28833P0().mo66820b(strM62812b, PerformanceAnalyticsWebPage.ErrorType.CONSOLE);
            }
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (AerInAppBrowserFragment.this.m9565Z2() || AerInAppBrowserFragment.this.m9580e3()) {
                return;
            }
            AerInAppBrowserFragment.this.m28761v6().m28858q1(i11);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (webView == null || fileChooserParams == null || valueCallback == null) {
                return false;
            }
            C16833i c16833i = AerInAppBrowserFragment.this.mediaRequestHandler;
            if (c16833i != null) {
                c16833i.m55710c(valueCallback);
            }
            if (AerInAppBrowserFragment.this.m28761v6().m28829L0().m28607d(fileChooserParams)) {
                return true;
            }
            C16833i c16833i2 = AerInAppBrowserFragment.this.mediaRequestHandler;
            if (c16833i2 != null) {
                c16833i2.m55708a();
            }
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$g */
    public static final class C7577g implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18514w f23485a;

        /* renamed from: b */
        public final /* synthetic */ AerInAppBrowserFragment f23486b;

        public C7577g(InterfaceC18514w interfaceC18514w, AerInAppBrowserFragment aerInAppBrowserFragment) {
            this.f23485a = interfaceC18514w;
            this.f23486b = aerInAppBrowserFragment;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            this.f23485a.mo59406I(LoginEventHandler.LoginResult.CANCELED);
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            this.f23485a.mo59406I(LoginEventHandler.LoginResult.LOGGED);
            C15113a.m52823c(this.f23486b, "AerInappBrowserWebView", new InterfaceC15115c.a("onLoginSuccess"));
            AerCustomWebView aerCustomWebView = this.f23486b.webView;
            if (aerCustomWebView != null) {
                aerCustomWebView.postInvalidate();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInAppBrowserFragment() {
        super(0, 1, null);
        final Function0 function0 = null;
        this.analyticsService = new C14936a(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28695i6(this.f23563a);
            }
        });
        this.analytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28698j6(this.f23564a);
            }
        });
        this.navigationTracker = new C7575e();
        this.sendMessageToWebView = new Function2() { // from class: com.aliexpress.aer.webview.presentation.fragment.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AerInAppBrowserFragment.m28668R6(this.f23565a, (String) obj, (String) obj2);
            }
        };
        this.buildCustomTabsIntent = new C7544a();
        this.buildCustomTabsIntentForVideo = new C7545b();
        this.updateAbTestIdCookie = new C7564u(C19661b.f57648a.m62785d());
        this.uri = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28709r7(this.f23566a);
            }
        });
        this.contactsPermissionHandler = new C16828d(this);
        this.sharing = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28696i7();
            }
        });
        Function0 function02 = new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28711s7(this.f23549a);
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function03.invoke();
            }
        });
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(AerInAppBrowserViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function04 = function0;
                if (function04 != null && (abstractC20042a = (AbstractC20042a) function04.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, function02);
        this.mediaProvider = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28649C6(this.f23550a);
            }
        });
        this.webViewSslErrorProcessor = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28715u7(this.f23551a);
            }
        });
        this.backPressedCallback = new C7573c();
        this.isUrlInPullToRefreshBlacklist = new C7558o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B6 */
    public final void m28647B6(String url) {
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("loadUrl"));
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView != null) {
            aerCustomWebView.loadUrl(url);
        }
    }

    /* renamed from: C6 */
    public static final C19491b m28649C6(AerInAppBrowserFragment aerInAppBrowserFragment) {
        InterfaceC4892e interfaceC4892e = aerInAppBrowserFragment.mediaRequestLauncher;
        if (interfaceC4892e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaRequestLauncher");
            interfaceC4892e = null;
        }
        return new C19491b(aerInAppBrowserFragment, interfaceC4892e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F6 */
    public final void m28653F6() {
        m9613p4().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I6 */
    public final void m28657I6(MediaResult mediaResult) {
        try {
            C16833i c16833i = this.mediaRequestHandler;
            if (c16833i != null) {
                c16833i.m55709b(mediaResult);
            }
        } catch (Exception e11) {
            this.analyticsService.m52292c("onMediaResult failed: cannot send result to callback", e11);
            C23423c c23423c = C23423c.f69808a;
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            c23423c.m74139c(contextM9619r4, AbstractC20861f.f61763a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O6 */
    public final void m28664O6(String url, byte[] postData) {
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("postUrl"));
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView != null) {
            aerCustomWebView.postUrl(url, postData);
        }
    }

    /* renamed from: R6 */
    public static final Unit m28668R6(AerInAppBrowserFragment aerInAppBrowserFragment, String json, String str) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (aerInAppBrowserFragment.m28756r6()) {
            C15113a.m52823c(aerInAppBrowserFragment, "AerInappBrowserWebView", new InterfaceC15115c.a("sendMessageToWebView"));
            AerCustomWebView aerCustomWebView = aerInAppBrowserFragment.webView;
            if (aerCustomWebView != null) {
                AbstractC7623i.m28948k(aerCustomWebView, json, str);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: U6 */
    public static final Unit m28672U6(AerInAppBrowserFragment aerInAppBrowserFragment) {
        aerInAppBrowserFragment.m28653F6();
        return Unit.INSTANCE;
    }

    /* renamed from: V6 */
    public static final Unit m28674V6(AerInAppBrowserFragment aerInAppBrowserFragment) {
        String url;
        AerCustomWebView aerCustomWebView = aerInAppBrowserFragment.webView;
        if (aerCustomWebView == null || (url = aerCustomWebView.getUrl()) == null) {
            url = "";
        }
        aerInAppBrowserFragment.m28738g7(new C14283h("", null, null, url));
        return Unit.INSTANCE;
    }

    /* renamed from: W6 */
    public static final Unit m28676W6(AerInAppBrowserFragment aerInAppBrowserFragment) {
        aerInAppBrowserFragment.m28726H6();
        return Unit.INSTANCE;
    }

    /* renamed from: X6 */
    private final void m28678X6() {
        m28735T6();
        if ((m9613p4().getApplicationInfo().flags & 2) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        m28761v6().m28832O0().m28935l(this.sendMessageToWebView);
        if (m28761v6().m28825G0().m28512a().m28519a() && AbstractC21585b.c.m69242f()) {
            AerInAppBrowserToolbar aerInappBrowserFragmentToolbar = m28755q6().f12021e;
            Intrinsics.checkNotNullExpressionValue(aerInappBrowserFragmentToolbar, "aerInappBrowserFragmentToolbar");
            AbstractC22255g.m70901a(aerInappBrowserFragmentToolbar);
            m9613p4().getWindow().setFlags(1024, 1024);
        }
        C14525g c14525gM28831N0 = m28761v6().m28831N0();
        boolean zM28520b = m28761v6().m28825G0().m28512a().m28520b();
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        AerWebViewClient aerWebViewClient = new AerWebViewClient(C14525g.m51096b(c14525gM28831N0, zM28520b, contextM9619r4, this.analyticsService, null, 8, null), this.updateAbTestIdCookie, m28761v6().m28830M0(), m28761v6().m28832O0(), m28761v6().m28834Q0(), m28763w6(), m28761v6().m28835R0(), this.analyticsService, this.navigationTracker, new Function1() { // from class: com.aliexpress.aer.webview.presentation.fragment.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerInAppBrowserFragment.m28682Z6(this.f23559a, (String) obj);
            }
        }, new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28684a7(this.f23560a);
            }
        }, new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28686b7(this.f23561a);
            }
        }, new AerInAppBrowserFragment$setupViews$1(this), C15113a.m52827l() ? new Function1() { // from class: com.aliexpress.aer.webview.presentation.fragment.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerInAppBrowserFragment.m28680Y6(this.f23548a, (String) obj);
            }
        } : null);
        aerWebViewClient.m28922g(this);
        if (C17759a.m57856n0()) {
            aerWebViewClient.m28923h(m28767z6());
        }
        aerWebViewClient.m28918b(new C7571a(this.backPressedCallback));
        this.webViewClient = aerWebViewClient;
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView != null) {
            m28736d7(aerCustomWebView);
        }
        m28749n7();
        m28755q6().f12020d.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.webview.presentation.fragment.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerInAppBrowserFragment.m28688c7(this.f23562a, view);
            }
        });
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("setupWebView"));
    }

    /* renamed from: Y6 */
    public static final Unit m28680Y6(AerInAppBrowserFragment aerInAppBrowserFragment, String webViewStatus) {
        Intrinsics.checkNotNullParameter(webViewStatus, "webViewStatus");
        C15113a.m52823c(aerInAppBrowserFragment, "AerInappBrowserWebView", new InterfaceC15115c.a(webViewStatus));
        return Unit.INSTANCE;
    }

    /* renamed from: Z6 */
    public static final Unit m28682Z6(AerInAppBrowserFragment aerInAppBrowserFragment, String str) {
        aerInAppBrowserFragment.currentUrl = str;
        aerInAppBrowserFragment.m28753p7(str);
        return Unit.INSTANCE;
    }

    /* renamed from: a7 */
    public static final Unit m28684a7(AerInAppBrowserFragment aerInAppBrowserFragment) {
        aerInAppBrowserFragment.m28749n7();
        return Unit.INSTANCE;
    }

    /* renamed from: b7 */
    public static final Unit m28686b7(AerInAppBrowserFragment aerInAppBrowserFragment) {
        aerInAppBrowserFragment.m28755q6().f12019c.setRefreshing(false);
        return Unit.INSTANCE;
    }

    /* renamed from: c7 */
    public static final void m28688c7(AerInAppBrowserFragment aerInAppBrowserFragment, View view) {
        aerInAppBrowserFragment.m28761v6().m28868z1(aerInAppBrowserFragment.currentUrl);
    }

    /* renamed from: e7 */
    public static final void m28691e7(AerInAppBrowserFragment aerInAppBrowserFragment, String url, String str, String str2, String mimeType, long j11) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        try {
            if (StringsKt.startsWith$default(url, "blob:", false, 2, (Object) null)) {
                aerInAppBrowserFragment.m28764x6(url, mimeType);
            } else {
                aerInAppBrowserFragment.mo9525H4(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            }
        } catch (Exception e11) {
            aerInAppBrowserFragment.analyticsService.m52292c("Can't start downloading for file " + url, e11);
        }
    }

    /* renamed from: i6 */
    public static final String m28695i6(AerInAppBrowserFragment aerInAppBrowserFragment) {
        AerCustomWebView aerCustomWebView = aerInAppBrowserFragment.webView;
        if (aerCustomWebView != null) {
            return aerCustomWebView.getUrl();
        }
        return null;
    }

    /* renamed from: i7 */
    public static final C19840a m28696i7() {
        return new C19840a();
    }

    /* renamed from: j6 */
    public static final C15422a m28698j6(AerInAppBrowserFragment aerInAppBrowserFragment) {
        return new C15422a(aerInAppBrowserFragment.m28759u6());
    }

    /* renamed from: l6 */
    public static final WindowInsetsCompat m28701l6(AerInAppBrowserFragment aerInAppBrowserFragment, View v11, WindowInsetsCompat insets) {
        WindowInsetsCompat windowInsetsCompat;
        Intrinsics.checkNotNullParameter(v11, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        aerInAppBrowserFragment.m28734S6(c21374cM7460f);
        Function2 function2 = aerInAppBrowserFragment.currentInsetsHandler;
        return (function2 == null || (windowInsetsCompat = (WindowInsetsCompat) function2.invoke(v11, insets)) == null) ? insets : windowInsetsCompat;
    }

    /* renamed from: q7 */
    public static final void m28707q7(AerInAppBrowserFragment aerInAppBrowserFragment) {
        if (C17759a.m57816L()) {
            aerInAppBrowserFragment.m28761v6().m28868z1(aerInAppBrowserFragment.currentUrl);
            return;
        }
        AerCustomWebView aerCustomWebView = aerInAppBrowserFragment.webView;
        if (aerCustomWebView != null) {
            aerCustomWebView.reload();
        }
    }

    /* renamed from: r7 */
    public static final Uri m28709r7(AerInAppBrowserFragment aerInAppBrowserFragment) {
        Bundle bundleM9588h2 = aerInAppBrowserFragment.m9588h2();
        String string = bundleM9588h2 != null ? bundleM9588h2.getString("url") : null;
        if (string != null) {
            return Uri.parse(string);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* renamed from: s7 */
    public static final C2169q0.b m28711s7(final AerInAppBrowserFragment aerInAppBrowserFragment) {
        return new C7605x(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28713t7(this.f23556a);
            }
        }, aerInAppBrowserFragment.analyticsService, new AerInAppBrowserFragment$viewModel$2$2(aerInAppBrowserFragment));
    }

    /* renamed from: t7 */
    public static final InterfaceC14937b m28713t7(AerInAppBrowserFragment aerInAppBrowserFragment) {
        InterfaceC14937b interfaceC14937b = aerInAppBrowserFragment.geolocationService;
        if (interfaceC14937b != null) {
            return interfaceC14937b;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geolocationService");
        return null;
    }

    /* renamed from: u7 */
    public static final WebViewSslErrorProcessor m28715u7(AerInAppBrowserFragment aerInAppBrowserFragment) {
        WebViewSslErrorProcessor.C7608a c7608a = WebViewSslErrorProcessor.f23580b;
        Context contextM9619r4 = aerInAppBrowserFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        return c7608a.m28912a(contextM9619r4);
    }

    @Override // kd0.InterfaceC17752k
    /* renamed from: A1 */
    public InterfaceC17746e mo20666A1() {
        return m28761v6();
    }

    /* renamed from: A6 */
    public final boolean m28721A6(String url) {
        return ((url == null && (url = m28759u6().getQueryParameter("url")) == null) || !C17759a.m57798A0() || this.isUrlInPullToRefreshBlacklist.m28620c(url)) ? false : true;
    }

    /* renamed from: D6 */
    public final void m28722D6() {
        InterfaceC18210g interfaceC18210gM28823F0 = m28761v6().m28823F0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new AerInAppBrowserFragment$observeActions$$inlined$consume$1(interfaceC18210gM28823F0, null, this), 3, null);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        Bundle bundle = new Bundle();
        this.webViewBundle = bundle;
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView != null) {
            Intrinsics.checkNotNull(bundle);
            aerCustomWebView.saveState(bundle);
        }
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("onPause: saveState"));
        super.mo9515E3();
    }

    /* renamed from: E6 */
    public final void m28723E6() {
        InterfaceC18308h1 interfaceC18308h1M28837T0 = m28761v6().m28837T0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new AerInAppBrowserFragment$observeState$$inlined$collect$default$1(interfaceC2178vM9551T2, Lifecycle.State.STARTED, interfaceC18308h1M28837T0, null, this), 3, null);
    }

    @Override // io.InterfaceC16835k
    /* renamed from: F1 */
    public void mo28724F1(String url, InterceptionError error) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(error, "error");
        m28761v6().m28840W0(url, error);
    }

    /* renamed from: G6 */
    public final void m28725G6() {
        Nav.m30740h(m9613p4()).m30750D("aliexpress.ru://captcha/verify/success");
        if (m9502A2().m9817z0() > 0) {
            m9502A2().m9772i1();
        } else {
            m28726H6();
        }
    }

    /* renamed from: H6 */
    public final void m28726H6() {
        if (m9613p4() instanceof AerInAppBrowserActivity) {
            m9613p4().finish();
        } else {
            this.isFinishing = true;
            m28653F6();
        }
    }

    /* renamed from: J6 */
    public final void m28727J6(String url) {
        Nav.m30740h(m9613p4()).m30750D(url);
    }

    /* renamed from: K6 */
    public final void m28728K6() {
        Nav.m30740h(m9613p4()).m30750D("aliexpress.ru://session/verify/finish");
        if (m9502A2().m9817z0() > 0) {
            m9502A2().m9772i1();
        } else {
            m28726H6();
        }
    }

    /* renamed from: L6 */
    public final void m28729L6() {
        Nav.m30740h(m9613p4()).m30750D("aliexpress.ru://session/verify/logout");
        if (m9502A2().m9817z0() > 0) {
            m9502A2().m9772i1();
        } else {
            m28726H6();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        AerInAppBrowserViewModel.C7578a c7578a = AerInAppBrowserViewModel.f23487C;
        m28739h6(c7578a.m28869a());
        c7578a.m28870b(false);
        m28678X6();
        m28723E6();
        m28722D6();
        m28761v6().m28863v0();
        if (this.webViewBundle == null) {
            m28761v6().m28845c1();
            return;
        }
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("restoreState"));
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView != null) {
            Bundle bundle = this.webViewBundle;
            Intrinsics.checkNotNull(bundle);
            aerCustomWebView.restoreState(bundle);
        }
    }

    /* renamed from: M6 */
    public final void m28730M6() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        Context contextM9594j2 = m9594j2();
        intent.setData(Uri.fromParts("package", contextM9594j2 != null ? contextM9594j2.getPackageName() : null, null));
        Context contextM9594j22 = m9594j2();
        if (contextM9594j22 != null) {
            contextM9594j22.startActivity(intent);
        }
    }

    /* renamed from: N6 */
    public final void m28731N6(AbstractC14282g reason, String url, String toolbarColorHex) {
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNull(fragmentActivityM9613p4, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivityM9613p4;
        try {
            try {
                if (StringsKt.isBlank(url)) {
                    throw new IllegalArgumentException("Url can't be blank");
                }
                if (reason instanceof AbstractC14282g.b) {
                    Intent intent = new Intent(appCompatActivity, (Class<?>) SimpleWebViewActivity.class);
                    intent.putExtra("url", url);
                    AbstractC4884d.m20321c(intent, new WebViewKnownCallLocationException());
                    mo9525H4(intent);
                } else {
                    if (!(reason instanceof AbstractC14282g.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    (Intrinsics.areEqual(((AbstractC14282g.a) reason).m50418a(), "video") ? this.buildCustomTabsIntentForVideo.m28594a() : this.buildCustomTabsIntent.m28593a(toolbarColorHex)).m2509a(appCompatActivity, Uri.parse(url));
                }
                AerCustomWebView aerCustomWebView = this.webView;
                if ((aerCustomWebView != null ? aerCustomWebView.getUrl() : null) == null) {
                    appCompatActivity.finish();
                }
            } catch (Exception e11) {
                this.analyticsService.m52292c("Can't open url = " + url + " in the SimpleWebView. Trying to open with android.intent.action.VIEW intent (other apps installed on device)", e11);
                try {
                    appCompatActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                } catch (Exception e12) {
                    this.analyticsService.m52291b(new Exception("Exception while opening url = " + url + " with other installed apps on device.", e12));
                }
                AerCustomWebView aerCustomWebView2 = this.webView;
                if ((aerCustomWebView2 != null ? aerCustomWebView2.getUrl() : null) == null) {
                    appCompatActivity.finish();
                }
            }
        } catch (Throwable th2) {
            AerCustomWebView aerCustomWebView3 = this.webView;
            if ((aerCustomWebView3 != null ? aerCustomWebView3.getUrl() : null) == null) {
                appCompatActivity.finish();
            }
            throw th2;
        }
    }

    @Override // li.InterfaceC18927a
    /* renamed from: P1 */
    public Activity getActivity() {
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: P6 */
    public final void m28732P6() {
        String string = AbstractC19674a.m62811a(m28759u6()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m28761v6().mo20556c().m57773c(CollectionsKt.listOf(new C17742a("url", string)));
    }

    /* renamed from: Q6 */
    public final void m28733Q6(Continuation permissionContinuation) {
        this.contactsPermissionHandler.m55700c(permissionContinuation);
    }

    /* renamed from: S6 */
    public final void m28734S6(C21374c systemInsets) {
        Context context;
        Resources resources;
        DisplayMetrics displayMetrics;
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView == null || (context = aerCustomWebView.getContext()) == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        float fM7141c = TypedValueCompat.m7141c(systemInsets.f63319d, displayMetrics);
        String strTrimIndent = StringsKt.trimIndent("\n            document.documentElement.style.setProperty('--safe-area-inset-top', '" + TypedValueCompat.m7141c(systemInsets.f63317b, displayMetrics) + "px');\n            document.documentElement.style.setProperty('--safe-area-inset-right', '" + TypedValueCompat.m7141c(systemInsets.f63318c, displayMetrics) + "px');\n            document.documentElement.style.setProperty('--safe-area-inset-bottom', '" + fM7141c + "px');\n            document.documentElement.style.setProperty('--safe-area-inset-left', '" + TypedValueCompat.m7141c(systemInsets.f63316a, displayMetrics) + "px');\n            ");
        AerCustomWebView aerCustomWebView2 = this.webView;
        if (aerCustomWebView2 != null) {
            AbstractC7623i.m28943f(aerCustomWebView2, strTrimIndent, null, 2, null);
        }
    }

    /* renamed from: T6 */
    public final void m28735T6() {
        AerInAppBrowserToolbar aerInAppBrowserToolbar = m28755q6().f12021e;
        aerInAppBrowserToolbar.setOnBackNavigationButtonClickListener(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28672U6(this.f23552a);
            }
        });
        aerInAppBrowserToolbar.setOnShareNavigationButtonClickListener(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28674V6(this.f23553a);
            }
        });
        aerInAppBrowserToolbar.setOnCloseNavigationButtonClickListener(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserFragment.m28676W6(this.f23554a);
            }
        });
    }

    @Override // li.InterfaceC18928b
    /* renamed from: V0 */
    public int getFragmentContainerId() {
        return AbstractC22788b.f67672l;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: W4 */
    public boolean mo19939W4() {
        return false;
    }

    /* renamed from: d7 */
    public final void m28736d7(AerCustomWebView webView) {
        AerWebViewClient aerWebViewClient = this.webViewClient;
        Intrinsics.checkNotNull(aerWebViewClient);
        webView.setWebViewClient(aerWebViewClient);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setMixedContentMode(0);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setUserAgentString(m28761v6().m28830M0().m28484l());
        settings.setTextZoom(100);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.addJavascriptInterface(m28761v6().m28832O0(), "AerWebViewBridge");
        webView.setDownloadListener(new DownloadListener() { // from class: com.aliexpress.aer.webview.presentation.fragment.i
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j11) {
                AerInAppBrowserFragment.m28691e7(this.f23555a, str, str2, str3, str4, j11);
            }
        });
        WebChromeClient webChromeClient = this.webChromeClient;
        if (webChromeClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webChromeClient");
            webChromeClient = null;
        }
        webView.setWebChromeClient(webChromeClient);
    }

    /* renamed from: f7 */
    public final void m28737f7(C14283h share, File file, String mimeType) {
        C19840a c19840aM28758t6 = m28758t6();
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        c19840aM28758t6.m64064a(fragmentActivityM9613p4, share, file, mimeType);
    }

    /* renamed from: g7 */
    public final void m28738g7(C14283h share) {
        C19840a c19840aM28758t6 = m28758t6();
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        c19840aM28758t6.m64065b(fragmentActivityM9613p4, m28762v7(share));
    }

    /* renamed from: h6 */
    public final void m28739h6(boolean isCold) {
        m28761v6().mo20556c().m57773c(CollectionsKt.listOf(new C17742a("start_type", isCold ? "cold" : "warm")));
    }

    /* renamed from: h7 */
    public final void m28740h7(C14283h share) {
        C19840a c19840aM28758t6 = m28758t6();
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        c19840aM28758t6.m64066c(fragmentActivityM9613p4, share);
    }

    /* renamed from: j7 */
    public final boolean m28741j7() {
        return m9613p4() instanceof AerInAppBrowserActivity;
    }

    /* renamed from: k6 */
    public final void m28742k6(Function2 handler) {
        if (Intrinsics.areEqual(this.currentInsetsHandler, handler)) {
            return;
        }
        this.currentInsetsHandler = handler;
        ViewCompat.m7230R0(m28755q6().f12018b, new InterfaceC1706u() { // from class: com.aliexpress.aer.webview.presentation.fragment.k
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return AerInAppBrowserFragment.m28701l6(this.f23557a, view, windowInsetsCompat);
            }
        });
        ViewCompat.m7296v0(m28755q6().f12018b);
    }

    /* renamed from: k7 */
    public final void m28743k7(AbstractC5593a errorType) {
        ErrorScreenView errorScreenView = m28755q6().f12020d;
        errorScreenView.setErrorType(errorType);
        Intrinsics.checkNotNull(errorScreenView);
        AbstractC22255g.m70904d(errorScreenView);
        AerInAppBrowserToolbar aerInappBrowserFragmentToolbar = m28755q6().f12021e;
        Intrinsics.checkNotNullExpressionValue(aerInappBrowserFragmentToolbar, "aerInappBrowserFragmentToolbar");
        aerInappBrowserFragmentToolbar.setVisibility(0);
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("showErrorScreenView"));
    }

    @Override // li.InterfaceC18928b
    /* renamed from: l1 */
    public FragmentManager mo28744l1() {
        FragmentManager fragmentManagerM9502A2 = m9502A2();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "getParentFragmentManager(...)");
        return fragmentManagerM9502A2;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        C15113a.m52823c(this, "AerInappBrowserWebView", InterfaceC15115c.b.f44742a);
    }

    /* renamed from: l7 */
    public final void m28745l7(InterfaceC18514w result) {
        AbstractC22815a.m72456b(m9613p4(), new C7577g(result, this));
    }

    /* renamed from: m6 */
    public final void m28746m6(Uri phoneNumber) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.DIAL");
        intent.setData(phoneNumber);
        mo9525H4(intent);
    }

    /* renamed from: m7 */
    public final void m28747m7() {
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        C23423c.m74135j(c23423c, contextM9619r4, AbstractC20861f.f61763a, 0, true, 4, null);
    }

    /* renamed from: n6 */
    public final void m28748n6(AerWebViewParameters.C7533c config) {
        AerInAppBrowserToolbar aerInAppBrowserToolbar = m28755q6().f12021e;
        Intrinsics.checkNotNull(aerInAppBrowserToolbar);
        aerInAppBrowserToolbar.setVisibility(config.m28544b() ? 0 : 8);
        aerInAppBrowserToolbar.setCloseButtonVisible(m28741j7());
        aerInAppBrowserToolbar.setBackButtonVisible(true);
        aerInAppBrowserToolbar.setShareButtonVisible(config.m28543a());
        aerInAppBrowserToolbar.setBackgroundColor(Color.parseColor(config.m28546d()));
        aerInAppBrowserToolbar.getTitle().setText(config.m28545c());
    }

    /* renamed from: n7 */
    public final void m28749n7() {
        if ((m9613p4() instanceof AerInAppBrowserActivity) || C17759a.m57808F0()) {
            if (m28761v6().m28844b1(this.currentUrl)) {
                m28742k6(AbstractC16832h.m55705d());
            } else {
                m28742k6(AbstractC16832h.m55706e());
            }
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        C20766f.f61365a.m66502f(this);
        this.geolocationService = new C14940e(this);
        m28761v6().m28820C1(m28759u6());
        m28732P6();
        C4835z c4835z = C4835z.f17307a;
        String strM28518g = m28761v6().m28825G0().m28518g();
        if (strM28518g != null && StringsKt.contains$default((CharSequence) strM28518g, (CharSequence) "/wow/gcp/", false, 2, (Object) null)) {
            boolean zM57806E0 = C17759a.m57806E0();
            String strM75819getNameimpl = C20167d.m75819getNameimpl(AbstractC4750c.m19865a().m19817g());
            if (strM75819getNameimpl == null) {
                strM75819getNameimpl = "Unknown";
            }
            if (zM57806E0) {
                C21415i c21415iM68740b = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b, new TryingToOpenGcpException("AerWebView", strM75819getNameimpl, strM28518g), null, 2, null);
                Toast.makeText(m9619r4(), m9619r4().getString(AbstractC4769b0.f17154a), 0).show();
                m28726H6();
                return;
            }
            C21415i c21415iM68740b2 = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b2, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b2, new GcpWasOpenedException("AerWebView", strM75819getNameimpl, strM28518g), null, 2, null);
        }
        this.mediaRequestHandler = new C16833i();
        this.mediaRequestLauncher = ExtensionsKt.m20354k(this, m28761v6());
        this.webChromeClient = new C7576f();
        m9613p4().mo1132N0().m1172i(this, this.backPressedCallback);
    }

    /* renamed from: o6 */
    public final void m28750o6(String text) {
        Object objM6908l = ContextCompat.m6908l(m9619r4(), ClipboardManager.class);
        Intrinsics.checkNotNull(objM6908l, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData clipDataNewPlainText = ClipData.newPlainText(text, text);
        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
        ((ClipboardManager) objM6908l).setPrimaryClip(clipDataNewPlainText);
    }

    /* renamed from: o7 */
    public final void m28751o7(C14280e pageAnalyticsParams) {
        getAnalytics().m53535R(pageAnalyticsParams);
        if (needTrack()) {
            TrackUtil.updateCurPage(this);
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: p6, reason: merged with bridge method [inline-methods] */
    public C15422a getAnalytics() {
        return (C15422a) this.analytics.getValue();
    }

    /* renamed from: p7 */
    public final void m28753p7(String url) {
        AerSwipeRefreshLayout aerSwipeRefreshLayout = m28755q6().f12019c;
        aerSwipeRefreshLayout.setEnabled(m28721A6(url));
        if (aerSwipeRefreshLayout.isEnabled()) {
            aerSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.InterfaceC2817j() { // from class: com.aliexpress.aer.webview.presentation.fragment.l
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC2817j
                /* renamed from: a */
                public final void mo13249a() {
                    AerInAppBrowserFragment.m28707q7(this.f23558a);
                }
            });
        }
    }

    @Override // io.InterfaceC16835k
    /* renamed from: q0 */
    public void mo28754q0(String description, int errorCode, String url) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        m28761v6().m28842Y0(description, errorCode, url);
    }

    /* renamed from: q6 */
    public final C3436a m28755q6() {
        C3436a c3436a = this._binding;
        Intrinsics.checkNotNull(c3436a);
        return c3436a;
    }

    /* renamed from: r6 */
    public final boolean m28756r6() {
        return (m9565Z2() || m9580e3()) ? false : true;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C3436a c3436aM15308c = C3436a.m15308c(inflater, container, false);
        this._binding = c3436aM15308c;
        this.webView = m28755q6().f12022f;
        LinearLayout root = c3436aM15308c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* renamed from: s6 */
    public final C19491b m28757s6() {
        return (C19491b) this.mediaProvider.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        super.mo9624t3();
        if (m28761v6().m28836S0().m28901e() != null) {
            Nav.m30740h(m9613p4()).m30750D(m28761v6().m28836S0().m28901e());
        }
    }

    /* renamed from: t6 */
    public final C19840a m28758t6() {
        return (C19840a) this.sharing.getValue();
    }

    /* renamed from: u6 */
    public final Uri m28759u6() {
        Object value = this.uri.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Uri) value;
    }

    @Override // io.InterfaceC16835k
    /* renamed from: v0 */
    public void mo28760v0(AbstractC14282g reason, String url) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(url, "url");
        m28761v6().m28841X0(reason, url);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView != null) {
            aerCustomWebView.removeJavascriptInterface("AerWebViewBridge");
        }
        m28761v6().m28832O0().m28935l(null);
        AerWebViewClient aerWebViewClient = this.webViewClient;
        if (aerWebViewClient != null) {
            aerWebViewClient.m28922g(null);
        }
        AerWebViewClient aerWebViewClient2 = this.webViewClient;
        if (aerWebViewClient2 != null) {
            aerWebViewClient2.m28923h(null);
        }
        this.webViewClient = null;
        AerCustomWebView aerCustomWebView2 = this.webView;
        if (aerCustomWebView2 != null) {
            aerCustomWebView2.setDownloadListener(null);
        }
        AerCustomWebView aerCustomWebView3 = this.webView;
        if (aerCustomWebView3 != null) {
            aerCustomWebView3.setWebChromeClient(null);
        }
        AerCustomWebView aerCustomWebView4 = this.webView;
        if (aerCustomWebView4 != null) {
            aerCustomWebView4.destroy();
        }
        this._binding = null;
        this.backPressedCallback.m1271j(false);
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("onDestroyView"));
    }

    /* renamed from: v6 */
    public final AerInAppBrowserViewModel m28761v6() {
        return (AerInAppBrowserViewModel) this.viewModel.getValue();
    }

    /* renamed from: v7 */
    public final C14283h m28762v7(C14283h c14283h) {
        String strM50423e = c14283h.m50423e();
        if (strM50423e != null) {
            Uri uri = Uri.parse(strM50423e);
            if (uri.getQueryParameter("hastoolbar") == null) {
                String string = uri.buildUpon().appendQueryParameter("hastoolbar", String.valueOf(m28761v6().m28825G0().m28517f().m28549c())).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return C14283h.m50419b(c14283h, null, null, null, string, 7, null);
            }
        }
        return c14283h;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: w3 */
    public void mo9632w3() {
        C15113a.m52823c(this, "AerInappBrowserWebView", InterfaceC15115c.g.f44752a);
        super.mo9632w3();
    }

    /* renamed from: w6 */
    public final WebViewSslErrorProcessor m28763w6() {
        return (WebViewSslErrorProcessor) this.webViewSslErrorProcessor.getValue();
    }

    /* renamed from: x6 */
    public final void m28764x6(String url, String mimeType) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType);
        String str = (String) CollectionsKt.last(StringsKt.split$default((CharSequence) url, new String[]{"/"}, false, 0, 6, (Object) null));
        String strM28826H0 = m28761v6().m28826H0(url, m9619r4().getCacheDir() + "/" + str + "." + extensionFromMimeType, mimeType);
        AerCustomWebView aerCustomWebView = this.webView;
        if (aerCustomWebView != null) {
            AbstractC7623i.m28943f(aerCustomWebView, strM28826H0, null, 2, null);
        }
        C15113a.m52823c(this, "AerInappBrowserWebView", new InterfaceC15115c.a("handleBlobDownload"));
    }

    @Override // io.InterfaceC16835k
    /* renamed from: y0 */
    public void mo28765y0(int statusCode, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        m28761v6().m28839V0(statusCode, url);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: y3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo9638y3(boolean r3) {
        /*
            r2 = this;
            super.mo9638y3(r3)
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$c r0 = r2.backPressedCallback
            if (r3 != 0) goto L13
            com.aliexpress.aer.webview.presentation.view.AerCustomWebView r3 = r2.webView
            if (r3 == 0) goto L13
            boolean r3 = r3.canGoBack()
            r1 = 1
            if (r3 != r1) goto L13
            goto L14
        L13:
            r1 = 0
        L14:
            r0.m1271j(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment.mo9638y3(boolean):void");
    }

    /* renamed from: y6 */
    public final void m28766y6() {
        ErrorScreenView aerInappBrowserFragmentErrorScreenView = m28755q6().f12020d;
        Intrinsics.checkNotNullExpressionValue(aerInappBrowserFragmentErrorScreenView, "aerInappBrowserFragmentErrorScreenView");
        AbstractC22255g.m70901a(aerInappBrowserFragmentErrorScreenView);
        AerInAppBrowserToolbar aerInappBrowserFragmentToolbar = m28755q6().f12021e;
        Intrinsics.checkNotNullExpressionValue(aerInappBrowserFragmentToolbar, "aerInappBrowserFragmentToolbar");
        aerInappBrowserFragmentToolbar.setVisibility(m28761v6().m28825G0().m28517f().m28549c() ? 0 : 8);
    }

    /* renamed from: z6 */
    public final C7574d m28767z6() {
        return new C7574d();
    }
}
