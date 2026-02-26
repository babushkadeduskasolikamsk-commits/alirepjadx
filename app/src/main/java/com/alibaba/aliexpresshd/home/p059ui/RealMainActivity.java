package com.alibaba.aliexpresshd.home.p059ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.AbstractC1586d;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC2175t0;
import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2143d0;
import androidx.view.InterfaceC2770e;
import bj.C3410b;
import cd0.C3665a;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alibaba.aliexpress.masonry.track.AbstractC4088g;
import com.alibaba.aliexpress.masonry.track.InterfaceC4083b;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpresshd.C4145R;
import com.alibaba.aliexpresshd.home.BottomNavigationConfigurator;
import com.alibaba.aliexpresshd.home.manager.ProfileItemManager;
import com.alibaba.aliexpresshd.home.pojo.PayloadList;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.C4959a;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.mixer.experimental.view.MixerNavigationControllerImpl;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.aliexpress.aer.core.utils.AbstractC5289a;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnBoardingStepOldNav;
import com.aliexpress.aer.home.fusion.C5503a;
import com.aliexpress.aer.inappupdate.AppUpdateOnBoardingStepOldNav;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.module.aer.channels.navigation.C7043a;
import com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav;
import com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment;
import com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.common.util.AbstractC7859a;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.navigation.service.INavigationService;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.module.shopcart.service.IShopcartNavigationService;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.p125uc.webview.export.media.MessageID;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14059a;
import fd0.AbstractC14470b;
import fd0.C14469a;
import fj.C14503a;
import gb.AbstractC14807a;
import hn.C15182a;
import hn.C15183b;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kr.AbstractC18761a;
import m20.AbstractSharedElementCallbackC19025a;
import nr.C19505a;
import nr.InterfaceC19506b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p164dr.AbstractC14076b;
import p248go.C14938c;
import p271hi.AbstractC15138b;
import p271hi.InterfaceC15141e;
import p340jr.C17534b;
import p364kf.C17759a;
import p462oi.AbstractC19675b;
import p465ol.C19823c;
import p470or.AbstractC19845a;
import p548r9.AbstractC20694c;
import p598s2.C21374c;
import p604s8.C21477p;
import p619t8.C21806a;
import p627ts.AbstractC21925c;
import p654up.C22273b;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p736x8.C22934d;
import p736x8.C22935e;
import p736x8.C22936f;
import p745xh.C22991a;
import p806z6.C23338a;
import s30.C21415i;
import se.AbstractC21520b;
import se.C21519a;
import su.AbstractC21602a;
import tn.C21905a;
import tr.C21919b;

