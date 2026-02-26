package anet.channel.strategy;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.util.ALog;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import p485p5.AbstractC20057a;
import p485p5.C20061e;
import p485p5.C20063g;
import p508q5.AbstractC20366a;
import p508q5.AbstractC20367b;

/* renamed from: anet.channel.strategy.i */
/* loaded from: classes.dex */
public class C3053i implements InterfaceC3048d, C20063g.b {

    /* renamed from: a */
    public boolean f11123a = false;

    /* renamed from: b */
    public StrategyInfoHolder f11124b = null;

    /* renamed from: c */
    public long f11125c = 0;

    /* renamed from: d */
    public CopyOnWriteArraySet f11126d = new CopyOnWriteArraySet();

    /* renamed from: e */
    public InterfaceC3047c f11127e = new a();

    /* renamed from: anet.channel.strategy.i$a */
    public class a implements InterfaceC3047c {
        public a() {
        }

        @Override // anet.channel.strategy.InterfaceC3047c
        /* renamed from: a */
        public boolean mo14319a(InterfaceC3046b interfaceC3046b) {
            boolean zM14112m = AbstractC3009b.m14112m();
            boolean z11 = C3053i.this.f11124b.m14309c().enableQuic;
            String str = interfaceC3046b.getProtocol().protocol;
            if ((zM14112m && z11) || (!"quic".equals(str) && !"quicplain".equals(str))) {
                return true;
            }
            ALog.m14360f("awcn.StrategyCenter", "quic strategy disabled", null, "strategy", interfaceC3046b);
            return false;
        }
    }

