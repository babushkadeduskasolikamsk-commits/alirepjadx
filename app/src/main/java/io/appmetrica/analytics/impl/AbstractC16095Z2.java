package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.p305io.Base64Utils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import io.appmetrica.analytics.profile.UserProfileUpdate;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Z2 */
/* loaded from: classes6.dex */
public abstract class AbstractC16095Z2 implements InterfaceC16678wa {

    /* renamed from: m */
    public static final HashSet f47163m = new HashSet(Arrays.asList(1, 13));

    /* renamed from: n */
    public static final C16047X2 f47164n = new C16047X2();

    /* renamed from: a */
    protected final Context f47165a;

    /* renamed from: b */
    protected final C16285gh f47166b;

    /* renamed from: c */
    @NonNull
    protected final C16408lf f47167c;

    /* renamed from: d */
    @NonNull
    protected final C15900Qm f47168d;

    /* renamed from: e */
    @NonNull
    protected final C16209dg f47169e;

    /* renamed from: f */
    @NonNull
    protected final C16674w6 f47170f;

    /* renamed from: g */
    public final C16143b0 f47171g;

    /* renamed from: h */
    protected final C15990Uh f47172h;

    /* renamed from: i */
    public C16204db f47173i;

    /* renamed from: j */
    public final InterfaceC16059Xe f47174j;

    /* renamed from: k */
    public final C15644G9 f47175k;

    /* renamed from: l */
    public final C16232ee f47176l;

    public AbstractC16095Z2(Context context, C15990Uh c15990Uh, C16285gh c16285gh, C15644G9 c15644g9, C15936Sb c15936Sb, C15900Qm c15900Qm, C16209dg c16209dg, C16674w6 c16674w6, C16143b0 c16143b0, C16232ee c16232ee) {
        this.f47165a = context.getApplicationContext();
        this.f47172h = c15990Uh;
        this.f47166b = c16285gh;
        this.f47175k = c15644g9;
        this.f47168d = c15900Qm;
        this.f47169e = c16209dg;
        this.f47170f = c16674w6;
        this.f47171g = c16143b0;
        this.f47176l = c16232ee;
        C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(c16285gh.m54912b().getApiKey());
        this.f47167c = c16408lfM54012a;
        c16285gh.m54885a(new C15505Ak(c16408lfM54012a, "Crash Environment"));
        if (AbstractC16721y3.m55577a(c16285gh.m54912b().isLogEnabled())) {
            c16408lfM54012a.m54086a(true);
        }
        this.f47174j = c15936Sb;
    }

