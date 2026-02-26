package p265hc;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.UTABMethod;
import com.alibaba.p065ut.abtest.UTABTest;
import com.alibaba.p065ut.abtest.VariationSet;
import com.alibaba.p065ut.abtest.internal.bucketing.DefaultVariationSet;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentRoutingType;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentActivateGroup;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognation;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationType;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroup;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroupPO;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentResponseData;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentType;
import com.alibaba.p065ut.abtest.internal.util.hash.AbstractC4526e;
import com.alibaba.p065ut.abtest.pipeline.Response;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.time.DurationKt;
import mc.C19089b;
import mc.InterfaceC19088a;
import nc.C19425d;
import p245gc.InterfaceC14810a;
import p296ic.InterfaceC15359f;
import p551rc.AbstractC20725a;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20733i;
import p551rc.AbstractC20736l;
import p551rc.AbstractC20739o;
import p551rc.C20735k;
import p740xc.AbstractC22967g;
import tc.C21838c;
import vc.AbstractC22483a;

/* renamed from: hc.d */
/* loaded from: classes4.dex */
public class C15096d implements InterfaceC15095c {

    /* renamed from: a */
    public AtomicBoolean f44664a = new AtomicBoolean(false);

    /* renamed from: b */
    public Comparator f44665b = new a();

    /* renamed from: c */
    public volatile long f44666c = 0;