    /* renamed from: anet.channel.strategy.i$b */
    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3053i.this.m14341m()) {
                return;
            }
            C3053i.this.f11124b.m14314j();
        }
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: a */
    public String mo14320a(String str) {
        if (m14341m()) {
            return null;
        }
        return this.f11124b.f11095b.getUnitByHost(str);
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: b */
    public String mo14321b(String str) {
        if (m14341m() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f11124b.m14309c().getCnameByHost(str);
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: c */
    public List mo14322c(String str, InterfaceC3047c interfaceC3047c) {
        if (TextUtils.isEmpty(str) || m14341m()) {
            return Collections.EMPTY_LIST;
        }
        String cnameByHost = this.f11124b.m14309c().getCnameByHost(str);
        if (!TextUtils.isEmpty(cnameByHost)) {
            str = cnameByHost;
        }
        List listQueryByHost = this.f11124b.m14309c().queryByHost(str);
        if (listQueryByHost.isEmpty()) {
            listQueryByHost = this.f11124b.f11096c.m14332b(str);
        }
        if (listQueryByHost.isEmpty() || interfaceC3047c == null) {
            ALog.m14357c("getConnStrategyListByHost", null, Constants.KEY_HOST, str, IWaStat.KEY_VERIFY_RESULT, listQueryByHost);
            return listQueryByHost;
        }
        boolean z11 = !AbstractC3009b.m14109j() || (AbstractC3009b.m14108i() && this.f11124b.m14309c().isHostInIpv6BlackList(str, AbstractC3009b.m14101b()));
        ListIterator<InterfaceC3046b> listIterator = listQueryByHost.listIterator();
        while (listIterator.hasNext()) {
            InterfaceC3046b next = listIterator.next();
            if (!interfaceC3047c.mo14319a(next)) {
                listIterator.remove();
            }
            if (z11 && AbstractC20367b.m65196d(next.getIp())) {
                listIterator.remove();
            }
        }
        if (ALog.m14361g(1)) {
            ALog.m14357c("getConnStrategyListByHost", null, Constants.KEY_HOST, str, IWaStat.KEY_VERIFY_RESULT, listQueryByHost);
        }
        return listQueryByHost;
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: d */
    public void mo14323d(InterfaceC3049e interfaceC3049e) {
        ALog.m14359e("awcn.StrategyCenter", "unregisterListener", null, "listener", this.f11126d);
        this.f11126d.remove(interfaceC3049e);
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: e */
    public void mo14324e(String str) {
        if (m14341m() || TextUtils.isEmpty(str)) {
            return;
        }
        ALog.m14360f("awcn.StrategyCenter", "force refresh strategy", null, Constants.KEY_HOST, str);
        this.f11124b.m14309c().sendAmdcRequest(str, true);
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: f */
    public List mo14325f(String str) {
        return mo14322c(str, this.f11127e);
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: g */
    public String mo14326g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (m14341m()) {
            return str2;
        }
        String safeAislesByHost = this.f11124b.f11095b.getSafeAislesByHost(str);
        if (safeAislesByHost != null || TextUtils.isEmpty(str2)) {
            str2 = safeAislesByHost;
        }
        if (str2 == null && (str2 = C3051g.m14335a().m14336b(str)) == null) {
            str2 = OConstant.HTTP;
        }
        ALog.m14357c("awcn.StrategyCenter", "getSchemeByHost", null, Constants.KEY_HOST, str, "scheme", str2);
        return str2;
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: h */
    public void mo14327h(InterfaceC3049e interfaceC3049e) {
        ALog.m14359e("awcn.StrategyCenter", "registerListener", null, "listener", this.f11126d);
        if (interfaceC3049e != null) {
            this.f11126d.add(interfaceC3049e);
        }
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: i */
    public synchronized void mo14328i() {
        AbstractC3055k.m14344b();
        C20063g.m64379f().m64387i();
        StrategyInfoHolder strategyInfoHolder = this.f11124b;
        if (strategyInfoHolder != null) {
            strategyInfoHolder.m14308b();
            this.f11124b = StrategyInfoHolder.m14306h();
        }
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    public synchronized void initialize(Context context) {
        if (this.f11123a || context == null) {
            return;
        }
        try {
            ALog.m14360f("awcn.StrategyCenter", "StrategyCenter initialize started.", null, new Object[0]);
            AbstractC20057a.m64358e(context);
            AbstractC3055k.m14347e(context);
            C20063g.m64379f().m64381b(this);
            this.f11124b = StrategyInfoHolder.m14306h();
            this.f11123a = true;
            ALog.m14360f("awcn.StrategyCenter", "StrategyCenter initialize finished.", null, new Object[0]);
        } catch (Exception e11) {
            ALog.m14358d("awcn.StrategyCenter", "StrategyCenter initialize failed.", null, e11, new Object[0]);
        }
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: j */
    public void mo14329j(String str, InterfaceC3046b interfaceC3046b, C3045a c3045a) {
        if (m14341m() || interfaceC3046b == null || !(interfaceC3046b instanceof IPConnStrategy)) {
            return;
        }
        IPConnStrategy iPConnStrategy = (IPConnStrategy) interfaceC3046b;
        if (iPConnStrategy.ipSource == 1) {
            this.f11124b.f11096c.m14331a(str, interfaceC3046b, c3045a);
        } else if (iPConnStrategy.ipSource == 0) {
            this.f11124b.m14309c().notifyConnEvent(str, interfaceC3046b, c3045a);
        }
    }

    @Override // anet.channel.strategy.InterfaceC3048d
    /* renamed from: k */
    public synchronized void mo14330k() {
        ALog.m14360f("awcn.StrategyCenter", "saveData", null, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f11125c > 30000) {
            this.f11125c = jCurrentTimeMillis;
            AbstractC20366a.m65191c(new b(), 500L);
        }
    }

    /* renamed from: m */
    public final boolean m14341m() {
        if (this.f11124b != null) {
            return false;
        }
        ALog.m14365k("StrategyCenter not initialized", null, "isInitialized", Boolean.valueOf(this.f11123a));
        return true;
    }

    @Override // p485p5.C20063g.b
    public void onEvent(C20061e c20061e) {
        if (c20061e.f58834a != 1 || this.f11124b == null) {
            return;
        }
        ALog.m14357c("awcn.StrategyCenter", "receive amdc event", null, new Object[0]);
        AbstractC3054j.d dVarM14342a = AbstractC3054j.m14342a((JSONObject) c20061e.f58835b);
        if (dVarM14342a == null) {
            return;
        }
        this.f11124b.m14315k(dVarM14342a);
        mo14330k();
        Iterator it = this.f11126d.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC3049e) it.next()).mo14089c(dVarM14342a);
            } catch (Exception e11) {
                ALog.m14358d("awcn.StrategyCenter", "onStrategyUpdated failed", null, e11, new Object[0]);
            }
        }
    }
}