    /* renamed from: a */
    public void mo53670a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            C15493A8 c15493a8 = this.f47166b.f47763c;
            c15493a8.f45874b.m53648b(c15493a8.f45873a, str, str2);
        } else if (this.f47167c.f46585b) {
            this.f47167c.m54081a(5, "Invalid Error Environment (key,value) pair: (%s,%s).", str, str2);
        }
    }

    /* renamed from: b */
    public final void m54501b(Map<String, String> map) {
        if (AbstractC16391kn.m55075a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            mo53670a(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: c */
    public final void m54502c(String str) {
        if (this.f47166b.mo54370f()) {
            return;
        }
        this.f47172h.f46939d.m54946c();
        C16204db c16204db = this.f47173i;
        c16204db.f47528a.removeCallbacks(c16204db.f47530c, c16204db.f47529b.f47166b.f47799b.getApiKey());
        this.f47166b.f47765e = true;
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4("", str, 3, 0, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        C15990Uh c15990Uh = this.f47172h;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54323a(new C16061Xg(C16347j4.m54977n(), false, 1, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
    }

    /* renamed from: d */
    public final void m54504d(String str) {
        this.f47172h.f46939d.m54945b();
        C16204db c16204db = this.f47173i;
        C16204db.m54707a(c16204db.f47528a, c16204db.f47529b, c16204db.f47530c);
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4("", str, 6400, 0, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        this.f47166b.f47765e = false;
    }

    @Override // io.appmetrica.analytics.IReporter
    @NonNull
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    /* renamed from: i */
    public String mo54446i() {
        return "[BaseReporter]";
    }

    /* renamed from: j */
    public final void m54505j() {
        C15796Me c15796Me;
        C15990Uh c15990Uh = this.f47172h;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        C15892Qe c15892Qe = c16285gh.f47764d;
        String str = c16285gh.f47766f;
        C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(c16285gh.f47799b.getApiKey());
        Set set = AbstractC16577s9.f48544a;
        JSONObject jSONObject = new JSONObject();
        if (c15892Qe != null && (c15796Me = c15892Qe.f46741a) != null) {
            try {
                jSONObject.put("preloadInfo", c15796Me.m54017c());
            } catch (Throwable unused) {
            }
        }
        String string = jSONObject.toString();
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(string, "", 6144, 0, c16408lfM54012a);
        c16347j4.mo54271c(str);
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Pause session");
        }
        m54502c(null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            if (this.f47167c.f46585b) {
                this.f47167c.m54081a(5, "Invalid App Environment (key,value) pair: (%s,%s).", str, str2);
            }
        } else {
            C15990Uh c15990Uh = this.f47172h;
            C16285gh c16285gh = this.f47166b;
            c15990Uh.getClass();
            c15990Uh.m54323a(new C16061Xg(C16347j4.m54976b(str, str2), false, 1, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        C15990Uh c15990Uh = this.f47172h;
        C15534C c15534c = new C15534C(adRevenue, this.f47167c);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54323a(new C16061Xg(C16347j4.m54974a(AbstractC15793Mb.m54012a(c16285gh.f47799b.getApiKey()), c15534c), false, 1, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "AdRevenue Received: AdRevenue{adRevenue=" + adRevenue.adRevenue + ", currency='" + WrapUtils.wrapToTag(adRevenue.currency.getCurrencyCode()) + "', adType=" + WrapUtils.wrapToTag(adRevenue.adType) + ", adNetwork='" + WrapUtils.wrapToTag(adRevenue.adNetwork) + "', adUnitId='" + WrapUtils.wrapToTag(adRevenue.adUnitId) + "', adUnitName='" + WrapUtils.wrapToTag(adRevenue.adUnitName) + "', adPlacementId='" + WrapUtils.wrapToTag(adRevenue.adPlacementId) + "', adPlacementName='" + WrapUtils.wrapToTag(adRevenue.adPlacementName) + "', precision='" + WrapUtils.wrapToTag(adRevenue.precision) + "', payload=" + AbstractC16055Xa.m54437b(adRevenue.payload) + '}');
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "E-commerce event received: " + eCommerceEvent.getPublicDescription());
        }
        C15990Uh c15990Uh = this.f47172h;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        for (C16135ai c16135ai : eCommerceEvent.toProto()) {
            C16347j4 c16347j4 = new C16347j4(AbstractC15793Mb.m54012a(c16285gh.f47799b.getApiKey()));
            EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
            c16347j4.f46870d = 41000;
            c16347j4.f46868b = c16347j4.m54984e(Base64Utils.compressBase64(MessageNano.toByteArray((MessageNano) c16135ai.f47327a)));
            c16347j4.f46873g = c16135ai.f47328b.getBytesTruncated();
            c15990Uh.m54323a(new C16061Xg(c16347j4, false, 1, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable Throwable th2) {
        C16184cg c16184cg = new C16184cg(str, m54498a(th2));
        C15990Uh c15990Uh = this.f47172h;
        byte[] byteArray = MessageNano.toByteArray(this.f47169e.fromModel(c16184cg));
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(byteArray, str, 5892, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "Error received: %s", WrapUtils.wrapToTag(str));
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str) {
        if (this.f47167c.f46585b && this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Event received: " + WrapUtils.wrapToTag(str));
        }
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4("", str, 1, 0, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(@NonNull Revenue revenue) {
        C16386ki c16386ki = AbstractC16071Y2.f47124a;
        c16386ki.getClass();
        C16516pn c16516pnMo53754a = c16386ki.mo53754a(revenue);
        if (!c16516pnMo53754a.f48365a) {
            if (this.f47167c.f46585b) {
                this.f47167c.m54080a(5, "Passed revenue is not valid. Reason: " + c16516pnMo53754a.f48366b);
                return;
            }
            return;
        }
        C15990Uh c15990Uh = this.f47172h;
        C16411li c16411li = new C16411li(revenue, this.f47167c);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54323a(new C16061Xg(C16347j4.m54975a(AbstractC15793Mb.m54012a(c16285gh.f47799b.getApiKey()), c16411li), false, 1, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Revenue received for productID: " + WrapUtils.wrapToTag(revenue.productID) + " of quantity: " + WrapUtils.wrapToTag(revenue.quantity) + " with price (in micros): " + revenue.priceMicros + " " + revenue.currency);
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(@NonNull Throwable th2) {
        C15876Pm c15876PmM54240a = AbstractC15947Sm.m54240a(th2, new C16020W(null, null, ((C15936Sb) this.f47174j).m54231c()), null, (String) this.f47175k.f46148a.m54540a(), (Boolean) this.f47175k.f46149b.m54540a());
        C15990Uh c15990Uh = this.f47172h;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.f46939d.m54945b();
        c15990Uh.m54323a(c15990Uh.f46937b.m54205a(c15876PmM54240a, c16285gh));
        m54500b(c15876PmM54240a);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(@NonNull UserProfile userProfile) {
        C16191cn c16191cn = new C16191cn(C16191cn.f47494c);
        Iterator<UserProfileUpdate<? extends InterfaceC16216dn>> it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            InterfaceC16216dn userProfileUpdatePatcher = it.next().getUserProfileUpdatePatcher();
            ((AbstractC16206dd) userProfileUpdatePatcher).f47536e = this.f47167c;
            userProfileUpdatePatcher.mo53939a(c16191cn);
        }
        C16316hn c16316hn = new C16316hn();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < c16191cn.f47495a.size(); i11++) {
            SparseArray sparseArray = c16191cn.f47495a;
            Iterator it2 = ((HashMap) sparseArray.get(sparseArray.keyAt(i11))).values().iterator();
            while (it2.hasNext()) {
                arrayList.add((C16241en) it2.next());
            }
        }
        c16316hn.f47856a = (C16241en[]) arrayList.toArray(new C16241en[arrayList.size()]);
        C16516pn c16516pnMo53754a = f47164n.mo53754a(c16316hn);
        if (!c16516pnMo53754a.f48365a) {
            if (this.f47167c.f46585b) {
                this.f47167c.m54080a(5, "UserInfo wasn't sent because " + c16516pnMo53754a.f48366b);
                return;
            }
            return;
        }
        C15990Uh c15990Uh = this.f47172h;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54323a(new C16061Xg(C16347j4.m54973a(c16316hn), false, 1, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "User profile received");
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        m54504d(null);
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Resume session");
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void sendEventsBuffer() {
        C15990Uh c15990Uh = this.f47172h;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        C16347j4 c16347j4 = new C16347j4("", "", 256, 0, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z11) {
        this.f47166b.f47799b.setDataSendingEnabled(z11);
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(@NonNull String str, @Nullable byte[] bArr) {
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4("", null, 8193, 0, c16408lf);
        if (bArr == null) {
            bArr = new byte[0];
        }
        c16347j4.f46882p = Collections.singletonMap(str, bArr);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(@Nullable String str) {
        C15990Uh c15990Uh = this.f47172h;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        C16347j4 c16347j4 = new C16347j4(AbstractC15793Mb.m54012a(c16285gh.f47799b.getApiKey()));
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c16347j4.f46870d = 40962;
        c16347j4.mo54271c(str);
        c16347j4.f46868b = c16347j4.m54984e(str);
        c15990Uh.m54323a(new C16061Xg(c16347j4, false, 1, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Set user profile ID: " + WrapUtils.wrapToTag(str));
        }
    }

    /* renamed from: b */
    public final void m54500b(@NonNull C15876Pm c15876Pm) {
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Unhandled exception received: " + c15876Pm.toString());
        }
    }

    /* renamed from: a */
    public final void m54499a(Map<String, String> map) {
        if (AbstractC16391kn.m55075a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            putAppEnvironmentValue(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: b */
    public final void mo53675b(@NonNull String str, @Nullable String str2) {
        m54503c(str, str2);
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(str2, str, 1, 0, c16408lf);
        c16347j4.f46878l = EnumC16377k9.JS;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    /* renamed from: a */
    public final C15876Pm m54498a(Throwable th2) {
        Throwable th3;
        StackTraceElement[] stackTrace;
        if (th2 == null) {
            stackTrace = null;
            th3 = null;
        } else if (th2 instanceof C15950T1) {
            stackTrace = th2.getStackTrace();
            th3 = null;
        } else {
            th3 = th2;
            stackTrace = null;
        }
        return AbstractC15947Sm.m54240a(th3, new C16020W(null, null, ((C15936Sb) this.f47174j).m54231c()), stackTrace != null ? Arrays.asList(stackTrace) : null, (String) this.f47175k.f46148a.m54540a(), (Boolean) this.f47175k.f46149b.m54540a());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, (Throwable) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        C16649v6 c16649v6 = new C16649v6(new C16184cg(str2, m54498a(th2)), str);
        C15990Uh c15990Uh = this.f47172h;
        byte[] byteArray = MessageNano.toByteArray(this.f47170f.fromModel(c16649v6));
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(byteArray, str2, 5896, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "Error received: id: %s, message: %s", WrapUtils.wrapToTag(str), WrapUtils.wrapToTag(str2));
        }
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        C15876Pm c15876PmM54762a = this.f47176l.m54762a(pluginErrorDetails);
        C15990Uh c15990Uh = this.f47172h;
        C15632Fm c15632Fm = c15876PmM54762a.f46693a;
        String str = c15632Fm != null ? (String) WrapUtils.getOrDefault(c15632Fm.f46121a, "") : "";
        byte[] byteArray = MessageNano.toByteArray(this.f47168d.fromModel(c15876PmM54762a));
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(byteArray, str, 5891, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "Crash from plugin received: %s", WrapUtils.wrapToTag(pluginErrorDetails.getMessage()));
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, String str2) {
        if (this.f47167c.f46585b) {
            m54503c(str, str2);
        }
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(str2, str, 1, 0, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: b */
    public final boolean mo53676b() {
        return this.f47166b.mo54370f();
    }

    /* renamed from: c */
    public final void m54503c(String str, String str2) {
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2));
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15744Ka, io.appmetrica.analytics.impl.InterfaceC15816Na
    /* renamed from: a */
    public void mo53806a(@NonNull C15876Pm c15876Pm) {
        C15990Uh c15990Uh = this.f47172h;
        C16285gh c16285gh = this.f47166b;
        c15990Uh.f46939d.m54945b();
        C16061Xg c16061XgM54205a = c15990Uh.f46937b.m54205a(c15876Pm, c16285gh);
        C16285gh c16285gh2 = c16061XgM54205a.f47095e;
        InterfaceC16089Yk interfaceC16089Yk = c15990Uh.f46940e;
        if (interfaceC16089Yk != null) {
            c16285gh2.f47799b.setUuid(((C16065Xk) interfaceC16089Yk).m54473g());
        } else {
            c16285gh2.getClass();
        }
        c15990Uh.f46938c.m54355b(c16061XgM54205a);
        m54500b(c15876Pm);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        Map mapCopyOf = CollectionUtils.copyOf(map);
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        c15990Uh.m54322a(new C16347j4("", str, 1, 0, c16408lf), this.f47166b, 1, mapCopyOf);
        if (this.f47167c.f46585b) {
            m54503c(str, mapCopyOf == null ? null : mapCopyOf.toString());
        }
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        C15876Pm c15876PmM54762a;
        C16232ee c16232ee = this.f47176l;
        if (pluginErrorDetails != null) {
            c15876PmM54762a = c16232ee.m54762a(pluginErrorDetails);
        } else {
            c16232ee.getClass();
            c15876PmM54762a = null;
        }
        C16184cg c16184cg = new C16184cg(str, c15876PmM54762a);
        C15990Uh c15990Uh = this.f47172h;
        byte[] byteArray = MessageNano.toByteArray(this.f47169e.fromModel(c16184cg));
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(byteArray, str, 5896, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "Error from plugin received: %s", WrapUtils.wrapToTag(str));
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15744Ka, io.appmetrica.analytics.impl.InterfaceC15816Na
    /* renamed from: a */
    public final void mo53807a(@NonNull C16020W c16020w) {
        C16117a0 c16117a0 = new C16117a0(c16020w, (String) this.f47175k.f46148a.m54540a(), (Boolean) this.f47175k.f46149b.m54540a());
        C15990Uh c15990Uh = this.f47172h;
        byte[] byteArray = MessageNano.toByteArray(this.f47171g.fromModel(c16117a0));
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(byteArray, "", 5968, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(@NonNull ModuleEvent moduleEvent) {
        if (f47163m.contains(Integer.valueOf(moduleEvent.getType()))) {
            return;
        }
        int type = moduleEvent.getType();
        String name = moduleEvent.getName();
        String value = moduleEvent.getValue();
        Map<String, Object> environment = moduleEvent.getEnvironment();
        Map<String, byte[]> extras = moduleEvent.getExtras();
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(value, name, 8192, type, c16408lf);
        c16347j4.f46869c = AbstractC16055Xa.m54437b(environment);
        if (extras != null) {
            c16347j4.f46882p = extras;
        }
        this.f47172h.m54322a(c16347j4, this.f47166b, moduleEvent.getServiceDataReporterType(), moduleEvent.getAttributes());
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        C15876Pm c15876PmM54762a;
        C16232ee c16232ee = this.f47176l;
        if (pluginErrorDetails != null) {
            c15876PmM54762a = c16232ee.m54762a(pluginErrorDetails);
        } else {
            c16232ee.getClass();
            c15876PmM54762a = null;
        }
        C16649v6 c16649v6 = new C16649v6(new C16184cg(str2, c15876PmM54762a), str);
        C15990Uh c15990Uh = this.f47172h;
        byte[] byteArray = MessageNano.toByteArray(this.f47170f.fromModel(c16649v6));
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(byteArray, str2, 5896, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "Error with identifier: %s from plugin received: %s", str, WrapUtils.wrapToTag(str2));
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16678wa
    /* renamed from: a */
    public final void mo53669a(@NonNull String str) {
        C15990Uh c15990Uh = this.f47172h;
        C15954T5 c15954t5M54254a = C15954T5.m54254a(str);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c15954t5M54254a, c16285gh), c16285gh, 1, null);
    }
}