    /* renamed from: hc.d$a */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ExperimentGroup experimentGroup, ExperimentGroup experimentGroup2) {
            long experimentId;
            long experimentId2;
            if (experimentGroup.getExperimentId() == experimentGroup2.getExperimentId()) {
                experimentId = experimentGroup.getId();
                experimentId2 = experimentGroup2.getId();
            } else {
                experimentId = experimentGroup.getExperimentId();
                experimentId2 = experimentGroup2.getExperimentId();
            }
            return (int) (experimentId - experimentId2);
        }
    }

    /* renamed from: hc.d$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f44668a;

        public b(boolean z11) {
            this.f44668a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C15096d.this.f44666c = System.currentTimeMillis();
                if (C19089b.m61191i().m61194c() != UTABMethod.Pull) {
                    C19089b.m61191i().m61202l().mo72339c(false);
                } else if (this.f44668a) {
                    AbstractC20736l.m66408f(1002);
                    C15096d.this.m52712k();
                } else if (AbstractC20736l.m66406d(1002)) {
                    AbstractC20728d.m66349g("DecisionServiceImpl", "实验数据同步任务已存在，忽略本次同步请求。");
                } else {
                    long jM52719w = C15096d.this.m52719w();
                    if (jM52719w <= 0) {
                        C15096d.this.m52712k();
                    } else {
                        AbstractC20728d.m66349g("DecisionServiceImpl", jM52719w + "毫秒后通过API请求实验数据，最大延迟时间配置：" + C19089b.m61191i().m61192a().mo57151j());
                        C15096d.this.m52713q(jM52719w);
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: hc.d$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C15096d.this.m52712k();
            } catch (Throwable th2) {
                AbstractC20725a.m66328c("ServiceAlarm", "DecisionService.delaySyncExperiments", th2.getMessage(), Log.getStackTraceString(th2));
                AbstractC20728d.m66351i("DecisionServiceImpl", "syncExperiments failure.", th2);
            }
        }
    }

    /* renamed from: hc.d$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ExperimentActivateGroup f44671a;

        /* renamed from: b */
        public final /* synthetic */ Object f44672b;

        /* renamed from: c */
        public final /* synthetic */ C15094b f44673c;

        public d(ExperimentActivateGroup experimentActivateGroup, Object obj, C15094b c15094b) {
            this.f44671a = experimentActivateGroup;
            this.f44672b = obj;
            this.f44673c = c15094b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C19089b.m61191i().m61203m().mo72793f(this.f44671a, this.f44672b);
            C19089b.m61191i().m61203m().mo72790c(this.f44671a, this.f44673c);
        }
    }

    /* renamed from: A */
    public final boolean m52708A(ExperimentGroup experimentGroup, ExperimentCognation experimentCognation, C15094b c15094b) {
        if (experimentCognation == null) {
            return false;
        }
        if (experimentCognation.getType() == ExperimentCognationType.RootDomain) {
            if (c15094b != null) {
                c15094b.m52692a("rootDomain=" + experimentCognation.getCode());
            }
            return m52708A(experimentGroup, experimentCognation.getChild(), c15094b);
        }
        if (experimentCognation.getType() == ExperimentCognationType.Domain) {
            if (experimentCognation.getParent() != null && experimentCognation.getParent().getType() == ExperimentCognationType.Layer) {
                if (c15094b != null) {
                    c15094b.m52692a("domainId=" + experimentCognation.getId());
                }
                if (m52711D(m52715s(experimentCognation.getParent().getRoutingType(), experimentCognation.getParent().getRoutingFactor(), c15094b), experimentCognation.getRatioRange())) {
                    return m52708A(experimentGroup, experimentCognation.getChild(), c15094b);
                }
            }
            return false;
        }
        if (experimentCognation.getType() != ExperimentCognationType.Layer) {
            if (experimentCognation.getType() != ExperimentCognationType.LaunchLayer) {
                return false;
            }
            int iM52715s = m52715s(experimentCognation.getRoutingType(), experimentCognation.getRoutingFactor(), c15094b);
            boolean zM52711D = m52711D(iM52715s, experimentGroup.getRatioRange());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("实验分组");
            sb2.append(experimentGroup.getId());
            sb2.append("所在发布层分流计算，结果：");
            sb2.append(zM52711D ? "命中" : "未命中");
            sb2.append("，分流方式：");
            sb2.append(experimentCognation.getRoutingType());
            sb2.append("，分流因子：");
            sb2.append(experimentCognation.getRoutingFactor());
            sb2.append("，分流值：");
            sb2.append(iM52715s);
            AbstractC20728d.m66349g("DecisionServiceImpl", sb2.toString());
            HashMap map = new HashMap(7);
            map.put("groupId", String.valueOf(experimentGroup.getId()));
            map.put("launchLayerRouting", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            map.put("routingType", experimentCognation.getRoutingType().name());
            map.put("routingFactor", experimentCognation.getRoutingFactor());
            map.put("routingValue", String.valueOf(iM52715s));
            map.put("routingRange", Arrays.deepToString(experimentGroup.getRatioRange()));
            map.put("success", String.valueOf(zM52711D));
            map.put("launchLayerId", String.valueOf(experimentCognation.getId()));
            AbstractC20725a.m66334i("routing_result", map);
            return zM52711D;
        }
        if (experimentCognation.getChild() != null) {
            return m52708A(experimentGroup, experimentCognation.getChild(), c15094b);
        }
        Long lMo65395f = C19089b.m61191i().m61195d().mo65395f(experimentCognation.getId());
        if (lMo65395f != null && lMo65395f.longValue() > 0 && lMo65395f.longValue() != experimentGroup.getId()) {
            AbstractC20728d.m66357o("DecisionServiceImpl", "同层中已有实验分组" + lMo65395f + "加入白名单，取消激活当前实验，实验KEY=" + experimentGroup.getKey());
            return false;
        }
        if (c15094b != null) {
            c15094b.m52692a("layerId=" + experimentCognation.getId());
            c15094b.m52692a("layerRoutingType=" + experimentCognation.getRoutingType().name());
            c15094b.m52692a("layerRoutingFactor=" + experimentCognation.getRoutingFactor());
        }
        int iM52715s2 = m52715s(experimentCognation.getRoutingType(), experimentCognation.getRoutingFactor(), c15094b);
        boolean zM52711D2 = m52711D(iM52715s2, experimentGroup.getRatioRange());
        StringBuilder sb3 = new StringBuilder();
        sb3.append("实验分组");
        sb3.append(experimentGroup.getId());
        sb3.append("所在层分流计算，结果：");
        sb3.append(zM52711D2 ? "命中" : "未命中");
        sb3.append("，分流方式：");
        sb3.append(experimentCognation.getRoutingType());
        sb3.append("，分流因子：");
        sb3.append(experimentCognation.getRoutingFactor());
        sb3.append("，分流值：");
        sb3.append(iM52715s2);
        AbstractC20728d.m66349g("DecisionServiceImpl", sb3.toString());
        HashMap map2 = new HashMap(7);
        map2.put("groupId", String.valueOf(experimentGroup.getId()));
        map2.put("layerRouting", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        map2.put("routingType", experimentCognation.getRoutingType().name());
        map2.put("routingFactor", experimentCognation.getRoutingFactor());
        map2.put("routingValue", String.valueOf(iM52715s2));
        map2.put("routingRange", Arrays.deepToString(experimentGroup.getRatioRange()));
        map2.put("success", String.valueOf(zM52711D2));
        map2.put("layerId", String.valueOf(experimentCognation.getId()));
        AbstractC20725a.m66334i("routing_result", map2);
        return zM52711D2;
    }

    /* renamed from: B */
    public final boolean m52709B(ExperimentGroup experimentGroup, C15094b c15094b) {
        if (c15094b != null) {
            c15094b.m52692a("groupId=" + experimentGroup.getId());
            c15094b.m52692a("groupRoutingRange=" + Arrays.deepToString(experimentGroup.getRatioRange()));
        }
        return m52708A(experimentGroup, experimentGroup.getCognation(), c15094b);
    }

    /* renamed from: C */
    public boolean m52710C(int i11, int[] iArr) {
        return iArr != null && iArr.length >= 2 && i11 >= iArr[0] && i11 <= iArr[1];
    }

    /* renamed from: D */
    public boolean m52711D(int i11, int[][] iArr) {
        if (i11 >= 0 && iArr != null && iArr.length != 0) {
            for (int[] iArr2 : iArr) {
                if (m52710C(i11, iArr2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: a */
    public void mo52693a() {
        AbstractC20728d.m66348f("DecisionServiceImpl", "initialize");
        try {
            C19425d.m62296g().m62303h();
        } catch (Throwable th2) {
            AbstractC20725a.m66328c("ServiceAlarm", "DecisionService.initialize", th2.getMessage(), Log.getStackTraceString(th2));
            AbstractC20728d.m66351i("DecisionServiceImpl", "initialize failure", th2);
        }
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: b */
    public VariationSet mo52694b(String str, String str2, Map map, boolean z11, Object obj) {
        C15094b c15094b = new C15094b();
        ExperimentActivateGroup experimentActivateGroupM52714r = m52714r(str, str2, map, c15094b);
        if (experimentActivateGroupM52714r == null || experimentActivateGroupM52714r.getVariations() == null || experimentActivateGroupM52714r.getVariations().isEmpty()) {
            return null;
        }
        if (z11) {
            AbstractC20736l.m66403a(new d(experimentActivateGroupM52714r, obj, c15094b));
        }
        return new DefaultVariationSet(experimentActivateGroupM52714r);
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: c */
    public void mo52695c(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("开始同步实验数据，立即开始：");
        sb2.append(z11 ? "是" : "否");
        AbstractC20728d.m66349g("DecisionServiceImpl", sb2.toString());
        if (!C19089b.m61191i().m61192a().mo57146e()) {
            AbstractC20728d.m66357o("DecisionServiceImpl", "UTABTest SDK 已关闭.");
        } else if (this.f44664a.compareAndSet(false, true)) {
            AbstractC20736l.m66403a(new b(z11));
        } else {
            AbstractC20728d.m66349g("DecisionServiceImpl", "实验数据正在同步，忽略本次同步请求。");
        }
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: d */
    public void mo52696d(List list, long j11, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("保存实验数据。数据签名=");
        sb2.append(str);
        sb2.append(", 数据版本=");
        sb2.append(j11);
        sb2.append(", 分组数量=");
        sb2.append(list == null ? 0 : list.size());
        AbstractC20728d.m66349g("DecisionServiceImpl", sb2.toString());
        try {
            C19425d.m62296g().m62306k(list, j11, str);
        } catch (Throwable th2) {
            AbstractC20725a.m66328c("ServiceAlarm", "DecisionService.saveExperiments", th2.getMessage(), Log.getStackTraceString(th2));
            AbstractC20728d.m66351i("DecisionServiceImpl", "saveExperiments failure.", th2);
        }
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: e */
    public long mo52697e() {
        return C19425d.m62296g().m62300d();
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: f */
    public long mo52698f() {
        return this.f44666c;
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: g */
    public void mo52699g(String str, String str2, InterfaceC14810a interfaceC14810a) {
        C19425d.m62296g().m62304i(str, str2, interfaceC14810a);
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: h */
    public void mo52700h(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            C19425d.m62296g().m62305j(list);
        } catch (Throwable th2) {
            AbstractC20725a.m66328c("ServiceAlarm", "DecisionService.saveBetaExperiments", th2.getMessage(), Log.getStackTraceString(th2));
            AbstractC20728d.m66351i("DecisionServiceImpl", "saveExperiments failure.", th2);
        }
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: i */
    public void mo52701i(String str, String str2, InterfaceC14810a interfaceC14810a) {
        C19425d.m62296g().m62297a(str, str2, interfaceC14810a);
    }

    @Override // p265hc.InterfaceC15095c
    /* renamed from: j */
    public String mo52702j() {
        return C19425d.m62296g().m62299c();
    }

    /* renamed from: k */
    public final int m52712k() {
        AbstractC20728d.m66349g("DecisionServiceImpl", "通过API请求实验数据");
        C21838c c21838cM71764a = AbstractC22483a.m71764a();
        Response responseMo69776a = C19089b.m61191i().m61201k().mo69776a(c21838cM71764a);
        if (responseMo69776a == null) {
            if (C19089b.m61191i().m61207q()) {
                AbstractC20728d.m66357o("DecisionServiceImpl", "同步实验数据失败，返回内容为空。request=" + c21838cM71764a);
            } else {
                AbstractC20728d.m66357o("DecisionServiceImpl", "同步实验数据失败，返回内容为空。");
            }
            return -1;
        }
        if (!responseMo69776a.isSuccess()) {
            if (C19089b.m61191i().m61207q()) {
                AbstractC20728d.m66357o("DecisionServiceImpl", "同步实验数据失败。code=" + responseMo69776a.getCode() + ", message=" + responseMo69776a.getMessage() + ", httpCode=" + responseMo69776a.getHttpResponseCode() + ", request=" + c21838cM71764a);
            } else {
                AbstractC20728d.m66357o("DecisionServiceImpl", "同步实验数据失败。code=" + responseMo69776a.getCode() + ", message=" + responseMo69776a.getMessage() + ", httpCode=" + responseMo69776a.getHttpResponseCode());
            }
            return 0;
        }
        if (responseMo69776a.getDataJsonObject() == null || responseMo69776a.getData() == null) {
            AbstractC20728d.m66357o("DecisionServiceImpl", "同步实验数据失败，返回结果为空。");
            return -1;
        }
        if (C19089b.m61191i().m61207q()) {
            AbstractC20728d.m66354l("DecisionServiceImpl", "同步实验数据成功。request=" + c21838cM71764a + ", response=" + new String(responseMo69776a.getByteData(), Constants.ENCODING));
        }
        ExperimentResponseData experimentResponseData = (ExperimentResponseData) responseMo69776a.getData();
        if (!TextUtils.equals(experimentResponseData.sign, C19089b.m61191i().m61196e().mo52702j())) {
            AbstractC20725a.m66326a("ExperimentDataReachApi", String.valueOf(experimentResponseData.version));
            mo52696d(experimentResponseData.groups, experimentResponseData.version, experimentResponseData.sign);
            List<ExperimentGroupPO> list = experimentResponseData.groups;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
        AbstractC20728d.m66349g("DecisionServiceImpl", "同步实验数据完成，数据未发生变化。数据签名=" + experimentResponseData.sign + ", 数据版本=" + experimentResponseData.version + ", request=" + c21838cM71764a);
        return 0;
    }

    /* renamed from: q */
    public final void m52713q(long j11) {
        AbstractC20736l.m66404b(1002, new c(), j11);
    }

    /* renamed from: r */
    public ExperimentActivateGroup m52714r(String str, String str2, Map map, C15094b c15094b) {
        List listM62302f;
        Map map2;
        Uri uriM72816g;
        String[] strArrSplit;
        Uri uriM72816g2;
        if (TextUtils.equals(UTABTest.COMPONENT_URI, str)) {
            uriM72816g = AbstractC22967g.m72816g(str2);
            if (uriM72816g == null) {
                return null;
            }
            listM62302f = C19425d.m62296g().m62301e(uriM72816g);
            LinkedHashMap linkedHashMapM72814e = AbstractC22967g.m72814e(uriM72816g);
            if (linkedHashMapM72814e != null) {
                map2 = map == null ? new HashMap() : map;
                map2.putAll(linkedHashMapM72814e);
            } else {
                map2 = map;
            }
        } else {
            listM62302f = C19425d.m62296g().m62302f(AbstractC20739o.m66414b(str, str2));
            map2 = map;
            uriM72816g = null;
        }
        if (listM62302f == null) {
            AbstractC20728d.m66357o("DecisionServiceImpl", "未找到实验分组，组件名称=" + str + "，模块名称=" + str2);
            return null;
        }
        AbstractC20728d.m66349g("DecisionServiceImpl", "查找到" + listM62302f.size() + "个实验分组，组件名称=" + str + "，模块名称=" + str2);
        if (c15094b != null && map2 != null && !map2.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : map2.entrySet()) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append((String) entry.getKey());
                sb2.append("=");
                sb2.append(entry.getValue());
            }
            c15094b.m52692a("attributes={" + sb2.toString() + "}");
        }
        List<ExperimentGroup> listM52716t = m52716t(listM62302f, map2, c15094b);
        if (AbstractC20728d.m66346d()) {
            StringBuilder sb3 = new StringBuilder();
            if (listM52716t != null) {
                Iterator it = listM52716t.iterator();
                while (it.hasNext()) {
                    sb3.append(((ExperimentGroup) it.next()).getId());
                    sb3.append(",");
                }
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("查找到");
            sb4.append(listM52716t == null ? 0 : listM52716t.size());
            sb4.append("个实验分组符合条件，实验KEY=");
            sb4.append(AbstractC20739o.m66414b(str, str2));
            sb4.append(", 实验分组ID=");
            sb4.append(sb3.toString());
            AbstractC20728d.m66349g("DecisionServiceImpl", sb4.toString());
        } else {
            StringBuilder sb5 = new StringBuilder();
            sb5.append("查找到");
            sb5.append(listM52716t == null ? 0 : listM52716t.size());
            sb5.append("个实验分组符合条件，实验KEY=");
            sb5.append(AbstractC20739o.m66414b(str, str2));
            AbstractC20728d.m66349g("DecisionServiceImpl", sb5.toString());
        }
        if (listM52716t == null || listM52716t.isEmpty()) {
            return null;
        }
        ExperimentActivateGroup experimentActivateGroup = new ExperimentActivateGroup();
        if (!TextUtils.equals(UTABTest.COMPONENT_URI, str)) {
            ExperimentGroup experimentGroup = (ExperimentGroup) listM52716t.get(0);
            experimentActivateGroup.addGroup(experimentGroup);
            experimentActivateGroup.setVariations(experimentGroup.getVariations());
            return experimentActivateGroup;
        }
        String strM66417e = AbstractC20739o.m66417e(uriM72816g);
        LinkedHashMap linkedHashMapM72814e2 = AbstractC22967g.m72814e(uriM72816g);
        Uri uri = null;
        for (ExperimentGroup experimentGroup2 : listM52716t) {
            if (experimentGroup2.getVariations() != null) {
                String str3 = experimentGroup2.getVariations().get("bucket");
                if (!TextUtils.isEmpty(str3) && (uriM72816g2 = AbstractC22967g.m72816g(str3)) != null) {
                    if (TextUtils.indexOf(str3, "UTABTEST-ANY") >= 0) {
                        if (!TextUtils.equals(AbstractC20739o.m66417e(experimentGroup2.getUri()), AbstractC20739o.m66417e(uriM72816g2))) {
                            if (uri != null) {
                                AbstractC20728d.m66357o("DecisionServiceImpl", "最多只能重定向一次，实验分组" + experimentGroup2.getId() + "会被忽略。");
                            } else {
                                Uri uriM66415c = AbstractC20739o.m66415c(experimentGroup2.getUri(), uriM72816g2, uriM72816g);
                                if (uriM66415c != null) {
                                    uri = uriM66415c;
                                }
                            }
                        }
                        linkedHashMapM72814e2 = AbstractC22967g.m72815f(linkedHashMapM72814e2, uriM72816g2);
                        experimentActivateGroup.addGroup(experimentGroup2);
                    } else {
                        if (!TextUtils.equals(strM66417e, AbstractC20739o.m66417e(uriM72816g2))) {
                            if (uri == null) {
                                uri = uriM72816g2;
                            } else {
                                AbstractC20728d.m66357o("DecisionServiceImpl", "最多只能重定向一次，实验分组" + experimentGroup2.getId() + "会被忽略。");
                            }
                        }
                        linkedHashMapM72814e2 = AbstractC22967g.m72815f(linkedHashMapM72814e2, uriM72816g2);
                        experimentActivateGroup.addGroup(experimentGroup2);
                    }
                }
            }
        }
        if (linkedHashMapM72814e2 != null) {
            Iterator it2 = linkedHashMapM72814e2.entrySet().iterator();
            while (it2.hasNext()) {
                if (TextUtils.equals((CharSequence) ((Map.Entry) it2.next()).getValue(), "UTABTEST-DELETE")) {
                    it2.remove();
                }
            }
            String str4 = (String) linkedHashMapM72814e2.get("utabtest");
            if (!TextUtils.isEmpty(str4) && (strArrSplit = TextUtils.split(str4, "\\.")) != null) {
                for (String str5 : strArrSplit) {
                    if (!TextUtils.isEmpty(str5)) {
                        experimentActivateGroup.addTrackId(str5);
                    }
                }
            }
        }
        String strM66418f = experimentActivateGroup.getTrackIds() != null ? AbstractC20739o.m66418f(experimentActivateGroup.getTrackIds(), ".") : null;
        if (!TextUtils.isEmpty(strM66418f)) {
            linkedHashMapM72814e2.put("utabtest", strM66418f);
        }
        if (uri != null) {
            uriM72816g = uri;
        }
        try {
            String string = AbstractC22967g.m72811b(uriM72816g.getScheme(), uriM72816g.getHost(), uriM72816g.getPort(), uriM72816g.getPath(), AbstractC22967g.m72813d(linkedHashMapM72814e2, Constants.ENCODING), uriM72816g.getFragment()).toString();
            HashMap map3 = new HashMap();
            if (!TextUtils.isEmpty(string)) {
                map3.put("bucket", string);
            }
            experimentActivateGroup.setVariations(map3);
        } catch (Exception e11) {
            AbstractC20728d.m66351i("DecisionServiceImpl", e11.getMessage(), e11);
        }
        return experimentActivateGroup;
    }

    /* renamed from: s */
    public final int m52715s(ExperimentRoutingType experimentRoutingType, String str, C15094b c15094b) {
        String strM52718v = m52718v(experimentRoutingType, str);
        if (TextUtils.isEmpty(strM52718v)) {
            AbstractC20725a.m66328c("ServiceAlarm", "DecisionService.routingSeed", experimentRoutingType == null ? "null" : experimentRoutingType.name(), "");
            return -1;
        }
        int iM52717u = m52717u(strM52718v);
        if (c15094b != null) {
            c15094b.m52692a("routingSeed=" + strM52718v);
            c15094b.m52692a("routingValue=" + iM52717u);
        }
        return iM52717u;
    }

    /* renamed from: t */
    public List m52716t(List list, Map map, C15094b c15094b) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ExperimentGroup experimentGroup = (ExperimentGroup) it.next();
            if (experimentGroup != null && !hashSet.contains(Long.valueOf(experimentGroup.getExperimentId()))) {
                if (!m52720x(experimentGroup)) {
                    AbstractC20728d.m66357o("DecisionServiceImpl", "实验已过期，实验KEY=" + experimentGroup.getKey());
                } else if (C19089b.m61191i().m61195d().mo65394e(experimentGroup)) {
                    AbstractC20728d.m66357o("DecisionServiceImpl", "实验分组" + experimentGroup.getId() + "命中白名单, 实验KEY=" + experimentGroup.getKey());
                    if (c15094b != null) {
                        c15094b.m52692a("whitelist=true");
                    }
                    hashSet.add(Long.valueOf(experimentGroup.getExperimentId()));
                    arrayList.add(experimentGroup);
                }
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ExperimentGroup experimentGroup2 = (ExperimentGroup) it2.next();
            if (experimentGroup2 != null && !hashSet.contains(Long.valueOf(experimentGroup2.getExperimentId()))) {
                if (!m52720x(experimentGroup2)) {
                    AbstractC20728d.m66357o("DecisionServiceImpl", "实验已过期，实验KEY=" + experimentGroup2.getKey());
                } else if (m52709B(experimentGroup2, c15094b)) {
                    InterfaceC15359f interfaceC15359fM61199h = C19089b.m61191i().m61199h();
                    experimentGroup2.getFeatureConditionExpression();
                    if (interfaceC15359fM61199h.mo53408a(null, map)) {
                        if (m52722z(experimentGroup2)) {
                            AbstractC20728d.m66349g("DecisionServiceImpl", "实验分组" + experimentGroup2.getId() + "在灰度期间内, 实验KEY=" + experimentGroup2.getKey());
                            if (!m52721y(experimentGroup2)) {
                                AbstractC20728d.m66349g("DecisionServiceImpl", "实验分组" + experimentGroup2.getId() + "未命中灰度，实验KEY=" + experimentGroup2.getKey());
                            }
                        }
                        hashSet.add(Long.valueOf(experimentGroup2.getExperimentId()));
                        arrayList.add(experimentGroup2);
                    } else if (experimentGroup2.getType() == ExperimentType.Redirect) {
                        AbstractC20728d.m66349g("DecisionServiceImpl", "实验分组" + experimentGroup2.getId() + "不满足特征条件，定投实验继续查看其它分组, 实验KEY=" + experimentGroup2.getKey());
                    } else {
                        hashSet.add(Long.valueOf(experimentGroup2.getExperimentId()));
                        AbstractC20728d.m66349g("DecisionServiceImpl", "实验分组" + experimentGroup2.getId() + "不满足特征条件，实验KEY=" + experimentGroup2.getKey());
                    }
                }
            }
        }
        Collections.sort(arrayList, this.f44665b);
        return arrayList;
    }

    /* renamed from: u */
    public final int m52717u(String str) {
        return Math.abs(AbstractC4526e.m18948a().hashString(str, InterfaceC19088a.f55571a).asInt()) % DurationKt.NANOS_IN_MILLIS;
    }

    /* renamed from: v */
    public final String m52718v(ExperimentRoutingType experimentRoutingType, String str) {
        if (experimentRoutingType == ExperimentRoutingType.UserId) {
            String strM61204n = C19089b.m61191i().m61204n();
            if (TextUtils.isEmpty(strM61204n)) {
                return null;
            }
            return strM61204n + str;
        }
        String strM66402d = C20735k.m66399c().m66402d();
        if (TextUtils.isEmpty(strM66402d)) {
            return null;
        }
        return strM66402d + str;
    }

    /* renamed from: w */
    public final long m52719w() {
        long jMo57151j = C19089b.m61191i().m61192a().mo57151j();
        if (C19089b.m61191i().m61196e().mo52697e() == 0 || jMo57151j == 0) {
            return 0L;
        }
        return AbstractC20739o.m66420h((int) jMo57151j);
    }

    /* renamed from: x */
    public boolean m52720x(ExperimentGroup experimentGroup) {
        long jM66391a = AbstractC20733i.m66391a();
        return jM66391a >= experimentGroup.getBeginTime() && jM66391a <= experimentGroup.getEndTime();
    }

    /* renamed from: y */
    public final boolean m52721y(ExperimentGroup experimentGroup) {
        int iMax = Math.max(Math.min((int) (((AbstractC20733i.m66391a() - experimentGroup.getBeginTime()) / (experimentGroup.getGreyEndTime() - experimentGroup.getBeginTime())) * experimentGroup.getGreyPhase().length), experimentGroup.getGreyPhase().length - 1), 0);
        String strM66402d = C20735k.m66399c().m66402d();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM66402d);
        sb2.append(experimentGroup.getGreyRoutingFactor());
        boolean z11 = m52717u(sb2.toString()) % 10000 <= experimentGroup.getGreyPhase()[iMax];
        if (!z11) {
            AbstractC20728d.m66357o("DecisionServiceImpl", "当前设备未命中灰度. 当前灰度阶段=" + iMax + ", 当前阶段范围=" + experimentGroup.getGreyPhase()[iMax]);
        }
        return z11;
    }

    /* renamed from: z */
    public final boolean m52722z(ExperimentGroup experimentGroup) {
        return AbstractC20733i.m66391a() < experimentGroup.getGreyEndTime() && experimentGroup.getGreyPhase() != null && experimentGroup.getGreyPhase().length > 0;
    }
}