@Metadata(m57990d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u0002\u0091\u0002\u0018\u0000 \u0099\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0006\u009a\u0002\u009b\u0002\u009c\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020(2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b-\u0010*J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0007J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0007J!\u00102\u001a\u0004\u0018\u0001012\u0006\u0010!\u001a\u00020 2\u0006\u00100\u001a\u00020 H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\b2\u0006\u00104\u001a\u0002012\u0006\u0010$\u001a\u00020\u0019H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\b2\u0006\u00104\u001a\u000201H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\u0007J\u0019\u0010:\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b:\u0010;J'\u0010?\u001a\u00020\b2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010<2\u0006\u0010>\u001a\u00020 H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0007J!\u0010C\u001a\u00020(2\b\b\u0001\u0010B\u001a\u00020 2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020(H\u0002¢\u0006\u0004\bE\u0010,J\u001f\u0010F\u001a\u00020\b2\u0006\u0010B\u001a\u00020 2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\b2\u0006\u0010B\u001a\u00020 H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\b2\u0006\u0010B\u001a\u00020 H\u0002¢\u0006\u0004\bJ\u0010IJ\u0019\u0010L\u001a\u00020K2\b\b\u0001\u0010B\u001a\u00020 H\u0002¢\u0006\u0004\bL\u0010MJ3\u0010Q\u001a\u00020\b2\u0006\u0010'\u001a\u00020 2\u0006\u0010N\u001a\u00020\u00192\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190OH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u0019H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u001cH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020KH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020KH\u0002¢\u0006\u0004\bZ\u0010YJ\u0011\u0010[\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\b[\u0010YJ\u000f\u0010\\\u001a\u00020KH\u0002¢\u0006\u0004\b\\\u0010YJ\u000f\u0010]\u001a\u00020KH\u0002¢\u0006\u0004\b]\u0010YJ\u000f\u0010^\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010\u0007J\u000f\u0010_\u001a\u00020\bH\u0002¢\u0006\u0004\b_\u0010\u0007J\u000f\u0010`\u001a\u00020\bH\u0002¢\u0006\u0004\b`\u0010\u0007J\u000f\u0010a\u001a\u00020\bH\u0002¢\u0006\u0004\ba\u0010\u0007J\u000f\u0010b\u001a\u00020\bH\u0002¢\u0006\u0004\bb\u0010\u0007J\u0019\u0010e\u001a\u00020\b2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020\b2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0004\bg\u0010fJ\u0019\u0010h\u001a\u00020(2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0004\bh\u0010iJ\u0019\u0010j\u001a\u00020(2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0004\bj\u0010iJ\u0013\u0010k\u001a\u00020\b*\u00020KH\u0002¢\u0006\u0004\bk\u0010lJ\u0019\u0010m\u001a\u00020(2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0004\bm\u0010iJ\u0017\u0010p\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\br\u0010qJ\u0017\u0010s\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bs\u0010qJ#\u0010v\u001a\u00020(2\u0012\u0010u\u001a\n\u0012\u0006\b\u0001\u0012\u00020n0t\"\u00020nH\u0002¢\u0006\u0004\bv\u0010wJ#\u0010x\u001a\u00020(2\u0012\u0010u\u001a\n\u0012\u0006\b\u0001\u0012\u00020n0t\"\u00020nH\u0002¢\u0006\u0004\bx\u0010wJ\u0017\u0010y\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\by\u0010qJ\u0017\u0010z\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bz\u0010qJ#\u0010{\u001a\u00020(2\u0012\u0010u\u001a\n\u0012\u0006\b\u0001\u0012\u00020n0t\"\u00020nH\u0002¢\u0006\u0004\b{\u0010wJ\u0017\u0010|\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\b|\u0010qJ-\u0010~\u001a\u00020(2\b\u0010d\u001a\u0004\u0018\u00010c2\u0012\u0010}\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190t\"\u00020\u0019H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0080\u0001\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0005\b\u0080\u0001\u0010qJ\u001a\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001a\u0010\u0083\u0001\u001a\u00020\b2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J*\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0015\b\u0002\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050OH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u0088\u0001\u001a\u00020\b2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0082\u0001J$\u0010\u0089\u0001\u001a\u00020(2\u0006\u0010o\u001a\u00020n2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0019\u0010\u008b\u0001\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0005\b\u008b\u0001\u0010qJ\u0019\u0010\u008c\u0001\u001a\u00020(2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0005\b\u008c\u0001\u0010qJ#\u0010\u008e\u0001\u001a\u00020(2\u0006\u0010o\u001a\u00020n2\u0007\u0010\u008d\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J2\u0010\u0091\u0001\u001a\u00020(2\u0006\u0010o\u001a\u00020n2\u0007\u0010\u008d\u0001\u001a\u00020\u00192\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190<H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J<\u0010\u0095\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190O2\r\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190<2\r\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190<H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001b\u0010\u0097\u0001\u001a\u00020\b2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0005\b\u0097\u0001\u0010fJ\u001b\u0010\u0099\u0001\u001a\u00020\b2\u0007\u0010\u0098\u0001\u001a\u00020(H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001b\u0010\u009b\u0001\u001a\u00020\b2\u0007\u0010\u0098\u0001\u001a\u00020(H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001J\u0011\u0010\u009c\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u009c\u0001\u0010\u0007J\u0011\u0010\u009d\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u009d\u0001\u0010\u0007J\u0015\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u0001H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001f\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00012\u0007\u0010¡\u0001\u001a\u00020KH\u0082@¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b¥\u0001\u0010\u0007J\u001c\u0010§\u0001\u001a\u00020\b2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0005\b§\u0001\u0010\u001fJ\u001b\u0010¨\u0001\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0005\b¨\u0001\u0010\u001fJ\u0011\u0010©\u0001\u001a\u00020\bH\u0015¢\u0006\u0005\b©\u0001\u0010\u0007J\u0011\u0010ª\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\bª\u0001\u0010\u0007J\u001b\u0010«\u0001\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0005\b«\u0001\u0010\u000fJ6\u0010°\u0001\u001a\u00020\b2\u0007\u0010¬\u0001\u001a\u00020 2\u000f\u0010\u00ad\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190t2\b\u0010¯\u0001\u001a\u00030®\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001a\u0010³\u0001\u001a\u00020\b2\u0007\u0010²\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\b³\u0001\u0010\u001fJ\u0019\u0010´\u0001\u001a\u00020K2\u0006\u0010B\u001a\u00020 H\u0000¢\u0006\u0005\b´\u0001\u0010MJ\u001b\u0010µ\u0001\u001a\u00020\b2\b\u0010d\u001a\u0004\u0018\u00010cH\u0014¢\u0006\u0005\bµ\u0001\u0010fJ-\u0010¹\u0001\u001a\u00020\b2\u0007\u0010¶\u0001\u001a\u00020 2\u0010\u0010¸\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0019\u0018\u00010·\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J-\u0010»\u0001\u001a\u00020\b2\u0007\u0010¶\u0001\u001a\u00020 2\u0010\u0010¸\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0019\u0018\u00010·\u0001H\u0016¢\u0006\u0006\b»\u0001\u0010º\u0001J\u0011\u0010¼\u0001\u001a\u00020\bH\u0017¢\u0006\u0005\b¼\u0001\u0010\u0007J\u0013\u0010½\u0001\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0005\b½\u0001\u0010\u001bJ\u0013\u0010¾\u0001\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0005\b¾\u0001\u0010\u001bJ\u0013\u0010¿\u0001\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0005\b¿\u0001\u0010\u001bJ\u0011\u0010À\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\bÀ\u0001\u0010\u0007R\u001e\u0010Ã\u0001\u001a\t\u0012\u0004\u0012\u00020K0Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010Â\u0001R\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010Ê\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R!\u0010Ð\u0001\u001a\u00030Ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R$\u0010Ô\u0001\u001a\u000f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002010Ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Û\u0001\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R!\u0010à\u0001\u001a\u00030Ü\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÝ\u0001\u0010Í\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010ã\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0019\u0010å\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010â\u0001R\u001c\u0010é\u0001\u001a\u0005\u0018\u00010æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001c\u0010í\u0001\u001a\u0005\u0018\u00010ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\"\u0010õ\u0001\u001a\u000b ò\u0001*\u0004\u0018\u00010n0n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R!\u0010ú\u0001\u001a\u00030ö\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b÷\u0001\u0010Í\u0001\u001a\u0006\bø\u0001\u0010ù\u0001R!\u0010ÿ\u0001\u001a\u00030û\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bü\u0001\u0010Í\u0001\u001a\u0006\bý\u0001\u0010þ\u0001R\u0017\u0010\u0082\u0002\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u001c\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0081\u0002R\u001c\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u0089\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001a\u0010\u0090\u0002\u001a\u00030\u008d\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0018\u0010\u0094\u0002\u001a\u00030\u0091\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001a\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0095\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002¨\u0006\u009d\u0002"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/home/ui/RealMainActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lsu/a$b;", "Lhi/e;", "Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "", "<init>", "()V", "", "i5", "t4", "X4", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Q4", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "P4", "T4", "r5", "t5", "Landroid/content/Context;", "context", "J3", "(Landroid/content/Context;)V", "k5", "", "O3", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "u4", "(Landroid/os/Bundle;)V", "", "itemId", "K3", "(I)Ljava/lang/Integer;", "count", "p5", "(Ljava/lang/Integer;)V", "index", "", "a4", "(I)Z", "V4", "()Z", "q4", "e5", "g5", "resId", "Landroid/view/View;", "x3", "(II)Landroid/view/View;", "badge", "c5", "(Landroid/view/View;Ljava/lang/String;)V", "m3", "(Landroid/view/View;)V", "I3", "U3", "(Landroid/os/Bundle;)I", "", "list", "selectedId", "K4", "(Ljava/util/List;I)V", "S4", "id", "b5", "(II)Z", "o4", "n5", "(II)V", "h5", "(I)V", "q5", "Landroidx/fragment/app/Fragment;", "T3", "(I)Landroidx/fragment/app/Fragment;", "controlName", "", "kvMap", "l5", "(ILjava/lang/String;Ljava/util/Map;)V", "arg", "m5", "(Ljava/lang/String;)V", "N3", "()Landroid/os/Bundle;", "r3", "()Landroidx/fragment/app/Fragment;", "p3", "o3", "t3", "s3", "Z4", "Y4", "v3", "d5", "r4", "Landroid/content/Intent;", "intent", "d4", "(Landroid/content/Intent;)V", "n4", "m4", "(Landroid/content/Intent;)Z", "j4", "W4", "(Landroidx/fragment/app/Fragment;)V", "g4", "Landroid/net/Uri;", "uri", "E4", "(Landroid/net/Uri;)Z", "z4", "C4", "", "uris", "D4", "([Landroid/net/Uri;)Z", "y4", "G4", "H4", "A4", "F4", "keywords", "w3", "(Landroid/content/Intent;[Ljava/lang/String;)Z", "B4", "k4", "(Landroid/net/Uri;)V", "p4", "params", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "I4", "(Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "b4", "e4", "(Landroid/net/Uri;Landroid/content/Intent;)Z", "Y3", "l4", "authority", "W3", "(Landroid/net/Uri;Ljava/lang/String;)Z", "pathParamsNames", "X3", "(Landroid/net/Uri;Ljava/lang/String;Ljava/util/List;)Z", "sections", "parameters", "L4", "(Ljava/util/List;Ljava/util/List;)Ljava/util/Map;", "U4", "coldStartup", "F3", "(Z)V", "C3", "o5", "z3", "Lcom/alibaba/aliexpress/masonry/track/b;", "y3", "()Lcom/alibaba/aliexpress/masonry/track/b;", "fragment", "Lpe/d;", "u5", "(Landroidx/fragment/app/Fragment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s4", "bundle", "u3", "onCreate", "onStart", MessageID.onStop, "onEventHandler", "requestCode", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "outState", "onSaveInstanceState", "q3", "onNewIntent", "p0", "", "p1", "L", "(ILjava/util/List;)V", "E1", "onBackPressed", "getPage", "S0", "getSPM_B", "onDestroy", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "fragments", "Landroid/os/Handler;", "q0", "Landroid/os/Handler;", "handler", "r0", "Z", "isCreated", "Lx8/d;", "s0", "Lkotlin/Lazy;", "M3", "()Lx8/d;", "backgroundExecutor", "", "t0", "Ljava/util/Map;", "badgeMap", "Lcom/alibaba/aliexpresshd/home/manager/ProfileItemManager;", "u0", "Lcom/alibaba/aliexpresshd/home/manager/ProfileItemManager;", "profileItemManager", "v0", "Landroidx/fragment/app/Fragment;", "currentFragment", "Lcom/alibaba/aliexpresshd/home/ui/b;", "w0", "V3", "()Lcom/alibaba/aliexpresshd/home/ui/b;", "switchModel", "x0", "I", "preSelectItemId", "y0", "currentSelectItemId", "Landroid/content/BroadcastReceiver;", "z0", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/SharedPreferences;", "A0", "Landroid/content/SharedPreferences;", "preferences", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "B0", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "navigation", "kotlin.jvm.PlatformType", "C0", "Landroid/net/Uri;", "pcpShareUrl", "Lgo/c;", "D0", "Q3", "()Lgo/c;", "geolocationService", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerNavigationControllerImpl;", "E0", "S3", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerNavigationControllerImpl;", "mixerNavigationController", "F0", "Ljava/lang/String;", "chatUrl", "Lt8/a;", "G0", "Lt8/a;", "navigationAnimationController", "H0", "deeplinkBeingProcessed", "Lcom/alibaba/aliexpresshd/home/BottomNavigationConfigurator;", "I0", "Lcom/alibaba/aliexpresshd/home/BottomNavigationConfigurator;", "bottomNavigationConfigurator", "Lcom/aliexpress/aer/module/aer/channels/navigation/a;", "J0", "Lcom/aliexpress/aer/module/aer/channels/navigation/a;", "bigSaveDeeplinkHandler", "com/alibaba/aliexpresshd/home/ui/RealMainActivity$b", "R3", "()Lcom/alibaba/aliexpresshd/home/ui/RealMainActivity$b;", "materialContainerTransformSharedElementCallback", "Ls8/p;", "P3", "()Ls8/p;", "currentTab", "K0", "NeedStayInAeFromTrafficException", "GoogleDeferredDeeplinkException", "a", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRealMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealMainActivity.kt\ncom/alibaba/aliexpresshd/home/ui/RealMainActivity\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1586:1\n655#1,8:1589\n216#2,2:1587\n216#2,2:1614\n1869#3,2:1597\n1869#3,2:1599\n1869#3,2:1610\n1869#3,2:1612\n1#4:1601\n12637#5,2:1602\n12637#5,2:1604\n12637#5,2:1606\n12637#5,2:1608\n*S KotlinDebug\n*F\n+ 1 RealMainActivity.kt\ncom/alibaba/aliexpresshd/home/ui/RealMainActivity\n*L\n582#1:1589,8\n337#1:1587,2\n1360#1:1614,2\n692#1:1597,2\n976#1:1599,2\n1277#1:1610,2\n1355#1:1612,2\n1186#1:1602,2\n1190#1:1604,2\n1203#1:1606,2\n1211#1:1608,2\n*E\n"})
/* loaded from: classes.dex */
public final class RealMainActivity extends AEBasicActivity implements AbstractC21602a.b, InterfaceC15141e, InterfaceC5095q0 {

    /* renamed from: K0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: L0 */
    public static final int f14255L0 = C4145R.c.f14125d;

    /* renamed from: M0 */
    public static final String[] f14256M0 = {"android.permission.READ_PHONE_STATE"};

    /* renamed from: N0 */
    public static boolean f14257N0;

    /* renamed from: O0 */
    public static boolean f14258O0;

    /* renamed from: A0, reason: from kotlin metadata */
    public SharedPreferences preferences;

    /* renamed from: B0, reason: from kotlin metadata */
    public BottomNavigationView navigation;

    /* renamed from: F0, reason: from kotlin metadata */
    public final String chatUrl;

    /* renamed from: G0, reason: from kotlin metadata */
    public C21806a navigationAnimationController;

    /* renamed from: H0, reason: from kotlin metadata */
    public String deeplinkBeingProcessed;

    /* renamed from: I0, reason: from kotlin metadata */
    public BottomNavigationConfigurator bottomNavigationConfigurator;

    /* renamed from: J0, reason: from kotlin metadata */
    public C7043a bigSaveDeeplinkHandler;

    /* renamed from: r0, reason: from kotlin metadata */
    public boolean isCreated;

    /* renamed from: u0, reason: from kotlin metadata */
    public ProfileItemManager profileItemManager;

    /* renamed from: v0, reason: from kotlin metadata */
    public Fragment currentFragment;

    /* renamed from: z0, reason: from kotlin metadata */
    public BroadcastReceiver receiver;

    /* renamed from: p0, reason: from kotlin metadata */
    public final SparseArray fragments = new SparseArray();

    /* renamed from: q0, reason: from kotlin metadata */
    public final Handler handler = new Handler(Looper.getMainLooper());

    /* renamed from: s0, reason: from kotlin metadata */
    public final Lazy backgroundExecutor = LazyKt.lazy(new Function0() { // from class: com.alibaba.aliexpresshd.home.ui.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RealMainActivity.m17635n3(this.f14291a);
        }
    });

    /* renamed from: t0, reason: from kotlin metadata */
    public final Map badgeMap = new LinkedHashMap();

    /* renamed from: w0, reason: from kotlin metadata */
    public final Lazy switchModel = LazyKt.lazy(new Function0() { // from class: com.alibaba.aliexpresshd.home.ui.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RealMainActivity.m17632j5(this.f14301a);
        }
    });

    /* renamed from: x0, reason: from kotlin metadata */
    public int preSelectItemId = -1;

    /* renamed from: y0, reason: from kotlin metadata */
    public int currentSelectItemId = -1;

    /* renamed from: C0, reason: from kotlin metadata */
    public Uri pcpShareUrl = Uri.EMPTY;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy geolocationService = LazyKt.lazy(new Function0() { // from class: com.alibaba.aliexpresshd.home.ui.s
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RealMainActivity.m17595L3(this.f14307a);
        }
    });

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy mixerNavigationController = LazyKt.lazy(new Function0() { // from class: com.alibaba.aliexpresshd.home.ui.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RealMainActivity.m17597M4(this.f14308a);
        }
    });

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/home/ui/RealMainActivity$GoogleDeferredDeeplinkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class GoogleDeferredDeeplinkException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoogleDeferredDeeplinkException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/home/ui/RealMainActivity$NeedStayInAeFromTrafficException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "url", "", "<init>", "(Ljava/lang/String;)V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class NeedStayInAeFromTrafficException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NeedStayInAeFromTrafficException(@NotNull String url) {
            super(url);
            Intrinsics.checkNotNullParameter(url, "url");
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.home.ui.RealMainActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m17730a() {
            return RealMainActivity.f14257N0;
        }

        public Companion() {
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.home.ui.RealMainActivity$b */
    public static final class SharedElementCallbackC4190b extends AbstractSharedElementCallbackC19025a {
        @Override // m20.AbstractSharedElementCallbackC19025a, android.app.SharedElementCallback
        public void onMapSharedElements(List names, Map sharedElements) {
            Intrinsics.checkNotNullParameter(names, "names");
            Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
            names.clear();
            sharedElements.clear();
            super.onMapSharedElements(names, sharedElements);
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.home.ui.RealMainActivity$c */
    /* loaded from: classes4.dex */
    public static final class C4191c implements InterfaceC22816b {
        public C4191c() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            BottomNavigationView bottomNavigationView;
            if (RealMainActivity.this.currentSelectItemId <= 0 || (bottomNavigationView = RealMainActivity.this.navigation) == null) {
                return;
            }
            bottomNavigationView.setSelectedItemId(RealMainActivity.this.currentSelectItemId);
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            BottomNavigationView bottomNavigationView = RealMainActivity.this.navigation;
            if (bottomNavigationView != null) {
                bottomNavigationView.setSelectedItemId(C4145R.c.f14132k);
            }
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.home.ui.RealMainActivity$d */
    public static final class C4192d implements InterfaceC2143d0, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f14283a;

        public C4192d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f14283a = function;
        }

        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: a */
        public final /* synthetic */ void mo3238a(Object obj) {
            this.f14283a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC2143d0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.f14283a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public RealMainActivity() {
        String string;
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("aer_chat_config");
        this.chatUrl = (jSONObjectM72853l == null || (string = jSONObjectM72853l.getString("link")) == null) ? "https://m.aliexpress.ru/new_inapp_browser/?url=https%3A%2F%2Fwapi.aliexpress.ru%2Fchat%3Fentry_point%3DProfileBell" : string;
        this.bigSaveDeeplinkHandler = new C7043a();
    }

    /* renamed from: A3 */
    public static final boolean m17585A3(RealMainActivity realMainActivity) {
        if (!C17759a.m57872x0()) {
            AbstractC14076b.m49740a();
            AbstractC4064f.m17071n(realMainActivity.getApplicationContext());
            AbstractC18761a.m60375b();
        }
        C21919b.m69977b().m69979a();
        return false;
    }

    /* renamed from: B3 */
    public static final void m17586B3(MessageQueue.IdleHandler idleHandler) {
        Looper.myQueue().addIdleHandler(idleHandler);
    }

    /* renamed from: D3 */
    public static final boolean m17587D3(RealMainActivity realMainActivity) {
        realMainActivity.m29827F2();
        return false;
    }

    /* renamed from: E3 */
    public static final void m17588E3(MessageQueue.IdleHandler idleHandler) {
        Looper.myQueue().addIdleHandler(idleHandler);
    }

    /* renamed from: G3 */
    public static final void m17589G3(final RealMainActivity realMainActivity) {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.alibaba.aliexpresshd.home.ui.r
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return RealMainActivity.m17590H3(this.f14306a);
            }
        });
    }

    /* renamed from: H3 */
    public static final boolean m17590H3(RealMainActivity realMainActivity) {
        realMainActivity.m17705o5();
        IPushService iPushService = (IPushService) AbstractC20694c.getServiceInstance(IPushService.class);
        if (iPushService == null) {
            return false;
        }
        iPushService.trackNotificationStatus();
        return false;
    }

    /* renamed from: J4 */
    public static /* synthetic */ MixerArgs.Builder m17592J4(RealMainActivity realMainActivity, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        return realMainActivity.m17653I4(map);
    }

    /* renamed from: L3 */
    public static final C14938c m17595L3(RealMainActivity realMainActivity) {
        return new C14938c(realMainActivity);
    }

    /* renamed from: M4 */
    public static final MixerNavigationControllerImpl m17597M4(final RealMainActivity realMainActivity) {
        return new MixerNavigationControllerImpl(realMainActivity, new Function0() { // from class: com.alibaba.aliexpresshd.home.ui.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RealMainActivity.m17599N4(this.f14303a);
            }
        }, null, null, new Function0() { // from class: com.alibaba.aliexpresshd.home.ui.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RealMainActivity.m17601O4(this.f14304a);
            }
        }, 12, null);
    }

    /* renamed from: N4 */
    public static final FragmentManager m17599N4(RealMainActivity realMainActivity) {
        C21477p c21477pM17662P3 = realMainActivity.m17662P3();
        if (c21477pM17662P3 != null) {
            return c21477pM17662P3.m9591i2();
        }
        return null;
    }

    /* renamed from: O4 */
    public static final Integer m17601O4(RealMainActivity realMainActivity) {
        C21477p c21477pM17662P3 = realMainActivity.m17662P3();
        if (c21477pM17662P3 != null) {
            return Integer.valueOf(c21477pM17662P3.getFragmentContainerId());
        }
        return null;
    }

    /* renamed from: R4 */
    public static final Unit m17605R4() {
        C14503a.f42880a.m51048c();
        return Unit.INSTANCE;
    }

    /* renamed from: Z3 */
    public static final void m17614Z3(RealMainActivity realMainActivity) {
        BottomNavigationView bottomNavigationView = realMainActivity.navigation;
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(C4145R.c.f14131j);
        }
    }

    /* renamed from: a5 */
    public static final void m17616a5(RealMainActivity realMainActivity) {
        realMainActivity.m17680Y4();
    }

    /* renamed from: c4 */
    public static final void m17619c4(RealMainActivity realMainActivity) {
        BottomNavigationView bottomNavigationView = realMainActivity.navigation;
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(C4145R.c.f14133l);
        }
    }

    /* renamed from: d4 */
    private final void m17621d4(Intent intent) {
        this.deeplinkBeingProcessed = intent != null ? AbstractC4748a.m19842d(intent) : null;
        if (m17699m4(intent)) {
            this.deeplinkBeingProcessed = null;
            NavigationTracer.m21116n(intent);
        } else if (m17693j4(intent)) {
            this.deeplinkBeingProcessed = null;
            NavigationTracer.m21116n(intent);
        } else {
            m17701n4(intent);
            if (!m17689g4(intent)) {
                m17672U4(intent);
            }
            this.deeplinkBeingProcessed = null;
        }
    }

    /* renamed from: f4 */
    public static final void m17624f4(RealMainActivity realMainActivity) {
        BottomNavigationView bottomNavigationView = realMainActivity.navigation;
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(C4145R.c.f14137p);
        }
    }

    /* renamed from: f5 */
    public static final WindowInsetsCompat m17625f5(RealMainActivity realMainActivity, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7478b());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        BottomNavigationView bottomNavigationView = realMainActivity.navigation;
        C21374c c21374cM68588b = C21374c.m68588b(0, 0, 0, bottomNavigationView != null ? RangesKt.coerceAtMost(bottomNavigationView.getHeight(), c21374cM7460f.f63319d) : 0);
        Intrinsics.checkNotNullExpressionValue(c21374cM68588b, "of(...)");
        C21374c c21374cM68590d = C21374c.m68590d(c21374cM7460f, c21374cM68588b);
        Intrinsics.checkNotNullExpressionValue(c21374cM68590d, "subtract(...)");
        return new WindowInsetsCompat.C1653b(insets).m7486b(WindowInsetsCompat.Type.m7481e(), C21374c.f63315e).m7486b(WindowInsetsCompat.Type.m7478b(), c21374cM68590d).m7485a();
    }

    /* renamed from: h4 */
    public static final boolean m17628h4(RealMainActivity realMainActivity, Uri uri, String authority, List params) {
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNull(uri);
        return realMainActivity.m17677X3(uri, authority, params);
    }

    /* renamed from: i4 */
    public static final boolean m17630i4(RealMainActivity realMainActivity, Uri uri, String authority) {
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNull(uri);
        return realMainActivity.m17675W3(uri, authority);
    }

    /* renamed from: j5 */
    public static final C4194b m17632j5(RealMainActivity realMainActivity) {
        return (C4194b) AbstractC2175t0.m10420a(realMainActivity).m10405a(C4194b.class);
    }

    /* renamed from: n3 */
    public static final C22934d m17635n3(RealMainActivity realMainActivity) {
        return new C22934d(realMainActivity.handler);
    }

    /* renamed from: s5 */
    public static final void m17636s5(String str, Map map) {
        String str2;
        String str3;
        String str4;
        String str5;
        SharedPreferences.Editor editorEdit = AbstractC8160a.m30717b().getSharedPreferences("safemode", 0).edit();
        if (map != null && (str4 = (String) map.get("enable_safemode")) != null && str4.length() > 0 && (str5 = (String) map.get("enable_native_crash_v2")) != null && str5.length() > 0) {
            boolean zEquals = TextUtils.equals((CharSequence) map.get("enable_safemode"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            boolean zEquals2 = TextUtils.equals((CharSequence) map.get("enable_native_crash_v2"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            editorEdit.putBoolean("enable_safemode", zEquals);
            editorEdit.putBoolean("enable_native_crash_v2", zEquals2);
        }
        if (map != null && (str3 = (String) map.get("enable_abnormal_launch")) != null && str3.length() > 0) {
            editorEdit.putBoolean("enable_abnormal_launch", TextUtils.equals((CharSequence) map.get("enable_abnormal_launch"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
        }
        if (map != null && (str2 = (String) map.get("abnormal_blacklist")) != null && str2.length() > 0) {
            editorEdit.putString("abnormal_blacklist", (String) map.get("abnormal_blacklist"));
        }
        editorEdit.commit();
    }

    /* renamed from: u3 */
    private final void m17637u3(Bundle bundle) {
        if (bundle != null) {
            return;
        }
        C21519a.f63778d.m69064c();
        C4959a.f17548d.m69064c();
    }

    /* renamed from: v4 */
    public static final boolean m17638v4(RealMainActivity realMainActivity, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Integer numM17655K3 = realMainActivity.m17655K3(menuItem.getItemId());
        int iIntValue = numM17655K3 != null ? numM17655K3.intValue() : -1;
        int itemId = menuItem.getItemId();
        return itemId == C4145R.c.f14132k ? realMainActivity.m17682a4(iIntValue) : itemId == C4145R.c.f14134m ? realMainActivity.m17710q4(iIntValue) : realMainActivity.m17684b5(menuItem.getItemId(), iIntValue);
    }

    /* renamed from: w4 */
    public static final Unit m17639w4(RealMainActivity realMainActivity, Boolean bool) {
        int i11;
        BottomNavigationView bottomNavigationView;
        if (bool != null && (i11 = realMainActivity.preSelectItemId) > 0 && (bottomNavigationView = realMainActivity.navigation) != null) {
            bottomNavigationView.setSelectedItemId(i11);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: x4 */
    public static final Unit m17640x4(RealMainActivity realMainActivity, Integer num) {
        realMainActivity.m17708p5(num);
        return Unit.INSTANCE;
    }

    /* renamed from: A4 */
    public final boolean m17641A4(Uri... uris) {
        if (C17759a.m57802C0()) {
            for (Uri uri : uris) {
                List<String> pathSegments = uri.getPathSegments();
                Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
                if (Intrinsics.areEqual(CollectionsKt.firstOrNull((List) pathSegments), "top")) {
                    return true;
                }
                List<String> pathSegments2 = uri.getPathSegments();
                Intrinsics.checkNotNullExpressionValue(pathSegments2, "getPathSegments(...)");
                if (Intrinsics.areEqual(CollectionsKt.firstOrNull((List) pathSegments2), "combo")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: B4 */
    public final boolean m17642B4(Uri uri) {
        return (Intrinsics.areEqual(uri.getAuthority(), "m.aliexpress.com") || Intrinsics.areEqual(uri.getAuthority(), "aliexpress.ru")) && Intrinsics.areEqual(uri.getPath(), "/");
    }

    /* renamed from: C3 */
    public final void m17643C3(boolean coldStartup) {
        final MessageQueue.IdleHandler idleHandler = new MessageQueue.IdleHandler() { // from class: com.alibaba.aliexpresshd.home.ui.e
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return RealMainActivity.m17587D3(this.f14293a);
            }
        };
        this.handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.f
            @Override // java.lang.Runnable
            public final void run() {
                RealMainActivity.m17588E3(idleHandler);
            }
        }, 1000L);
    }

    /* renamed from: C4 */
    public final boolean m17644C4(Uri uri) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.startsWith$default(string, "https://aliexpress.ru/promotions_sl_benefit_days", false, 2, (Object) null);
    }

    /* renamed from: D4 */
    public final boolean m17645D4(Uri... uris) {
        for (Uri uri : uris) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (Intrinsics.areEqual(CollectionsKt.firstOrNull((List) pathSegments), "one-price")) {
                return true;
            }
        }
        return false;
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: E1 */
    public void mo17646E1(int p02, List p12) {
        RealMainActivity realMainActivity;
        try {
            String[] strArr = f14256M0;
            if (AbstractC21602a.m69284d(this, (String[]) Arrays.copyOf(strArr, strArr.length)) || C14059a.m49704b().m49717n()) {
                return;
            }
            C14059a.m49704b().m49716m(true);
            TrackUtil.onCommitEvent("Permission_First_Request_Must_Permission", null);
            realMainActivity = this;
            try {
                AbstractC7859a.m29429m(realMainActivity, true, true, getString(C4145R.e.f14156i), 100, (String[]) Arrays.copyOf(strArr, strArr.length));
            } catch (Exception e11) {
                e = e11;
                AbstractC8190i.m30866d(realMainActivity.f24421K, e, new Object[0]);
            }
        } catch (Exception e12) {
            e = e12;
            realMainActivity = this;
        }
    }

    /* renamed from: E4 */
    public final boolean m17647E4(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        return Intrinsics.areEqual(CollectionsKt.firstOrNull((List) pathSegments), "popular");
    }

    /* renamed from: F3 */
    public final void m17648F3(boolean coldStartup) {
        this.handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.i
            @Override // java.lang.Runnable
            public final void run() {
                RealMainActivity.m17589G3(this.f14297a);
            }
        }, 5000L);
    }

    /* renamed from: F4 */
    public final boolean m17649F4(Uri uri) {
        return Intrinsics.areEqual(uri.getAuthority(), "promotion.aliexpress.ru");
    }

    /* renamed from: G4 */
    public final boolean m17650G4(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        return Intrinsics.areEqual(CollectionsKt.firstOrNull((List) pathSegments), "qna");
    }

    /* renamed from: H4 */
    public final boolean m17651H4(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String str = (String) CollectionsKt.firstOrNull((List) pathSegments);
        return Intrinsics.areEqual(str, "star-coupons") || Intrinsics.areEqual(str, "star-coupons-2") || Intrinsics.areEqual(str, "coupons") || Intrinsics.areEqual(str, "starsmania");
    }

    /* renamed from: I3 */
    public final void m17652I3() throws Exception {
        AbstractC2075o0 abstractC2075o0M9794r = m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        List<Fragment> listM9705F0 = m9661l1().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        for (Fragment fragment : listM9705F0) {
            if (!(fragment instanceof C21477p)) {
                abstractC2075o0M9794r.mo9925o(fragment);
            }
        }
        try {
            abstractC2075o0M9794r.mo9921j();
        } catch (Exception e11) {
            try {
                abstractC2075o0M9794r.mo9919h();
                m9661l1().m9778l0();
            } catch (Exception e12) {
                ExceptionsKt.addSuppressed(e12, e11);
                throw e12;
            }
        }
    }

    /* renamed from: I4 */
    public final MixerArgs.Builder m17653I4(Map params) {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21549b().m21517b());
        builder.m20727h(new MixerArgs.Builder.C4989a("Categories", true));
        builder.m20732m("https://aliexpress.ru/categories");
        builder.m20733n(params);
        return builder;
    }

    /* renamed from: J3 */
    public final void m17654J3(Context context) {
        SharedPreferences sharedPreferences = this.preferences;
        String string = sharedPreferences != null ? sharedPreferences.getString(Constants.DEEPLINK, null) : null;
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new GoogleDeferredDeeplinkException("Received deferred deeplink '" + string + "'"), null, 2, null);
        HashMap map = new HashMap();
        map.put("url", string);
        if (string == null || string.length() == 0) {
            TrackUtil.onCommitEvent("Traffic_Firebase_DDL_Fail", map);
            return;
        }
        Nav.m30740h(context).m30750D(string);
        AbstractC8190i.m30863a("Firebase deferred deeplink", string, new Object[0]);
        TrackUtil.onCommitEvent("Traffic_Firebase_DDL_Success", map);
    }

    /* renamed from: K3 */
    public final Integer m17655K3(int itemId) {
        Menu menu;
        BottomNavigationView bottomNavigationView = this.navigation;
        if (bottomNavigationView == null || (menu = bottomNavigationView.getMenu()) == null) {
            return null;
        }
        int size = menu.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (menu.getItem(i11).getItemId() == itemId) {
                return Integer.valueOf(i11);
            }
        }
        return null;
    }

    /* renamed from: K4 */
    public final void m17656K4(List list, int selectedId) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC2075o0 abstractC2075o0M9794r = m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Fragment fragmentM9792q0 = m9661l1().m9792q0(String.valueOf(iIntValue));
            if (fragmentM9792q0 != null) {
                this.fragments.put(iIntValue, fragmentM9792q0);
                if (iIntValue != selectedId) {
                    abstractC2075o0M9794r.mo9924n(fragmentM9792q0);
                }
            }
        }
        abstractC2075o0M9794r.mo9920i();
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: L */
    public void mo17657L(int p02, List p12) {
        TrackUtil.onCommitEvent("Permission_On_Must_Permissions_Denied", null);
    }

    /* renamed from: L4 */
    public final Map m17658L4(List sections, List parameters) {
        int i11;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = parameters.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int iIndexOf = sections.indexOf(str);
            if (iIndexOf != -1 && (i11 = iIndexOf + 1) < sections.size()) {
                linkedHashMap.put(str, sections.get(i11));
            }
        }
        return linkedHashMap;
    }

    /* renamed from: M3 */
    public final C22934d m17659M3() {
        return (C22934d) this.backgroundExecutor.getValue();
    }

    /* renamed from: N3 */
    public final Bundle m17660N3() {
        Uri data;
        String string;
        Bundle bundle = new Bundle();
        try {
            Intent intent = getIntent();
            if ((intent != null ? intent.getStringExtra("type") : null) != null) {
                bundle.putString("type", intent.getStringExtra("type"));
            }
            if (intent != null && (data = intent.getData()) != null && (string = data.toString()) != null && StringsKt.contains$default((CharSequence) string, (CharSequence) "index", false, 2, (Object) null)) {
                Uri data2 = intent.getData();
                bundle.putString("url", data2 != null ? data2.toString() : null);
            }
            return bundle;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return bundle;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* renamed from: O3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m17661O3() {
        /*
            r4 = this;
            java.lang.String[] r0 = android.os.Build.SUPPORTED_ABIS
            r1 = 1
            if (r0 == 0) goto L11
            int r2 = r0.length
            r3 = 0
            if (r2 != 0) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L11
            r0 = r0[r3]
            goto L13
        L11:
            java.lang.String r0 = ""
        L13:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L1b
            java.lang.String r0 = "armeabi"
        L1b:
            java.lang.String r2 = "x86"
            boolean r2 = kotlin.text.StringsKt.equals(r0, r2, r1)
            if (r2 != 0) goto L43
            java.lang.String r2 = "x86_64"
            boolean r2 = kotlin.text.StringsKt.equals(r0, r2, r1)
            if (r2 == 0) goto L2c
            goto L43
        L2c:
            java.lang.String r2 = "mips"
            boolean r2 = kotlin.text.StringsKt.equals(r0, r2, r1)
            if (r2 != 0) goto L40
            java.lang.String r2 = "mips64"
            boolean r0 = kotlin.text.StringsKt.equals(r0, r2, r1)
            if (r0 == 0) goto L3d
            goto L40
        L3d:
            java.lang.String r0 = "ARMEABI_CTRL"
            return r0
        L40:
            java.lang.String r0 = "MIPS_CTRL"
            return r0
        L43:
            java.lang.String r0 = "X86_CTRL"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.home.p059ui.RealMainActivity.m17661O3():java.lang.String");
    }

    /* renamed from: P3 */
    public final C21477p m17662P3() {
        Fragment fragment = this.currentFragment;
        if (fragment != null) {
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                fragment = null;
            }
            if (fragment instanceof C21477p) {
                return (C21477p) fragment;
            }
        }
        return null;
    }

    /* renamed from: P4 */
    public final void m17663P4(EventBean event) {
        ProfileItemManager profileItemManager;
        ProfileItemManager profileItemManager2;
        ProfileItemManager profileItemManager3;
        Integer numValueOf = event != null ? Integer.valueOf(event.getEventId()) : null;
        if (numValueOf != null && numValueOf.intValue() == 100) {
            if (!C17759a.m57870w0() || (profileItemManager3 = this.profileItemManager) == null) {
                return;
            }
            profileItemManager3.m17581o(true);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 102) {
            m17719t5();
            if (!C17759a.m57870w0() || (profileItemManager2 = this.profileItemManager) == null) {
                return;
            }
            profileItemManager2.m17581o(false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 106) {
            m17719t5();
        } else if (numValueOf != null && numValueOf.intValue() == 104 && C17759a.m57870w0() && (profileItemManager = this.profileItemManager) != null) {
            profileItemManager.m17581o(true);
        }
    }

    /* renamed from: Q3 */
    public final C14938c m17664Q3() {
        return (C14938c) this.geolocationService.getValue();
    }

    /* renamed from: Q4 */
    public final void m17665Q4(EventBean event) {
        if (event.getEventId() == 100) {
            ((C4194b) AbstractC2175t0.m10420a(this).m10405a(C4194b.class)).m17737X();
        }
    }

    /* renamed from: R3 */
    public final SharedElementCallbackC4190b m17666R3() {
        return new SharedElementCallbackC4190b();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: S0 */
    public String mo17148S0() {
        String strMo17148S0;
        InterfaceC4083b interfaceC4083bM17725y3 = m17725y3();
        return (interfaceC4083bM17725y3 == null || (strMo17148S0 = interfaceC4083bM17725y3.mo17148S0()) == null) ? super.mo17148S0() : strMo17148S0;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0
    /* renamed from: S3, reason: merged with bridge method [inline-methods] */
    public MixerNavigationControllerImpl mo17727z0() {
        return (MixerNavigationControllerImpl) this.mixerNavigationController.getValue();
    }

    /* renamed from: S4 */
    public final void m17668S4() {
        m17700m5("IM");
        Nav.m30740h(this).m30750D(this.chatUrl);
    }

    /* renamed from: T3 */
    public final Fragment m17669T3(int id2) {
        Fragment fragment = (Fragment) this.fragments.get(id2);
        if (fragment != null) {
            return fragment;
        }
        C21477p c21477pM68929b = C21477p.INSTANCE.m68929b(id2);
        this.fragments.put(id2, c21477pM68929b);
        return c21477pM68929b;
    }

    /* renamed from: T4 */
    public final void m17670T4(EventBean event) {
        if (event.getEventId() == 200) {
            AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
            Object object = event.getObject();
            Map map = object instanceof Map ? (Map) object : null;
            if (map == null) {
                return;
            }
            Object obj = map.get("count");
            Long l11 = obj instanceof Long ? (Long) obj : null;
            if (l11 != null) {
                aerShopcartService.setLocalShopcartCount((int) l11.longValue());
            }
        }
    }

    /* renamed from: U3 */
    public final int m17671U3(Bundle savedInstanceState) {
        int i11;
        if (savedInstanceState != null) {
            i11 = savedInstanceState.getInt("currentSelectItemId");
            m17656K4(savedInstanceState.getIntegerArrayList("array"), i11);
        } else {
            i11 = -1;
        }
        return i11 < 0 ? C4145R.c.f14136o : i11;
    }

    /* renamed from: U4 */
    public final void m17672U4(Intent intent) {
        String dataString;
        Bundle extras;
        String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("url");
        if (string != null && string.length() > 0 && !StringsKt.contains$default((CharSequence) string, (CharSequence) "onelink.me", false, 2, (Object) null)) {
            Nav.m30740h(this).m30761e().m30750D(string);
            return;
        }
        if (!URLUtil.isValidUrl(intent != null ? intent.getDataString() : null) || intent == null || (dataString = intent.getDataString()) == null || StringsKt.contains$default((CharSequence) dataString, (CharSequence) "onelink.me", false, 2, (Object) null)) {
            return;
        }
        Nav.m30740h(this).m30761e().m30750D(dataString);
    }

    /* renamed from: V3 */
    public final C4194b m17673V3() {
        return (C4194b) this.switchModel.getValue();
    }

    /* renamed from: V4 */
    public final boolean m17674V4() {
        AbstractC22815a.m72455a(this, null, new C4191c());
        return false;
    }

    /* renamed from: W3 */
    public final boolean m17675W3(Uri uri, String authority) {
        Intent intent;
        String query = uri.getQuery();
        if (query == null) {
            query = "";
        }
        boolean zM30750D = Nav.m30740h(this).m30750D("aecmd://" + authority + WVUtils.URL_DATA_CHAR + query);
        if (zM30750D && (intent = getIntent()) != null) {
            intent.setData(null);
        }
        return zM30750D;
    }

    /* renamed from: W4 */
    public final void m17676W4(Fragment fragment) {
        C21477p c21477p = fragment instanceof C21477p ? (C21477p) fragment : null;
        Fragment fragmentM68916e5 = c21477p != null ? c21477p.m68916e5() : null;
        if (fragmentM68916e5 != null) {
            m17676W4(fragmentM68916e5);
        } else {
            AbstractC21520b.m69059d(fragment, this.deeplinkBeingProcessed);
        }
    }

    /* renamed from: X3 */
    public final boolean m17677X3(Uri uri, String authority, List pathParamsNames) {
        Intent intent;
        Uri.Builder builderAuthority = new Uri.Builder().scheme("aecmd").authority(authority);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                builderAuthority.appendQueryParameter(str, queryParameter);
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        for (Map.Entry entry : m17658L4(pathSegments, pathParamsNames).entrySet()) {
            builderAuthority.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderAuthority.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        boolean zM30750D = Nav.m30740h(this).m30750D(string);
        if (zM30750D && (intent = getIntent()) != null) {
            intent.setData(null);
        }
        return zM30750D;
    }

    /* renamed from: X4 */
    public final void m17678X4() {
        EventCenter.m30729a().m30735g(this, EventType.build(AbstractC14807a.f43793a, 100));
        EventCenter.m30729a().m30735g(this, EventType.build(AbstractC14807a.f43793a, 102));
        EventCenter.m30729a().m30735g(this, EventType.build(AbstractC14807a.f43793a, 106));
        EventCenter.m30729a().m30735g(this, EventType.build(AbstractC14807a.f43793a, 104));
        EventCenter.m30729a().m30735g(this, EventType.build("ShopCartEvent", 200));
        EventCenter.m30729a().m30735g(this, EventType.build("BOTTOM_NAVIGATION_PRE_INIT_EVENT", 0), EventType.build("BOTTOM_NAVIGATION_INIT_EVENT", 0));
    }

    /* renamed from: Y3 */
    public final boolean m17679Y3(Uri uri) {
        Menu menu;
        BottomNavigationView bottomNavigationView = this.navigation;
        if (((bottomNavigationView == null || (menu = bottomNavigationView.getMenu()) == null) ? null : menu.findItem(C4145R.c.f14131j)) == null) {
            m17675W3(uri, "bigsaveDeeplink");
            return true;
        }
        this.bigSaveDeeplinkHandler.m26867b(uri);
        this.handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                RealMainActivity.m17614Z3(this.f14292a);
            }
        });
        return true;
    }

    /* renamed from: Y4 */
    public final void m17680Y4() {
        if (TextUtils.isEmpty(C14059a.m49704b().m49710g("app_first_start_time", ""))) {
            C14059a.m49704b().m49714k("app_first_start_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
        }
    }

    /* renamed from: Z4 */
    public final void m17681Z4() {
        try {
            this.handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.y
                @Override // java.lang.Runnable
                public final void run() {
                    RealMainActivity.m17616a5(this.f14314a);
                }
            }, 2000L);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a4 */
    public final boolean m17682a4(int index) {
        AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
        if (aerShopcartService == null) {
            return false;
        }
        return (!aerShopcartService.getAddToCartNeedLogin() || (aerShopcartService.getAddToCartNeedLogin() && C7039f.f22165a.mo26839a())) ? m17684b5(C4145R.c.f14132k, index) : m17674V4();
    }

    /* renamed from: b4 */
    public final void m17683b4(Uri uri) {
        Menu menu;
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String str = (String) CollectionsKt.getOrNull(pathSegments, 1);
        if (str == null || StringsKt.isBlank(str)) {
            BottomNavigationView bottomNavigationView = this.navigation;
            if (((bottomNavigationView == null || (menu = bottomNavigationView.getMenu()) == null) ? null : menu.findItem(C4145R.c.f14133l)) != null) {
                this.handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        RealMainActivity.m17619c4(this.f14313a);
                    }
                });
                return;
            } else {
                Nav.m30740h(this).m30750D(m17653I4(MapsKt.mapOf(TuplesKt.m57998to("isNeedDisplayNavbar", Boolean.TRUE))).m20723c(MixerArgs.Builder.ScreenType.SCREEN_ADD));
                return;
            }
        }
        String strM69957a = C21905a.f65231a.m69957a(uri);
        if (strM69957a != null && !StringsKt.isBlank(strM69957a)) {
            Nav.m30740h(this).m30755I(AbstractC1586d.m7068b(TuplesKt.m57998to("keywords", strM69957a), TuplesKt.m57998to("cid", str))).m30750D("http://m.aliexpress.com/app/aer-search.htm");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("aecmd://list?cid=");
        sb2.append(str);
        sb2.append("&");
        sb2.append("osf");
        sb2.append("=");
        sb2.append("nav_category");
        sb2.append("&source=");
        sb2.append("nav_category");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            sb2.append("&");
            sb2.append(str2);
            sb2.append("=");
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter != null) {
                sb2.append(URLEncoder.encode(queryParameter, Constants.ENCODING));
            }
        }
        Nav.m30740h(this).m30750D(sb2.toString());
    }

    /* renamed from: b5 */
    public final boolean m17684b5(int id2, int index) {
        if (id2 == this.currentSelectItemId && m17704o4()) {
            return false;
        }
        m17702n5(id2, index);
        m17691h5(id2);
        m17711q5(id2);
        return true;
    }

    /* renamed from: c5 */
    public final void m17685c5(View badge, String count) {
        View viewFindViewById = badge.findViewById(C4145R.c.f14122a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(count);
        m17698m3(badge);
    }

    /* renamed from: d5 */
    public final void m17686d5() {
        f14258O0 = true;
    }

    /* renamed from: e4 */
    public final boolean m17687e4(Uri uri, Intent intent) {
        Menu menu;
        BottomNavigationView bottomNavigationView = this.navigation;
        boolean z11 = ((bottomNavigationView == null || (menu = bottomNavigationView.getMenu()) == null) ? null : menu.findItem(C4145R.c.f14137p)) != null;
        this.pcpShareUrl = uri;
        if (z11) {
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build("MainVenue", 0), MapsKt.mapOf(TuplesKt.m57998to("shareURL", uri.toString()))));
            return this.handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.z
                @Override // java.lang.Runnable
                public final void run() {
                    RealMainActivity.m17624f4(this.f14315a);
                }
            });
        }
        String path = uri.getPath();
        Uri uriBuild = uri.buildUpon().path(path != null ? StringsKt.replace$default(path, "promotions_sl_benefit_days", C5294f.m21554g().m21516a(), false, 4, (Object) null) : null).build();
        C14469a c14469a = C14469a.f42815a;
        Intrinsics.checkNotNull(uriBuild);
        return c14469a.m50937b(intent, this, uriBuild);
    }

    /* renamed from: e5 */
    public final void m17688e5() {
        ViewCompat.m7230R0(findViewById(f14255L0), new InterfaceC1706u() { // from class: com.alibaba.aliexpresshd.home.ui.q
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return RealMainActivity.m17625f5(this.f14305a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: g4 */
    public final boolean m17689g4(Intent intent) {
        final Uri uri;
        Map mapEmptyMap;
        Bundle extras;
        Uri data;
        if (intent == null || (data = intent.getData()) == null || (uri = Uri.parse(data.toString())) == null) {
            uri = Uri.EMPTY;
        }
        if (intent == null || (extras = intent.getExtras()) == null || (mapEmptyMap = AbstractC5289a.m21515b(extras)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Object obj = mapEmptyMap.get("url");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Uri uri2 = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        if (m17647E4(uri)) {
            m17694k4(uri);
        } else if (m17729z4(uri)) {
            m17683b4(uri);
        } else {
            if (m17644C4(uri)) {
                return m17687e4(uri, intent);
            }
            if (m17651H4(uri)) {
                m17707p4(uri);
            } else {
                if (m17645D4(uri, uri2)) {
                    return m17675W3(uri, "1pnn");
                }
                if (m17726y4(uri, uri2)) {
                    return m17679Y3(uri);
                }
                C22936f c22936f = C22936f.f67903a;
                if (c22936f.m72749b(uri, uri2)) {
                    return c22936f.m72748a(uri, new Function2() { // from class: com.alibaba.aliexpresshd.home.ui.v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(RealMainActivity.m17628h4(this.f14309a, uri, (String) obj2, (List) obj3));
                        }
                    }, new Function1() { // from class: com.alibaba.aliexpresshd.home.ui.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(RealMainActivity.m17630i4(this.f14311a, uri, (String) obj2));
                        }
                    });
                }
                if (m17641A4(uri, uri2)) {
                    return m17675W3(uri, "choiceDeeplink");
                }
                if (m17649F4(uri)) {
                    return m17696l4(uri);
                }
                if (m17650G4(uri)) {
                    return m17675W3(uri, "qna");
                }
                if (m17642B4(uri)) {
                    BottomNavigationView bottomNavigationView = this.navigation;
                    if (bottomNavigationView != null) {
                        bottomNavigationView.setSelectedItemId(C4145R.c.f14136o);
                    }
                } else if (m17723w3(intent, "account")) {
                    BottomNavigationView bottomNavigationView2 = this.navigation;
                    if (bottomNavigationView2 != null) {
                        bottomNavigationView2.setSelectedItemId(C4145R.c.f14138q);
                    }
                } else if (m17723w3(intent, "shopcart")) {
                    BottomNavigationView bottomNavigationView3 = this.navigation;
                    if (bottomNavigationView3 != null) {
                        bottomNavigationView3.setSelectedItemId(C4145R.c.f14132k);
                    }
                } else if (m17723w3(intent, "home")) {
                    BottomNavigationView bottomNavigationView4 = this.navigation;
                    if (bottomNavigationView4 != null) {
                        bottomNavigationView4.setSelectedItemId(C4145R.c.f14136o);
                    }
                } else if (m17723w3(intent, "messages", "message")) {
                    m17668S4();
                }
            }
        }
        return false;
    }

    /* renamed from: g5 */
    public final void m17690g5() {
        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(C4145R.c.f14130i);
        Intrinsics.checkNotNull(bottomNavigationView);
        BottomNavigationConfigurator bottomNavigationConfigurator = new BottomNavigationConfigurator(bottomNavigationView);
        bottomNavigationConfigurator.m17559j();
        bottomNavigationConfigurator.m17563n();
        this.bottomNavigationConfigurator = bottomNavigationConfigurator;
        this.navigation = bottomNavigationView;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        String page;
        InterfaceC4083b interfaceC4083bM17725y3 = m17725y3();
        return (interfaceC4083bM17725y3 == null || (page = interfaceC4083bM17725y3.getPage()) == null) ? super.getPage() : page;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        String spm_b;
        InterfaceC4083b interfaceC4083bM17725y3 = m17725y3();
        InterfaceC4085d interfaceC4085d = interfaceC4083bM17725y3 instanceof InterfaceC4085d ? (InterfaceC4085d) interfaceC4083bM17725y3 : null;
        return (interfaceC4085d == null || (spm_b = interfaceC4085d.getSPM_B()) == null) ? super.getSPM_B() : spm_b;
    }

    /* renamed from: h5 */
    public final void m17691h5(int id2) {
        View viewFindViewById;
        View viewFindViewById2;
        AbstractC2075o0 abstractC2075o0M9794r = m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        Fragment fragment = this.currentFragment;
        if (fragment != null) {
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                fragment = null;
            }
            abstractC2075o0M9794r.mo9924n(fragment);
        }
        Fragment fragmentM17669T3 = m17669T3(id2);
        m17676W4(fragmentM17669T3);
        this.currentFragment = fragmentM17669T3;
        if (!fragmentM17669T3.m9562Y2()) {
            abstractC2075o0M9794r.m10018c(f14255L0, fragmentM17669T3, String.valueOf(id2));
        }
        BottomNavigationView bottomNavigationView = this.navigation;
        if (bottomNavigationView != null && (viewFindViewById = bottomNavigationView.findViewById(id2)) != null && (viewFindViewById2 = viewFindViewById.findViewById(C4145R.c.f14126e)) != null) {
            viewFindViewById2.refreshDrawableState();
        }
        abstractC2075o0M9794r.mo9927v(fragmentM17669T3).mo9920i();
        try {
            m9661l1().m9778l0();
        } catch (Exception e11) {
            Log.e(this.f24422L, "executePendingTransactions failed", e11);
        }
    }

    /* renamed from: i5 */
    public final void m17692i5() {
        C19823c.f58553a.m64038e(new AppUpdateOnBoardingStepOldNav(this), new NotificationPermissionStepOldNav(this), new ConfirmGeoOnBoardingStepOldNav(this, new C3410b(), new C17534b(C7940a.f24493a)));
    }

    /* renamed from: j4 */
    public final boolean m17693j4(Intent intent) {
        C21477p c21477pM17662P3;
        BottomNavigationView bottomNavigationView;
        AbstractC19845a abstractC19845aM64078a = AbstractC19845a.f58583c.m64078a(intent);
        if (abstractC19845aM64078a == null || (c21477pM17662P3 = m17662P3()) == null) {
            return false;
        }
        this.deeplinkBeingProcessed = abstractC19845aM64078a.m64072a();
        Fragment fragmentM28770a = null;
        if (abstractC19845aM64078a instanceof AbstractC19845a.b) {
            BottomNavigationView bottomNavigationView2 = this.navigation;
            if ((bottomNavigationView2 == null || bottomNavigationView2.getSelectedItemId() != C4145R.c.f14132k) && (bottomNavigationView = this.navigation) != null) {
                bottomNavigationView.setSelectedItemId(C4145R.c.f14132k);
            }
            C21477p c21477pM17662P32 = m17662P3();
            if (c21477pM17662P32 != null) {
                c21477pM17662P32.m68917f5();
            }
        } else if (abstractC19845aM64078a instanceof AbstractC19845a.e) {
            C21477p c21477pM17662P33 = m17662P3();
            Fragment fragmentM68916e5 = c21477pM17662P33 != null ? c21477pM17662P33.m68916e5() : null;
            AbstractC4774e abstractC4774e = fragmentM68916e5 instanceof AbstractC4774e ? (AbstractC4774e) fragmentM68916e5 : null;
            if (Intrinsics.areEqual(abstractC4774e != null ? abstractC4774e.getPage() : null, "Home")) {
                abstractC4774e.getAnalytics().m19961L(AbstractC15138b.m52869a(((AbstractC19845a.e) abstractC19845aM64078a).m64080d()));
            }
            fragmentM28770a = C3665a.m15871d(C3665a.f12522a, ((AbstractC19845a.e) abstractC19845aM64078a).m64080d(), null, 2, null);
        } else if (abstractC19845aM64078a instanceof AbstractC19845a.f) {
            fragmentM28770a = C15183b.f44876a.m52979c(this, ((AbstractC19845a.f) abstractC19845aM64078a).m64082d());
        } else if (abstractC19845aM64078a instanceof AbstractC19845a.c) {
            fragmentM28770a = C15182a.f44875a.m52974c(this, ((AbstractC19845a.c) abstractC19845aM64078a).m64077d());
        } else if (abstractC19845aM64078a instanceof AbstractC19845a.g) {
            fragmentM28770a = C23338a.f69485a.m73861d(((AbstractC19845a.g) abstractC19845aM64078a).m64084d());
        } else {
            if (!(abstractC19845aM64078a instanceof AbstractC19845a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            fragmentM28770a = AerInAppBrowserFragment.INSTANCE.m28770a(((AbstractC19845a.a) abstractC19845aM64078a).m64075d());
        }
        if (fragmentM28770a == null) {
            return true;
        }
        m17676W4(fragmentM28770a);
        c21477pM17662P3.m68927y5(fragmentM28770a);
        C21806a c21806a = this.navigationAnimationController;
        if (c21806a == null) {
            return true;
        }
        c21806a.m69715e(c21477pM17662P3);
        return true;
    }

    /* renamed from: k4 */
    public final void m17694k4(Uri uri) {
        String strM69958b = C21905a.f65231a.m69958b(uri);
        if (strM69958b == null) {
            return;
        }
        Bundle bundleM7068b = AbstractC1586d.m7068b(TuplesKt.m57998to("keywords", strM69958b));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("http://m.aliexpress.com/app/aer-search.htm");
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery != null) {
            sb2.append(WVUtils.URL_DATA_CHAR);
            sb2.append(encodedQuery);
        }
        Nav.m30740h(this).m30755I(bundleM7068b).m30750D(sb2.toString());
    }

    /* renamed from: k5 */
    public final void m17695k5() {
        HashMap map = new HashMap(8);
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        String strM17661O3 = m17661O3();
        AbstractC8190i.m30867e(this.f24421K, "Cpu Type: " + strM17661O3, new Object[0]);
        TrackUtil.onCommitEvent(strM17661O3, map);
    }

    /* renamed from: l4 */
    public final boolean m17696l4(Uri uri) {
        return Nav.m30740h(this).m30761e().m30750D(uri.toString());
    }

    /* renamed from: l5 */
    public final void m17697l5(int index, String controlName, Map kvMap) {
        Fragment fragment;
        Fragment fragmentM68916e5;
        Fragment fragment2 = null;
        TrackUtil.onUserClick(null, null, controlName + "Tab_Click", kvMap);
        C21477p c21477pM17662P3 = m17662P3();
        if (c21477pM17662P3 == null || (fragmentM68916e5 = c21477pM17662P3.m68916e5()) == null) {
            Fragment fragment3 = this.currentFragment;
            if (fragment3 != null) {
                if (fragment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                } else {
                    fragment2 = fragment3;
                }
            }
            fragment = fragment2;
        } else {
            fragment = fragmentM68916e5;
        }
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new RealMainActivity$trackTabClick$1(fragment, kvMap, index, this, null), 3, null);
    }

    /* renamed from: m3 */
    public final void m17698m3(View badge) {
        badge.measure(0, 0);
        ViewGroup.LayoutParams layoutParams = badge.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(C4145R.b.f14121a) + (badge.getMeasuredWidth() / 2));
        badge.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: m4 */
    public final boolean m17699m4(Intent intent) {
        AbstractC14470b abstractC14470bM50944a = AbstractC14470b.f42816c.m50944a(intent);
        if (abstractC14470bM50944a == null) {
            return false;
        }
        this.deeplinkBeingProcessed = abstractC14470bM50944a.m50941a();
        if (!(abstractC14470bM50944a instanceof AbstractC14470b.b)) {
            return false;
        }
        Uri uri = Uri.parse(abstractC14470bM50944a.m50941a());
        C14469a c14469a = C14469a.f42815a;
        Intrinsics.checkNotNull(uri);
        c14469a.m50937b(intent, this, uri);
        return true;
    }

    /* renamed from: m5 */
    public final void m17700m5(String arg) {
        TrackUtil.onUserClick(getPage(), arg + "_tab_Click");
    }

    /* renamed from: n4 */
    public final void m17701n4(Intent intent) {
        Uri data;
        String string;
        if (intent == null || (data = intent.getData()) == null || (string = data.toString()) == null || !StringsKt.contains$default((CharSequence) string, (CharSequence) "recreate", false, 2, (Object) null)) {
            return;
        }
        recreate();
    }

    /* renamed from: n5 */
    public final void m17702n5(int id2, int index) {
        String str = TrackUtil.curPage;
        if (str != null) {
            String spm_b = getSPM_B();
            if (spm_b == null) {
                spm_b = "null";
            }
            if (id2 == C4145R.c.f14133l) {
                m17697l5(index, "Category", C22935e.f67902a.m72743e(str, spm_b));
                return;
            }
            if (id2 == C4145R.c.f14132k) {
                m17697l5(index, "Cart", C22935e.f67902a.m72742d(str, spm_b));
                return;
            }
            if (id2 == C4145R.c.f14138q) {
                TrackUtil.commitEvent("DidEnterMyAEPage", null);
                m17697l5(index, "Account", C22935e.f67902a.m72740b(str, spm_b));
                return;
            }
            if (id2 == C4145R.c.f14136o) {
                m17697l5(index, "Home", C22935e.f67902a.m72746h(str, spm_b));
                return;
            }
            if (id2 == C4145R.c.f14135n) {
                m17697l5(index, "Disneyland", C22935e.f67902a.m72745g(str, spm_b));
            } else if (id2 == C4145R.c.f14137p) {
                m17697l5(index, "MainVenue", C22935e.f67902a.m72747i(str, spm_b));
            } else if (id2 == C4145R.c.f14131j) {
                m17697l5(index, "BigSave", C22935e.f67902a.m72741c(str, spm_b));
            }
        }
    }

    /* renamed from: o3 */
    public final Fragment m17703o3() {
        Fragment shopcartFragment;
        Bundle bundleM17660N3 = m17660N3();
        bundleM17660N3.putBoolean("enterShopCartFromHomeTab", true);
        bundleM17660N3.putString("from", "mainTab");
        IShopcartNavigationService iShopcartNavigationService = (IShopcartNavigationService) AbstractC20694c.getServiceInstance(IShopcartNavigationService.class);
        if (iShopcartNavigationService == null || (shopcartFragment = iShopcartNavigationService.getShopcartFragment(bundleM17660N3)) == null) {
            return null;
        }
        AbstractC21520b.m69059d(shopcartFragment, "https://shoppingcart.aliexpress.ru/shopcart/shopcartDetail.htm");
        return shopcartFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* renamed from: o4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m17704o4() {
        /*
            r2 = this;
            boolean r0 = r2.isCreated
            if (r0 == 0) goto L47
            androidx.fragment.app.Fragment r0 = r2.currentFragment
            if (r0 == 0) goto L47
            s8.p r0 = r2.m17662P3()
            if (r0 == 0) goto L25
            boolean r0 = r0.m68917f5()
            r1 = 1
            if (r0 != r1) goto L25
            s8.p r0 = r2.m17662P3()
            if (r0 == 0) goto L24
            androidx.fragment.app.Fragment r0 = r0.m68916e5()
            if (r0 == 0) goto L24
            r2.m17676W4(r0)
        L24:
            return r1
        L25:
            s8.p r0 = r2.m17662P3()
            if (r0 == 0) goto L31
            androidx.fragment.app.Fragment r0 = r0.m68916e5()
            if (r0 != 0) goto L3b
        L31:
            androidx.fragment.app.Fragment r0 = r2.currentFragment
            if (r0 != 0) goto L3b
            java.lang.String r0 = "currentFragment"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L3b:
            r2.m17676W4(r0)
            boolean r1 = r0 instanceof od0.InterfaceC19638c
            if (r1 == 0) goto L47
            od0.c r0 = (od0.InterfaceC19638c) r0
            r0.mo22201Q0()
        L47:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.home.p059ui.RealMainActivity.m17704o4():boolean");
    }

    /* renamed from: o5 */
    public final void m17705o5() {
        C22273b.m70954b().mo53001a("abtest");
        C22273b.m70954b().mo53001a("dnsRefresh");
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BottomNavigationView bottomNavigationView;
        C21806a c21806a;
        Intent intent = getIntent();
        Uri data = intent != null ? intent.getData() : null;
        C21477p c21477pM17662P3 = m17662P3();
        if (c21477pM17662P3 != null && c21477pM17662P3.m68926v5()) {
            C21477p c21477pM17662P32 = m17662P3();
            if (c21477pM17662P32 == null || (c21806a = this.navigationAnimationController) == null) {
                return;
            }
            c21806a.m69715e(c21477pM17662P32);
            return;
        }
        INavigationService iNavigationService = (INavigationService) AbstractC20694c.getServiceInstance(INavigationService.class);
        if (iNavigationService != null && !iNavigationService.needStayInAeFromTraffic(data)) {
            super.onBackPressed();
            return;
        }
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new NeedStayInAeFromTrafficException(String.valueOf(data)), null, 2, null);
        if (this.currentSelectItemId == C4145R.c.f14136o) {
            super.onBackPressed();
            return;
        }
        if (this.preSelectItemId <= 0 || ((bottomNavigationView = this.navigation) != null && bottomNavigationView.getSelectedItemId() == this.currentSelectItemId)) {
            BottomNavigationView bottomNavigationView2 = this.navigation;
            if (bottomNavigationView2 != null) {
                bottomNavigationView2.setSelectedItemId(C4145R.c.f14136o);
                return;
            }
            return;
        }
        BottomNavigationView bottomNavigationView3 = this.navigation;
        if (bottomNavigationView3 != null) {
            bottomNavigationView3.setSelectedItemId(this.preSelectItemId);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Exception {
        setExitSharedElementCallback(m17666R3());
        super.onCreate(savedInstanceState);
        m17637u3(savedInstanceState);
        f14257N0 = true;
        m17659M3().m72737g();
        if (C5291c.m21534q().m21498c()) {
            C22934d.m72733d(m17659M3(), new Function0() { // from class: com.alibaba.aliexpresshd.home.ui.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RealMainActivity.m17605R4();
                }
            }, null, 0L, 4, null);
        } else {
            C14503a.f42880a.m51048c();
        }
        if (f14258O0) {
            Intent intent = getIntent();
            Intrinsics.areEqual("android.intent.action.MAIN", intent != null ? intent.getAction() : null);
        }
        setContentView(C4145R.d.f14142a);
        m17720u4(savedInstanceState);
        ITrafficService iTrafficService = (ITrafficService) AbstractC20694c.getServiceInstance(ITrafficService.class);
        if (iTrafficService != null) {
            iTrafficService.deepLinkControllerInit(this);
        }
        m17681Z4();
        if (f14258O0) {
            m17713r4();
        } else {
            m17722v3();
        }
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.getAction() != null) {
            m17621d4(intent2);
        }
        m17695k5();
        m17718t4();
        m17714r5();
        if (savedInstanceState == null) {
            m17692i5();
        }
        m17678X4();
        this.isCreated = true;
        m17716s4();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f14257N0 = false;
        m17659M3().m72738h();
        BottomNavigationConfigurator bottomNavigationConfigurator = this.bottomNavigationConfigurator;
        if (bottomNavigationConfigurator != null) {
            bottomNavigationConfigurator.m17565q();
        }
        this.bottomNavigationConfigurator = null;
        this.profileItemManager = null;
        EventCenter.m30729a().m30737i(this);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean event) {
        super.onEventHandler(event);
        String eventName = event != null ? event.getEventName() : null;
        if (Intrinsics.areEqual(eventName, "BOTTOM_NAVIGATION_PRE_INIT_EVENT")) {
            ProfileItemManager profileItemManager = this.profileItemManager;
            if (profileItemManager != null) {
                profileItemManager.m17581o(false);
            }
            Iterator it = this.badgeMap.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC19675b.m62813a((View) ((Map.Entry) it.next()).getValue());
            }
            this.badgeMap.clear();
            return;
        }
        if (Intrinsics.areEqual(eventName, "BOTTOM_NAVIGATION_INIT_EVENT")) {
            ProfileItemManager profileItemManager2 = this.profileItemManager;
            if (profileItemManager2 != null) {
                profileItemManager2.m17581o(true);
            }
            m17708p5((Integer) m17673V3().m17734U().mo3271f());
            return;
        }
        if (Intrinsics.areEqual(eventName, "ChangeShoppingCartCount")) {
            m17665Q4(event);
        } else if (Intrinsics.areEqual(eventName, AbstractC14807a.f43793a)) {
            m17663P4(event);
        } else if (Intrinsics.areEqual(eventName, "ShopCartEvent")) {
            m17670T4(event);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m17621d4(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        m17664Q3().onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        int size = this.fragments.size();
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(Integer.valueOf(this.fragments.keyAt(i11)));
        }
        super.onSaveInstanceState(outState);
        int i12 = this.currentSelectItemId;
        if (i12 > 0) {
            outState.putInt("currentSelectItemId", i12);
        }
        outState.putIntegerArrayList("array", arrayList);
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.google.analytics.action.DEEPLINK_ACTION");
        ContextCompat.m6911o(this, this.receiver, intentFilter, 4);
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        BroadcastReceiver broadcastReceiver = this.receiver;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (Exception e11) {
                AbstractC8190i.m30865c("unregister receiver", e11.toString(), new Object[0]);
            }
            this.receiver = null;
        }
    }

    /* renamed from: p3 */
    public final Fragment m17706p3() {
        return AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, m17592J4(this, null, 1, null).m20722b(), false, false, 6, null);
    }

    /* renamed from: p4 */
    public final void m17707p4(Uri uri) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Nav.m30740h(this).m30750D(new AerWebViewDeeplink.C7624a(string).m28953d(false).m28951b());
    }

    /* renamed from: p5 */
    public final void m17708p5(Integer count) {
        int i11 = C4145R.c.f14132k;
        View viewM17724x3 = this.badgeMap.get(Integer.valueOf(i11)) == null ? m17724x3(i11, C4145R.d.f14143b) : (View) this.badgeMap.get(Integer.valueOf(i11));
        if (viewM17724x3 != null) {
            viewM17724x3.setVisibility((count == null || count.intValue() == 0) ? 8 : 0);
            if (count == null || count.intValue() <= 0) {
                return;
            }
            m17685c5(viewM17724x3, count.intValue() > 99 ? "99+" : count.toString());
        }
    }

    /* renamed from: q3 */
    public final Fragment m17709q3(int id2) {
        Fragment fragmentM17712r3 = id2 == C4145R.c.f14136o ? m17712r3() : id2 == C4145R.c.f14133l ? m17706p3() : id2 == C4145R.c.f14135n ? m17717t3() : id2 == C4145R.c.f14132k ? m17703o3() : id2 == C4145R.c.f14138q ? AbstractC21925c.m70005a() : id2 == C4145R.c.f14137p ? m17715s3() : id2 == C4145R.c.f14131j ? this.bigSaveDeeplinkHandler.m26866a() : null;
        if (fragmentM17712r3 != null) {
            return fragmentM17712r3;
        }
        throw new IllegalStateException("No fragment for id: " + id2);
    }

    /* renamed from: q4 */
    public final boolean m17710q4(int index) {
        Nav.m30740h(this).m30750D("aecmd://choiceDeeplink");
        String str = TrackUtil.curPage;
        if (str == null) {
            return false;
        }
        C22935e c22935e = C22935e.f67902a;
        String spm_b = getSPM_B();
        if (spm_b == null) {
            spm_b = "null";
        }
        m17697l5(index, "Choice", c22935e.m72744f(str, spm_b));
        return false;
    }

    /* renamed from: q5 */
    public final void m17711q5(int id2) {
        C21806a c21806a;
        this.preSelectItemId = this.currentSelectItemId;
        this.currentSelectItemId = id2;
        C21477p c21477pM17662P3 = m17662P3();
        if (c21477pM17662P3 == null || (c21806a = this.navigationAnimationController) == null) {
            return;
        }
        c21806a.m69715e(c21477pM17662P3);
    }

    /* renamed from: r3 */
    public final Fragment m17712r3() {
        AbstractC4774e abstractC4774eM22208c = C5503a.f18897a.m22208c();
        AbstractC21520b.m69059d(abstractC4774eM22208c, "https://aliexpress.ru");
        return abstractC4774eM22208c;
    }

    /* renamed from: r4 */
    public final void m17713r4() {
        if (getIntent() == null || !Intrinsics.areEqual("android.intent.action.MAIN", getIntent().getAction())) {
            m29827F2();
        } else {
            m17648F3(false);
            m17643C3(false);
        }
    }

    /* renamed from: r5 */
    public final void m17714r5() {
        C19505a.m62524b("safemode", new InterfaceC19506b() { // from class: com.alibaba.aliexpresshd.home.ui.j
            @Override // nr.InterfaceC19506b
            public final void onConfigUpdate(String str, Map map) {
                RealMainActivity.m17636s5(str, map);
            }
        });
    }

    /* renamed from: s3 */
    public final Fragment m17715s3() {
        Set<String> queryParameterNames;
        AerMixerFragment.Companion companion = AerMixerFragment.INSTANCE;
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21554g().m21517b());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = this.pcpShareUrl;
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                Uri pcpShareUrl = this.pcpShareUrl;
                Intrinsics.checkNotNullExpressionValue(pcpShareUrl, "pcpShareUrl");
                Intrinsics.checkNotNull(str);
                String strM17176b = AbstractC4088g.m17176b(pcpShareUrl, str);
                if (strM17176b != null) {
                    linkedHashMap.put(str, strM17176b);
                }
            }
        }
        builder.m20734o(JSON.toJSONString(new HashMap(linkedHashMap)));
        Uri uri2 = this.pcpShareUrl;
        String string = uri2 != null ? uri2.toString() : null;
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("shareURL", string);
        builder.m20733n(linkedHashMap);
        return AerMixerFragment.Companion.m20700b(companion, builder.m20722b(), false, false, 6, null);
    }

    /* renamed from: s4 */
    public final void m17716s4() {
        BottomNavigationView bottomNavigationView;
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(C4145R.c.f14129h);
        if (!C5291c.m21520c().m21498c() || constraintLayout == null || (bottomNavigationView = this.navigation) == null) {
            return;
        }
        Intrinsics.checkNotNull(bottomNavigationView);
        this.navigationAnimationController = new C21806a(this, bottomNavigationView, constraintLayout);
    }

    /* renamed from: t3 */
    public final Fragment m17717t3() {
        AerMixerFragment.Companion companion = AerMixerFragment.INSTANCE;
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21551d().m21517b());
        builder.m20727h(new MixerArgs.Builder.C4989a("Disneyland", true));
        builder.m20732m("https://aliexpress.ru/sales");
        return AerMixerFragment.Companion.m20700b(companion, builder.m20722b(), false, false, 6, null);
    }

    /* renamed from: t4 */
    public final void m17718t4() {
        this.receiver = new BroadcastReceiver() { // from class: com.alibaba.aliexpresshd.home.ui.RealMainActivity$initFirebaseDeferredDeeplink$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                AbstractC8190i.m30863a("Firebase deferred deeplink", "broadcast onreceive", new Object[0]);
                this.f14284a.m17654J3(context);
            }
        };
        this.preferences = AbstractC8160a.m30717b().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0);
    }

    /* renamed from: t5 */
    public final void m17719t5() {
        AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
        if (aerShopcartService != null) {
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new RealMainActivity$updateShopcartCount$1$1(aerShopcartService, null), 3, null);
        }
    }

    /* renamed from: u4 */
    public final void m17720u4(Bundle savedInstanceState) throws Exception {
        m17688e5();
        m17652I3();
        m17690g5();
        BottomNavigationView bottomNavigationView = this.navigation;
        if (bottomNavigationView != null) {
            bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.InterfaceC10813c() { // from class: com.alibaba.aliexpresshd.home.ui.k
                @Override // com.google.android.material.navigation.NavigationBarView.InterfaceC10973c
                /* renamed from: a */
                public final boolean mo17742a(MenuItem menuItem) {
                    return RealMainActivity.m17638v4(this.f14298a, menuItem);
                }
            });
        }
        int iM17671U3 = m17671U3(savedInstanceState);
        PayloadList.Payload payload = m17673V3().m17733T().payload;
        if (payload != null && payload.tabs != null) {
            BottomNavigationView bottomNavigationView2 = this.navigation;
            if (bottomNavigationView2 != null) {
                bottomNavigationView2.setSelectedItemId(iM17671U3);
            }
            this.currentSelectItemId = iM17671U3;
        }
        m17673V3().m17735V().m10277i(this, new C4192d(new Function1() { // from class: com.alibaba.aliexpresshd.home.ui.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RealMainActivity.m17639w4(this.f14299a, (Boolean) obj);
            }
        }));
        m17673V3().m17734U().m10277i(this, new C4192d(new Function1() { // from class: com.alibaba.aliexpresshd.home.ui.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RealMainActivity.m17640x4(this.f14300a, (Integer) obj);
            }
        }));
        if (C17759a.m57870w0()) {
            BottomNavigationView bottomNavigationView3 = this.navigation;
            if (bottomNavigationView3 != null) {
                this.profileItemManager = new ProfileItemManager(bottomNavigationView3);
            }
            ProfileItemManager profileItemManager = this.profileItemManager;
            if (profileItemManager != null) {
                profileItemManager.m17581o(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: u5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m17721u5(androidx.fragment.app.Fragment r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.alibaba.aliexpresshd.home.p059ui.RealMainActivity$waitCurrentAerPage$1
            if (r0 == 0) goto L13
            r0 = r9
            com.alibaba.aliexpresshd.home.ui.RealMainActivity$waitCurrentAerPage$1 r0 = (com.alibaba.aliexpresshd.home.p059ui.RealMainActivity$waitCurrentAerPage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.alibaba.aliexpresshd.home.ui.RealMainActivity$waitCurrentAerPage$1 r0 = new com.alibaba.aliexpresshd.home.ui.RealMainActivity$waitCurrentAerPage$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4b
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.time.Duration$Companion r9 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.MINUTES
            long r5 = kotlin.time.DurationKt.toDuration(r4, r9)
            com.alibaba.aliexpresshd.home.ui.RealMainActivity$waitCurrentAerPage$2 r9 = new com.alibaba.aliexpresshd.home.ui.RealMainActivity$waitCurrentAerPage$2
            r9.<init>(r8, r3)
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.m58311f(r5, r9, r0)
            if (r9 != r1) goto L4b
            return r1
        L4b:
            pe.d r9 = (pe.C20167d) r9
            if (r9 == 0) goto L54
            java.util.Map r8 = r9.m75830unboximpl()
            return r8
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.home.p059ui.RealMainActivity.m17721u5(androidx.fragment.app.Fragment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: v3 */
    public final void m17722v3() {
        m17648F3(true);
        m17643C3(true);
        m17728z3();
        m17686d5();
    }

    /* renamed from: w3 */
    public final boolean m17723w3(Intent intent, String... keywords) {
        Uri data;
        String string;
        for (String str : keywords) {
            if (intent != null && (data = intent.getData()) != null && (string = data.toString()) != null && StringsKt.contains$default((CharSequence) string, (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x3 */
    public final View m17724x3(int itemId, int resId) {
        BottomNavigationView bottomNavigationView = this.navigation;
        BottomNavigationItemView bottomNavigationItemView = bottomNavigationView != null ? (BottomNavigationItemView) bottomNavigationView.findViewById(itemId) : null;
        View viewInflate = getLayoutInflater().inflate(resId, (ViewGroup) this.navigation, false);
        if (bottomNavigationItemView != null) {
            bottomNavigationItemView.addView(viewInflate);
        }
        viewInflate.setVisibility(8);
        this.badgeMap.put(Integer.valueOf(itemId), viewInflate);
        return viewInflate;
    }

    /* renamed from: y3 */
    public final InterfaceC4083b m17725y3() {
        InterfaceC2770e interfaceC2770eM68916e5;
        C21477p c21477pM17662P3 = m17662P3();
        if (c21477pM17662P3 == null || (interfaceC2770eM68916e5 = c21477pM17662P3.m68916e5()) == null) {
            interfaceC2770eM68916e5 = this.currentFragment;
            if (interfaceC2770eM68916e5 == null) {
                interfaceC2770eM68916e5 = null;
            } else if (interfaceC2770eM68916e5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                interfaceC2770eM68916e5 = null;
            }
        }
        InterfaceC4083b interfaceC4083b = interfaceC2770eM68916e5 instanceof InterfaceC4083b ? (InterfaceC4083b) interfaceC2770eM68916e5 : null;
        if (interfaceC4083b != null && interfaceC4083b.needTrack()) {
            return interfaceC4083b;
        }
        return null;
    }

    /* renamed from: y4 */
    public final boolean m17726y4(Uri... uris) {
        for (Uri uri : uris) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (Intrinsics.areEqual(CollectionsKt.firstOrNull((List) pathSegments), "bigsave")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: z3 */
    public final void m17728z3() {
        final MessageQueue.IdleHandler idleHandler = new MessageQueue.IdleHandler() { // from class: com.alibaba.aliexpresshd.home.ui.g
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return RealMainActivity.m17585A3(this.f14295a);
            }
        };
        this.handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.h
            @Override // java.lang.Runnable
            public final void run() {
                RealMainActivity.m17586B3(idleHandler);
            }
        }, DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
    }

    /* renamed from: z4 */
    public final boolean m17729z4(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String str = (String) CollectionsKt.firstOrNull((List) pathSegments);
        return Intrinsics.areEqual(str, "category") || Intrinsics.areEqual(str, "category.html");
    }
}
