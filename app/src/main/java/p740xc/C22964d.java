package p740xc;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentActivateGroup;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroup;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentTrack;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTHitBuilders;
import com.taobao.orange.OConstant;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import mc.C19089b;
import nc.AbstractC19422a;
import org.json.JSONObject;
import p265hc.C15094b;
import p315j$.util.concurrent.ConcurrentHashMap;
import p551rc.AbstractC20727c;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20737m;
import p551rc.AbstractC20739o;
import p551rc.C20729e;
import p775ya.AbstractC23168a;

/* renamed from: xc.d */
/* loaded from: classes4.dex */
public class C22964d implements InterfaceC22963c {

    /* renamed from: a */
    public ConcurrentHashMap f68142a = new ConcurrentHashMap();

    /* renamed from: b */
    public ConcurrentHashMap f68143b = new ConcurrentHashMap();

    /* renamed from: c */
    public C20729e f68144c = new C20729e(80);

    /* renamed from: d */
    public HashMap f68145d = new HashMap();

    /* renamed from: e */
    public Set f68146e = new HashSet();

    /* renamed from: f */
    public final Object f68147f = new Object();

    /* renamed from: g */
    public Set f68148g = Collections.synchronizedSet(new HashSet());

    /* renamed from: h */
    public int[] f68149h = null;

    /* renamed from: i */
    public ConcurrentHashMap f68150i = new ConcurrentHashMap();

    /* renamed from: j */
    public final Object f68151j = new Object();

    /* renamed from: k */
    public final Object f68152k = new Object();

    /* renamed from: xc.d$a */
    public class a extends TypeReference {
        public a() {
        }
    }

    /* renamed from: xc.d$b */
    public class b extends TypeReference {
        public b() {
        }
    }

    public C22964d() {
        this.f68148g.add(2001);
        this.f68148g.add(2101);
        this.f68148g.add(Integer.valueOf(SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM));
        m72800m();
    }

