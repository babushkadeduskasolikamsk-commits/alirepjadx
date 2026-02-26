package p564rr;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.webkit.JsPromptResult;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.felin.core.popup.IcsListPopupWindow;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.inject.ugc.IUgcUrlMatcher;
import com.aliexpress.framework.module.adapter.InterfaceC7944a;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.messaging.Constants;
import com.p125uc.webview.export.WebView;
import java.util.HashMap;
import p317j0.InterfaceC17370c;
import p546r7.AbstractC20679a;
import p563rq.AbstractC20856a;
import p563rq.AbstractC20857b;
import p563rq.AbstractC20858c;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20861f;
import p605s9.C21480b;
import p625tp.AbstractC21913a;
import p702w9.C22713b;
import pr.AbstractC20282b;

/* renamed from: rr.c */
/* loaded from: classes.dex */
public abstract class AbstractC20866c {

    /* renamed from: rr.c$a */
    /* loaded from: classes4.dex */
    public class a implements InterfaceC7944a.a {

        /* renamed from: a */
        public final /* synthetic */ IcsListPopupWindow f61805a;

        public a(IcsListPopupWindow icsListPopupWindow) {
            this.f61805a = icsListPopupWindow;
        }

        @Override // com.aliexpress.framework.module.adapter.InterfaceC7944a.a
        /* renamed from: a */
        public void mo29944a() {
            this.f61805a.m18209i();
        }
    }

    /* renamed from: rr.c$b */
    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f61806a;

        /* renamed from: b */
        public final /* synthetic */ boolean f61807b;

