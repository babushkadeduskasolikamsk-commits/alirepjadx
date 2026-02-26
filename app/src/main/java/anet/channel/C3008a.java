package anet.channel;

import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import p601s5.AbstractC21441n;

/* renamed from: anet.channel.a */
/* loaded from: classes.dex */
public class C3008a {

    /* renamed from: a */
    public SessionCenter f10902a;

    /* renamed from: b */
    public Set f10903b = Collections.EMPTY_SET;

    public C3008a(SessionCenter sessionCenter) {
        this.f10902a = null;
        this.f10902a = sessionCenter;
    }

    /* renamed from: a */
    public synchronized void m14094a() {
        try {
            Collection<C3024k> collectionM14212c = this.f10902a.attributeManager.m14212c();
            Set<String> treeSet = Collections.EMPTY_SET;
            if (!collectionM14212c.isEmpty()) {
                treeSet = new TreeSet();
            }
            for (C3024k c3024k : collectionM14212c) {
                if (c3024k.f10993b) {
                    treeSet.add(AbstractC21441n.m68856e(AbstractC3052h.m14339a().mo14326g(c3024k.f10992a, c3024k.f10994c ? "https" : OConstant.HTTP), "://", c3024k.f10992a));
                }
            }
            for (String str : this.f10903b) {
                if (!treeSet.contains(str)) {
                    m14095b(str);
                }
            }
            if (m14097d()) {
                for (String str2 : treeSet) {
                    try {
                        this.f10902a.get(str2, ConnType.TypeLevel.SPDY, 0L);
                    } catch (Exception unused) {
                        ALog.m14359e("start session failed", null, Constants.KEY_HOST, str2);
                    }
                }
                this.f10903b = treeSet;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final void m14095b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ALog.m14357c("awcn.AccsSessionManager", "closeSessions", this.f10902a.seqNum, Constants.KEY_HOST, str);
        this.f10902a.getSessionRequest(str).m14235k(false);
    }

    /* renamed from: c */
    public synchronized void m14096c(boolean z11) {
        try {
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.AccsSessionManager", "forceCloseSession", this.f10902a.seqNum, "reCreate", Boolean.valueOf(z11));
            }
            Iterator it = this.f10903b.iterator();
            while (it.hasNext()) {
                m14095b((String) it.next());
            }
            if (z11) {
                m14094a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public final boolean m14097d() {
        return !(AbstractC3018e.m14185i() && AbstractC3009b.m14102c()) && NetworkStatusHelper.m14288m();
    }
}