    @Override // p740xc.InterfaceC22963c
    /* renamed from: a */
    public int[] mo72788a() {
        int[] iArr;
        synchronized (this.f68151j) {
            iArr = this.f68149h;
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:16:0x003c, B:18:0x0042, B:21:0x0052, B:37:0x0096, B:39:0x009c, B:42:0x00a4, B:44:0x00b0, B:46:0x00b6, B:48:0x00b9, B:50:0x00bd, B:24:0x005c, B:26:0x006a, B:28:0x0078, B:29:0x007e, B:31:0x0084, B:32:0x008c), top: B:59:0x003c }] */
    @Override // p740xc.InterfaceC22963c
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p740xc.C22961a mo72789b(java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.Map r7, java.lang.String r8) {
        /*
            r1 = this;
            java.lang.String r4 = "1"
            java.lang.String r5 = "TrackServiceImpl"
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            java.util.Set r3 = r1.m72799l(r3, r2, r8)     // Catch: java.lang.Throwable -> L31
            if (r3 == 0) goto L39
            boolean r8 = r3.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r8 != 0) goto L39
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L31
        L19:
            boolean r8 = r3.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r8 == 0) goto L39
            java.lang.Object r8 = r3.next()     // Catch: java.lang.Throwable -> L31
            com.alibaba.ut.abtest.internal.bucketing.model.ExperimentTrack r8 = (com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentTrack) r8     // Catch: java.lang.Throwable -> L31
            xc.a r8 = r8.getTrackId()     // Catch: java.lang.Throwable -> L31
            java.lang.String r8 = r8.m72786a()     // Catch: java.lang.Throwable -> L31
            r6.add(r8)     // Catch: java.lang.Throwable -> L31
            goto L19
        L31:
            r3 = move-exception
            java.lang.String r8 = r3.getMessage()
            p551rc.AbstractC20728d.m66351i(r5, r8, r3)
        L39:
            r3 = 0
            if (r7 == 0) goto La1
            boolean r8 = r7.isEmpty()     // Catch: java.lang.Throwable -> L59
            if (r8 != 0) goto La1
            java.lang.String r8 = "weex"
            java.lang.Object r8 = r7.get(r8)     // Catch: java.lang.Throwable -> L59
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch: java.lang.Throwable -> L59
            boolean r8 = android.text.TextUtils.equals(r8, r4)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = "url"
            if (r8 == 0) goto L5c
            java.lang.Object r2 = r7.get(r0)     // Catch: java.lang.Throwable -> L59
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L59
            goto L96
        L59:
            r2 = move-exception
            goto Lc5
        L5c:
            java.lang.String r8 = "_ish5"
            java.lang.Object r8 = r7.get(r8)     // Catch: java.lang.Throwable -> L59
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch: java.lang.Throwable -> L59
            boolean r4 = android.text.TextUtils.equals(r8, r4)     // Catch: java.lang.Throwable -> L59
            if (r4 == 0) goto L95
            java.lang.String r4 = "_h5url"
            java.lang.Object r4 = r7.get(r4)     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L59
            boolean r8 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L59
            if (r8 == 0) goto L7e
            java.lang.Object r4 = r7.get(r0)     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L59
        L7e:
            boolean r8 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L59
            if (r8 == 0) goto L8c
            java.lang.String r4 = "webview_url"
            java.lang.Object r4 = r7.get(r4)     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L59
        L8c:
            boolean r7 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L59
            if (r7 == 0) goto L93
            goto L96
        L93:
            r2 = r4
            goto L96
        L95:
            r2 = r3
        L96:
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L59
            if (r4 != 0) goto La1
            android.net.Uri r2 = p740xc.AbstractC22967g.m72816g(r2)     // Catch: java.lang.Throwable -> L59
            goto La2
        La1:
            r2 = r3
        La2:
            if (r2 == 0) goto Lcc
            java.lang.String r4 = "utabtest"
            java.lang.String r2 = r2.getQueryParameter(r4)     // Catch: java.lang.Throwable -> L59
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L59
            if (r4 != 0) goto Lcc
            java.lang.String[] r2 = p551rc.AbstractC20737m.m66411c(r2)     // Catch: java.lang.Throwable -> L59
            if (r2 == 0) goto Lcc
            int r4 = r2.length     // Catch: java.lang.Throwable -> L59
            if (r4 <= 0) goto Lcc
            int r4 = r2.length     // Catch: java.lang.Throwable -> L59
            r7 = 0
        Lbb:
            if (r7 >= r4) goto Lcc
            r8 = r2[r7]     // Catch: java.lang.Throwable -> L59
            r6.add(r8)     // Catch: java.lang.Throwable -> L59
            int r7 = r7 + 1
            goto Lbb
        Lc5:
            java.lang.String r4 = r2.getMessage()
            p551rc.AbstractC20728d.m66351i(r5, r4, r2)
        Lcc:
            boolean r2 = r6.isEmpty()
            if (r2 != 0) goto Le0
            xc.a r3 = new xc.a
            r3.<init>()
            java.lang.String r2 = "."
            java.lang.String r2 = p551rc.AbstractC20739o.m66418f(r6, r2)
            r3.m72787b(r2)
        Le0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p740xc.C22964d.mo72789b(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.lang.String):xc.a");
    }

    @Override // p740xc.InterfaceC22963c
    /* renamed from: c */
    public void mo72790c(ExperimentActivateGroup experimentActivateGroup, C15094b c15094b) {
        if (experimentActivateGroup.getTrackIds() == null || experimentActivateGroup.getTrackIds().isEmpty()) {
            return;
        }
        for (String str : experimentActivateGroup.getTrackIds()) {
            Long experimentId = experimentActivateGroup.getExperimentId(str);
            if (experimentId == null || !C19089b.m61191i().m61192a().mo57150i(experimentId)) {
                Long experimentGroupId = experimentActivateGroup.getExperimentGroupId(str);
                if (experimentGroupId == null || !C19089b.m61191i().m61192a().mo57144c(experimentGroupId)) {
                    Integer num = (Integer) this.f68150i.get(str);
                    if (num == null) {
                        m72802o(str, 1, c15094b);
                        this.f68150i.put(str, 0);
                    } else {
                        this.f68150i.put(str, Integer.valueOf(num.intValue() + 1));
                    }
                }
            }
        }
    }

    @Override // p740xc.InterfaceC22963c
    /* renamed from: d */
    public boolean mo72791d(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            AbstractC20728d.m66355m("TrackServiceImpl", "服务端实验配置为空！");
            return false;
        }
        if (str.startsWith("{") || str.endsWith("}")) {
            try {
                str = new JSONObject(str).optString("dataTrack");
            } catch (Throwable th2) {
                AbstractC20728d.m66356n("TrackServiceImpl", "服务端实验配置格式不合法！内容=" + str, th2);
            }
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC20728d.m66355m("TrackServiceImpl", "服务端实验配置为空！");
            return false;
        }
        List list = (List) AbstractC20727c.m66339b(str, new b().getType());
        if (list == null || list.isEmpty()) {
            AbstractC20728d.m66355m("TrackServiceImpl", "服务端实验埋点规则格式非法！内容=" + str);
            return false;
        }
        List<ExperimentGroup> listM62279e = AbstractC19422a.m62279e(list, str);
        if (listM62279e == null || listM62279e.isEmpty()) {
            return true;
        }
        ExperimentActivateGroup experimentActivateGroup = new ExperimentActivateGroup();
        experimentActivateGroup.addGroups(listM62279e);
        mo72793f(experimentActivateGroup, obj);
        mo72790c(experimentActivateGroup, null);
        return true;
    }

    @Override // p740xc.InterfaceC22963c
    /* renamed from: e */
    public String mo72792e() {
        synchronized (this.f68147f) {
            try {
                if (this.f68146e.isEmpty()) {
                    return null;
                }
                HashSet hashSet = new HashSet();
                for (ExperimentTrack experimentTrack : this.f68146e) {
                    if (experimentTrack.getTrackId() != null) {
                        hashSet.add(experimentTrack.getTrackId().m72786a());
                    }
                }
                return AbstractC20739o.m66418f(hashSet, ".");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6  */
    @Override // p740xc.InterfaceC22963c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo72793f(com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentActivateGroup r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p740xc.C22964d.mo72793f(com.alibaba.ut.abtest.internal.bucketing.model.ExperimentActivateGroup, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    @Override // p740xc.InterfaceC22963c
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mo72794g(p740xc.C22961a r9, int r10, java.util.Map r11) {
        /*
            r8 = this;
            if (r11 == 0) goto L24
            java.lang.String r0 = "utparam-cnt"
            java.lang.Object r11 = r11.get(r0)
            java.lang.String r11 = (java.lang.String) r11
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto L24
            java.lang.String r10 = r8.m72796i(r11, r10)
            xc.d$a r11 = new xc.d$a
            r11.<init>()
            java.lang.reflect.Type r11 = r11.getType()
            java.lang.Object r10 = p551rc.AbstractC20727c.m66339b(r10, r11)
            java.util.Map r10 = (java.util.Map) r10
            goto L25
        L24:
            r10 = 0
        L25:
            java.lang.String r11 = "utabtest"
            if (r10 == 0) goto L7d
            java.lang.String r0 = r9.m72786a()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L82
            java.lang.Object r0 = r10.get(r11)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L82
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r2 = "."
            r1.append(r2)
            java.lang.String r3 = r9.m72786a()
            java.lang.String r4 = "\\."
            java.lang.String[] r3 = r3.split(r4)
            int r4 = r3.length
            r5 = 0
        L58:
            if (r5 >= r4) goto L6b
            r6 = r3[r5]
            boolean r7 = r0.contains(r6)
            if (r7 != 0) goto L68
            r1.append(r6)
            r1.append(r2)
        L68:
            int r5 = r5 + 1
            goto L58
        L6b:
            int r0 = r1.length()
            int r0 = r0 + (-1)
            java.lang.StringBuilder r0 = r1.deleteCharAt(r0)
            java.lang.String r0 = r0.toString()
            r9.m72787b(r0)
            goto L82
        L7d:
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
        L82:
            java.lang.String r0 = r9.m72786a()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L93
            java.lang.String r9 = r9.m72786a()
            r10.put(r11, r9)
        L93:
            java.lang.String r9 = p551rc.AbstractC20727c.m66342e(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p740xc.C22964d.mo72794g(xc.a, int, java.util.Map):java.lang.String");
    }

    /* renamed from: h */
    public final void m72795h(long j11, List list, C22961a c22961a, Object obj) {
        Iterator it;
        Set setSynchronizedSet;
        Object obj2 = obj;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ExperimentTrack experimentTrack = (ExperimentTrack) it2.next();
            if (experimentTrack != null) {
                if (experimentTrack.isAppScope()) {
                    experimentTrack.setTrackId(c22961a);
                    experimentTrack.setGroupId(j11);
                    synchronized (this.f68147f) {
                        this.f68146e.add(experimentTrack);
                    }
                }
                if (experimentTrack.getEventIds() == null || experimentTrack.getEventIds().length == 0 || experimentTrack.getPageNames() == null || experimentTrack.getPageNames().length == 0) {
                    return;
                }
                int[] eventIds = experimentTrack.getEventIds();
                int length = eventIds.length;
                int i11 = 0;
                while (i11 < length) {
                    int i12 = eventIds[i11];
                    String[] pageNames = experimentTrack.getPageNames();
                    int length2 = pageNames.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length2) {
                            it = it2;
                            break;
                        }
                        String str = pageNames[i13];
                        if (obj2 == null) {
                            it = it2;
                            setSynchronizedSet = (Set) this.f68143b.get(m72797j(i12, str));
                            if (setSynchronizedSet == null) {
                                setSynchronizedSet = Collections.synchronizedSet(new HashSet());
                                this.f68143b.put(m72797j(i12, str), setSynchronizedSet);
                            }
                        } else {
                            it = it2;
                            if (i12 == 2001) {
                                m72804q(c22961a, obj2);
                                break;
                            }
                            setSynchronizedSet = (Set) this.f68144c.m66364d(m72798k(i12, str, AbstractC20737m.m66410b(obj2)));
                            if (setSynchronizedSet == null) {
                                setSynchronizedSet = Collections.synchronizedSet(new HashSet());
                                this.f68144c.m66365e(m72798k(i12, str, AbstractC20737m.m66410b(obj)), setSynchronizedSet);
                            }
                        }
                        experimentTrack.setTrackId(c22961a);
                        experimentTrack.setGroupId(j11);
                        setSynchronizedSet.add(experimentTrack);
                        i13++;
                        obj2 = obj;
                        it2 = it;
                    }
                    i11++;
                    obj2 = obj;
                    it2 = it;
                }
                Iterator it3 = it2;
                String[] pageNames2 = experimentTrack.getPageNames();
                for (String str2 : pageNames2) {
                    Uri uriM72817h = AbstractC22967g.m72817h(str2, false);
                    if (uriM72817h != null && !TextUtils.isEmpty(uriM72817h.getScheme())) {
                        C22966f c22966f = new C22966f();
                        c22966f.m72808c(str2);
                        c22966f.m72809d(uriM72817h);
                        c22966f.m72807b(j11);
                        synchronized (this.f68152k) {
                            try {
                                String strM66417e = AbstractC20739o.m66417e(uriM72817h);
                                Set hashSet = (Set) this.f68145d.get(strM66417e);
                                if (hashSet == null) {
                                    hashSet = new HashSet();
                                    this.f68145d.put(strM66417e, hashSet);
                                }
                                hashSet.add(c22966f);
                            } finally {
                            }
                        }
                    }
                }
                obj2 = obj;
                it2 = it3;
            }
        }
    }

    /* renamed from: i */
    public final String m72796i(String str, int i11) {
        if (i11 != 2001) {
            return str;
        }
        try {
            return str.contains("aliabtest") ? URLDecoder.decode(str, OConstant.UTF_8) : str;
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: j */
    public final String m72797j(int i11, String str) {
        return i11 + "_" + str;
    }

    /* renamed from: k */
    public final String m72798k(int i11, String str, String str2) {
        return i11 + "_" + str + "_" + str2;
    }

    /* renamed from: l */
    public final Set m72799l(int i11, String str, String str2) {
        Set set = (Set) this.f68143b.get(m72797j(i11, str));
        return set == null ? (Set) this.f68144c.m66364d(m72798k(i11, str, str2)) : set;
    }

    /* renamed from: m */
    public final void m72800m() {
        int[] iArr = this.f68149h;
        if (iArr == null || iArr.length != this.f68148g.size()) {
            synchronized (this.f68151j) {
                try {
                    this.f68149h = new int[this.f68148g.size()];
                    Iterator it = this.f68148g.iterator();
                    int i11 = 0;
                    while (it.hasNext()) {
                        this.f68149h[i11] = ((Integer) it.next()).intValue();
                        i11++;
                    }
                } catch (Exception e11) {
                    AbstractC20728d.m66356n("TrackServiceImpl", e11.getMessage(), e11);
                    this.f68149h = new int[]{2001, 2101, SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM};
                }
            }
        }
    }

    /* renamed from: n */
    public final void m72801n(ExperimentTrack experimentTrack) {
        if (experimentTrack.isAppScope()) {
            synchronized (this.f68147f) {
                this.f68146e.remove(experimentTrack);
            }
        }
        for (Set set : this.f68143b.values()) {
            if (set != null && !set.isEmpty()) {
                set.remove(experimentTrack);
            }
        }
        if (experimentTrack.getGroupId() > 0) {
            synchronized (this.f68152k) {
                try {
                    for (Set set2 : this.f68145d.values()) {
                        if (set2 != null && !set2.isEmpty()) {
                            Iterator it = set2.iterator();
                            while (it.hasNext()) {
                                C22966f c22966f = (C22966f) it.next();
                                if (c22966f != null && c22966f.m72806a() == experimentTrack.getGroupId()) {
                                    it.remove();
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: o */
    public void m72802o(String str, int i11, C15094b c15094b) {
        UTHitBuilders.UTHitBuilder uTHitBuilder = new UTHitBuilders.UTHitBuilder();
        uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_EVENT_ID, "1022");
        uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG1, "enter");
        uTHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARG2, "version=1.4.0.1,id=" + str);
        UTAnalytics.getInstance().getDefaultTracker().send(uTHitBuilder.build());
    }

    /* renamed from: p */
    public void m72803p() {
        String strMo72792e = mo72792e();
        if (TextUtils.isEmpty(strMo72792e)) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("aliab", strMo72792e);
        try {
            AbstractC23168a.m73443i("aliab", strMo72792e);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    public final void m72804q(C22961a c22961a, Object obj) {
        String strMo72794g = C19089b.m61191i().m61203m().mo72794g(c22961a, 2001, UTAnalytics.getInstance().getDefaultTracker().getPageProperties(obj));
        UTAnalytics.getInstance().getDefaultTracker().updatePageUtparam(obj, strMo72794g);
        UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(strMo72794g);
    }
}