        public b(Context context, boolean z11) {
            this.f61806a = context;
            this.f61807b = z11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC8182a.m30821D(this.f61806a);
            dialogInterface.dismiss();
            if (this.f61807b) {
                Context context = this.f61806a;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f61806a).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: rr.c$c */
    /* loaded from: classes4.dex */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f61808a;

        /* renamed from: b */
        public final /* synthetic */ Context f61809b;

        public c(boolean z11, Context context) {
            this.f61808a = z11;
            this.f61809b = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            if (this.f61808a) {
                Context context = this.f61809b;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    ((Activity) this.f61809b).overridePendingTransition(0, 0);
                }
            }
        }
    }

    /* renamed from: rr.c$d */
    /* loaded from: classes4.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f61810a;

        /* renamed from: b */
        public final /* synthetic */ Window f61811b;

        /* renamed from: c */
        public final /* synthetic */ Toolbar f61812c;

        /* renamed from: d */
        public final /* synthetic */ TabLayout f61813d;

        public d(Activity activity, Window window, Toolbar toolbar, TabLayout tabLayout) {
            this.f61810a = activity;
            this.f61811b = window;
            this.f61812c = toolbar;
            this.f61813d = tabLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            View viewFindViewById = this.f61810a.findViewById(AbstractC20859d.f61746b);
            if (viewFindViewById instanceof DrawerLayout) {
                ((DrawerLayout) viewFindViewById).setStatusBarBackgroundColor(C22713b.m72315a(iIntValue));
            } else {
                this.f61811b.setStatusBarColor(C22713b.m72315a(iIntValue));
            }
            Toolbar toolbar = this.f61812c;
            if (toolbar != null) {
                toolbar.setBackgroundColor(iIntValue);
            }
            TabLayout tabLayout = this.f61813d;
            if (tabLayout != null) {
                tabLayout.setBackgroundColor(iIntValue);
            }
        }
    }

    /* renamed from: a */
    public static void m66744a(Activity activity, int i11, int i12, TabLayout tabLayout) {
        Drawable background;
        if ((activity instanceof AEBasicActivity) || i11 != 0) {
            int iM6900d = ContextCompat.m6900d(activity, AbstractC20857b.f61731f);
            Window window = activity.getWindow();
            Toolbar toolbarM29835t2 = ((AEBasicActivity) activity).m29835t2();
            if (toolbarM29835t2 != null && (background = toolbarM29835t2.getBackground()) != null && (background instanceof ColorDrawable)) {
                iM6900d = ((ColorDrawable) background).getColor();
            }
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(iM6900d), Integer.valueOf(i11));
            valueAnimatorOfObject.addUpdateListener(new d(activity, window, toolbarM29835t2, tabLayout));
            valueAnimatorOfObject.setDuration(i12);
            valueAnimatorOfObject.start();
        }
    }

    /* renamed from: b */
    public static InterfaceC17370c m66745b(WebView webView) {
        if (webView == null || !(webView instanceof WVUCWebView)) {
            return null;
        }
        return (WVUCWebView) webView;
    }

    /* renamed from: c */
    public static InterfaceC17370c m66746c(android.webkit.WebView webView) {
        if (webView == null || !(webView instanceof WVWebView)) {
            return null;
        }
        return (WVWebView) webView;
    }

    /* renamed from: d */
    public static String m66747d(Activity activity, String str, String str2) {
        return str != null ? (str.startsWith("http://") || str.startsWith("https://")) ? "webview" : str2.equals("update") ? "update" : "" : "";
    }

    /* renamed from: e */
    public static String m66748e(Activity activity, String str) {
        return (str == null || !m66751h(str)) ? (str == null || !AbstractC20282b.m64897f(str)) ? (str == null || !str.startsWith("http://api.m.aliexpress.com")) ? "other" : "action" : "aliexpressUrl" : "native";
    }

    /* renamed from: f */
    public static void m66749f(Context context, IcsListPopupWindow icsListPopupWindow, InterfaceC7944a interfaceC7944a) {
        if (icsListPopupWindow == null || interfaceC7944a == null || context == null) {
            return;
        }
        icsListPopupWindow.m18221u(true);
        icsListPopupWindow.m18219s(ContextCompat.m6903g(context, AbstractC20858c.f61734b));
        icsListPopupWindow.m18220t((int) TypedValue.applyDimension(1, 180.0f, Resources.getSystem().getDisplayMetrics()));
        interfaceC7944a.mo29942a(new a(icsListPopupWindow));
    }

    /* renamed from: g */
    public static boolean m66750g(String str) {
        IUgcUrlMatcher iUgcUrlMatcher = (IUgcUrlMatcher) C21480b.m68931a().m68932b(IUgcUrlMatcher.class);
        if (iUgcUrlMatcher != null) {
            return iUgcUrlMatcher.isMatchUgcCommand(str);
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m66751h(String str) {
        return str.startsWith("aliexpress://") || str.startsWith("aecmd://") || str.startsWith("mini://") || m66750g(str);
    }

    /* renamed from: i */
    public static boolean m66752i(InterfaceC17370c interfaceC17370c, String str, String str2, String str3, JsPromptResult jsPromptResult, Activity activity) {
        if (str3 != null && str3.equals("hw_aecmd:")) {
            m66754k(interfaceC17370c, str2, null, activity);
            jsPromptResult.confirm("");
            return true;
        }
        if (str3 != null && str3.equals("hw_native:")) {
            jsPromptResult.confirm("");
            interfaceC17370c.loadUrl(str);
            return true;
        }
        try {
            if (!TextUtils.isEmpty(str2) && str2.contains("WVPopLayer")) {
                HashMap map = new HashMap();
                if (str.contains(WVUtils.URL_DATA_CHAR)) {
                    map.put("srcUrl", str.substring(0, str.indexOf(WVUtils.URL_DATA_CHAR)));
                } else {
                    map.put("srcUrl", str);
                }
                map.put("targetUrl", str);
                map.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                if (str2.contains(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)) {
                    TrackUtil.onCommitEvent("EVENT_POPLAYER_POP", map);
                } else if (str2.contains("close")) {
                    TrackUtil.onCommitEvent("EVENT_POPLAYER_CLOSE", map);
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("UiUtils", e11, new Object[0]);
        }
        return false;
    }

    /* renamed from: j */
    public static void m66753j(Activity activity, IcsListPopupWindow icsListPopupWindow, int i11) {
        View viewFindViewById;
        if (activity == null || icsListPopupWindow == null || activity.isFinishing() || (viewFindViewById = activity.findViewById(i11)) == null) {
            return;
        }
        icsListPopupWindow.m18217q(viewFindViewById);
        icsListPopupWindow.m18222v(0 - viewFindViewById.getHeight());
        icsListPopupWindow.m18223w();
        icsListPopupWindow.m18210j().setLayoutAnimation(new LayoutAnimationController(AnimationUtils.loadAnimation(activity, AbstractC20856a.f61725l), 0.3f));
        icsListPopupWindow.m18210j().setVerticalScrollBarEnabled(false);
    }

    /* renamed from: k */
    public static boolean m66754k(InterfaceC17370c interfaceC17370c, String str, Fragment fragment, Activity activity) {
        try {
            Nav.m30740h(activity).m30757K(interfaceC17370c).m30750D(str.replace(AbstractC21913a.f65243c, "").replace(AbstractC21913a.f65244d, ""));
            return true;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return false;
        }
    }

    /* renamed from: l */
    public static boolean m66755l(InterfaceC17370c interfaceC17370c, String str, Fragment fragment, Activity activity, boolean z11) {
        try {
            String strReplace = str.replace(AbstractC21913a.f65243c, "").replace(AbstractC21913a.f65244d, "");
            if (z11) {
                Nav.m30740h(activity).m30773x().m30757K(interfaceC17370c).m30750D(strReplace);
                return true;
            }
            Nav.m30740h(activity).m30757K(interfaceC17370c).m30750D(strReplace);
            return true;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return false;
        }
    }

    /* renamed from: m */
    public static void m66756m(Context context, boolean z11) {
        try {
            new DialogInterfaceC0516c.a(context).m1533s(AbstractC20861f.f61783u).m1523i(AbstractC20861f.f61780r).m1518d(false).m1525k(AbstractC20861f.f61779q, new c(z11, context)).m1530p(AbstractC20861f.f61777o, new b(context, z11)).m1536v();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Permissioin", e11, new Object[0]);
        }
    }
}
