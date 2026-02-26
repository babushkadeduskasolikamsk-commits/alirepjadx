package com.p129ut.mini;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.p129ut.mini.UTPageHitHelper;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p129ut.mini.internal.UTTeamWork;
import com.taobao.ju.track.JTrack;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;

/* loaded from: classes5.dex */
public class UTHybridHelper {
    private static final String TAG = "UTHybridHelper";
    private static UTHybridHelper s_instance = new UTHybridHelper();

    private String _getPageEventObjectCacheKey(Object obj) {
        return (obj instanceof String ? (String) obj : obj.getClass().getSimpleName()) + obj.hashCode();
    }

    private String getH5PageName(String str, String str2) {
        if (str != null && !AbstractC17472v.m57098f(str)) {
            return str;
        }
        if (AbstractC17472v.m57098f(str2)) {
            return "";
        }
        int iIndexOf = str2.indexOf(WVUtils.URL_DATA_CHAR);
        return iIndexOf == -1 ? str2 : str2.substring(0, iIndexOf);
    }

    public static UTHybridHelper getInstance() {
        return s_instance;
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, Map<String, String> map2) {
        return getUTPageStateObjectSpmMap(obj, map, str, "", map2, false);
    }

    private void h5Ctrl(String str, Date date, Map<String, String> map) throws IllegalAccessException, InstantiationException, NumberFormatException {
        int i11;
        try {
            i11 = Integer.parseInt(str);
        } catch (Throwable unused) {
            i11 = -1;
        }
        if (i11 == -1 || map == null || map.size() == 0) {
            return;
        }
        String h5PageName = getH5PageName(map.get("urlpagename"), map.get("url"));
        if (h5PageName == null || AbstractC17472v.m57098f(h5PageName)) {
            AbstractC17461k.m57056m("h5Ctrl", "pageName is null,return");
            return;
        }
        String str2 = map.get("logkey");
        if (str2 == null || AbstractC17472v.m57098f(str2)) {
            AbstractC17461k.m57056m("h5Ctrl", "logkey is null,return");
            return;
        }
        String str3 = map.get("utjstype");
        map.remove("utjstype");
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(h5PageName, i11, str2, null, null, (str3 == null || str3.equals("0")) ? h5CtrlParseArgsWithAplus(map) : str3.equals("1") ? h5CtrlParseArgsWithOutAplus(map) : null);
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            AbstractC17461k.m57052i("h5Ctrl event error", "Fatal Error,must call setRequestAuthentication method first.");
        }
    }

    private void h5Ctrl2(Map<String, String> map) throws IllegalAccessException, InstantiationException, NumberFormatException {
        int i11;
        if (map == null || map.size() == 0) {
            return;
        }
        try {
            i11 = Integer.parseInt(map.remove("funcId"));
        } catch (Throwable unused) {
            i11 = -1;
        }
        if (i11 == -1) {
            return;
        }
        String strRemove = map.remove("url");
        if (strRemove == null || AbstractC17472v.m57098f(strRemove)) {
            AbstractC17461k.m57056m("h5Ctrl", "pageName is null,return");
            return;
        }
        String strRemove2 = map.remove("logkey");
        if (strRemove2 == null || AbstractC17472v.m57098f(strRemove2)) {
            AbstractC17461k.m57056m("h5Ctrl", "logkey is null,return");
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(strRemove, i11, strRemove2, null, null, map);
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            AbstractC17461k.m57052i("h5Ctrl event error", "Fatal Error,must call setRequestAuthentication method first.");
        }
    }

    private Map<String, String> h5CtrlParseArgsWithAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("logkeyargs");
        if (str == null) {
            str = "";
        }
        map2.put("_lka", str);
        String str2 = map.get("cna");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_cna", str2);
        String str3 = map.get("extendargs");
        map2.put("_h5ea", str3 != null ? str3 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    private Map<String, String> h5CtrlParseArgsWithOutAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("extendargs");
        if (str == null) {
            str = "";
        }
        map2.put("_h5ea", str);
        map2.put("_ish5", "1");
        return map2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:12|(1:22)(2:17|(1:19)(12:21|23|(1:25)(1:26)|27|(4:29|(1:33)|34|(1:36))|51|37|(1:39)|43|(1:45)(1:46)|47|48))|20|23|(0)(0)|27|(0)|51|37|(0)|43|(0)(0)|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ba, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bb, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4 A[Catch: Exception -> 0x00ba, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ba, blocks: (B:37:0x00a2, B:39:0x00b4), top: B:51:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h5Page(java.util.Date r12, java.util.Map<java.lang.String, java.lang.String> r13, java.lang.Object r14) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r11 = this;
            p326j9.AbstractC17461k.m57047d()
            if (r13 == 0) goto Lf3
            int r12 = r13.size()
            if (r12 != 0) goto Ld
            goto Lf3
        Ld:
            java.lang.String r12 = "urlpagename"
            java.lang.Object r12 = r13.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r0 = "url"
            java.lang.Object r0 = r13.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = r11.getH5PageName(r12, r0)
            r12 = 0
            r8 = 1
            if (r2 == 0) goto Le8
            boolean r1 = p326j9.AbstractC17472v.m57098f(r2)
            if (r1 == 0) goto L2d
            goto Le8
        L2d:
            java.lang.String r1 = "utjstype"
            java.lang.Object r3 = r13.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            r13.remove(r1)
            r9 = 0
            if (r3 == 0) goto L54
            java.lang.String r1 = "0"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L44
            goto L54
        L44:
            java.lang.String r1 = "1"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L52
            java.util.Map r1 = r11.h5PageParseArgsWithOutAplus(r13)
        L50:
            r7 = r1
            goto L59
        L52:
            r7 = r9
            goto L59
        L54:
            java.util.Map r1 = r11.h5PageParseArgsWithAplus(r13)
            goto L50
        L59:
            com.ut.mini.UTPageHitHelper r1 = com.p129ut.mini.UTPageHitHelper.getInstance()
            boolean r1 = r1.isH52001(r14)
            r10 = 2001(0x7d1, float:2.804E-42)
            if (r1 == 0) goto L68
            r3 = 2001(0x7d1, float:2.804E-42)
            goto L6c
        L68:
            r1 = 2006(0x7d6, float:2.811E-42)
            r3 = 2006(0x7d6, float:2.811E-42)
        L6c:
            com.ut.mini.UTVariables r1 = com.p129ut.mini.UTVariables.getInstance()
            java.lang.String r4 = r1.getRefPage()
            com.ut.mini.internal.UTOriginalCustomHitBuilder r1 = new com.ut.mini.internal.UTOriginalCustomHitBuilder
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            if (r10 != r3) goto La2
            com.ut.mini.UTVariables r4 = com.p129ut.mini.UTVariables.getInstance()
            r4.setRefPage(r2)
            com.ut.mini.UTPageHitHelper r2 = com.p129ut.mini.UTPageHitHelper.getInstance()
            java.util.Map r2 = r2.getNextPageProperties(r14)
            if (r2 == 0) goto L97
            int r4 = r2.size()
            if (r4 <= 0) goto L97
            r1.setProperties(r2)
        L97:
            boolean r4 = r14 instanceof android.app.Activity
            if (r4 == 0) goto La2
            java.util.Map r13 = r11.getUTPageStateObjectSpmMap(r14, r13, r0, r2)
            r1.setProperties(r13)
        La2:
            z8.q r13 = p808z8.C23366q.m73978e()     // Catch: java.lang.Exception -> Lba
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> Lba
            java.lang.String r13 = r13.m73983f(r0, r9)     // Catch: java.lang.Exception -> Lba
            boolean r0 = p326j9.AbstractC17472v.m57098f(r13)     // Catch: java.lang.Exception -> Lba
            if (r0 != 0) goto Lbf
            java.lang.String r0 = "_tpk"
            r1.setProperty(r0, r13)     // Catch: java.lang.Exception -> Lba
            goto Lbf
        Lba:
            r0 = move-exception
            r13 = r0
            r13.printStackTrace()
        Lbf:
            com.ut.mini.UTAnalytics r13 = com.p129ut.mini.UTAnalytics.getInstance()
            com.ut.mini.UTTracker r13 = r13.getDefaultTracker()
            if (r13 == 0) goto Ld5
            java.util.Map r12 = r1.build()
            java.util.Map r12 = com.p129ut.mini.UTPvidHelper.processH5PagePvid(r3, r12)
            r13.send(r12)
            goto Le0
        Ld5:
            java.lang.Object[] r13 = new java.lang.Object[r8]
            java.lang.String r0 = "Fatal Error,must call setRequestAuthentication method first."
            r13[r12] = r0
            java.lang.String r12 = "h5Page event error"
            p326j9.AbstractC17461k.m57052i(r12, r13)
        Le0:
            com.ut.mini.UTPageHitHelper r12 = com.p129ut.mini.UTPageHitHelper.getInstance()
            r12.setH5Called(r14)
            return
        Le8:
            java.lang.Object[] r13 = new java.lang.Object[r8]
            java.lang.String r14 = "pageName is null,return"
            r13[r12] = r14
            java.lang.String r12 = "h5Page"
            p326j9.AbstractC17461k.m57052i(r12, r13)
        Lf3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p129ut.mini.UTHybridHelper.h5Page(java.util.Date, java.util.Map, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h5Page2(java.util.Map<java.lang.String, java.lang.String> r14, java.lang.Object r15) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p129ut.mini.UTHybridHelper.h5Page2(java.util.Map, java.lang.Object):void");
    }

    private Map<String, String> h5PageParseArgsWithAplus(Map<String, String> map) {
        Map argsMap;
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("url");
        map2.put("_h5url", str == null ? "" : str);
        if (str != null) {
            try {
                int iIndexOf = str.indexOf(63);
                if (iIndexOf > 0 && (argsMap = JTrack.Page.getArgsMap(str.substring(0, iIndexOf), Uri.parse(str))) != null) {
                    map2.putAll(argsMap);
                }
            } catch (Throwable unused) {
            }
        }
        if (str != null) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("spm");
            if (queryParameter == null || AbstractC17472v.m57098f(queryParameter)) {
                map2.put("spm", "0.0.0.0");
            } else {
                map2.put("spm", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("scm");
            if (queryParameter2 != null && !AbstractC17472v.m57098f(queryParameter2)) {
                map2.put("scm", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("pg1stepk");
            if (queryParameter3 != null && !AbstractC17472v.m57098f(queryParameter3)) {
                map2.put("pg1stepk", queryParameter3);
            }
            if (!AbstractC17472v.m57098f(uri.getQueryParameter("point"))) {
                map2.put("issb", "1");
            }
        } else {
            map2.put("spm", "0.0.0.0");
        }
        String str2 = map.get("spmcnt");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_spmcnt", str2);
        String str3 = map.get("spmpre");
        if (str3 == null) {
            str3 = "";
        }
        map2.put("_spmpre", str3);
        String str4 = map.get("lzsid");
        if (str4 == null) {
            str4 = "";
        }
        map2.put("_lzsid", str4);
        String str5 = map.get("extendargs");
        if (str5 == null) {
            str5 = "";
        }
        map2.put("_h5ea", str5);
        String str6 = map.get("cna");
        map2.put("_cna", str6 != null ? str6 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    private Map<String, String> h5PageParseArgsWithOutAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("url");
        if (str == null) {
            str = "";
        }
        map2.put("_h5url", str);
        String str2 = map.get("extendargs");
        map2.put("_h5ea", str2 != null ? str2 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    public void h5UT(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException, NumberFormatException {
        AbstractC17461k.m57049f(TAG, "h5UT view", obj);
        if (map == null || map.size() == 0) {
            AbstractC17461k.m57052i("h5UT", "dataMap is empty");
            return;
        }
        String str = map.get("functype");
        if (str == null) {
            AbstractC17461k.m57052i("h5UT", "funcType is null");
            return;
        }
        String str2 = map.get("utjstype");
        if (str2 != null && !str2.equals("0") && !str2.equals("1")) {
            AbstractC17461k.m57052i("h5UT", "utjstype should be 1 or 0 or null");
            return;
        }
        map.remove("functype");
        Date date = new Date();
        if (!str.equals("2001")) {
            h5Ctrl(str, date, map);
        } else {
            h5Page(date, map, obj);
            UTTeamWork.getInstance().dispatchH5JSCall(obj, map);
        }
    }

    public void h5UT2(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException, NumberFormatException {
        AbstractC17461k.m57049f(TAG, "h5UT2 view", obj);
        if (map == null || map.size() == 0) {
            AbstractC17461k.m57052i("h5UT", "dataMap is empty");
            return;
        }
        String strRemove = map.remove("functype");
        if (strRemove == null) {
            AbstractC17461k.m57052i("h5UT", "funcType is null");
            return;
        }
        if (strRemove.equals("page")) {
            map.remove("funcId");
            h5Page2(map, obj);
            UTTeamWork.getInstance().dispatchH5JSCall(obj, map);
        } else if (strRemove.equals("ctrl")) {
            h5Ctrl2(map);
        }
    }

    public void setH5Url(String str) {
        UTAnalytics.getInstance().getDefaultTracker().setH5Url(str);
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, String str2, Map<String, String> map2) {
        return getUTPageStateObjectSpmMap(obj, map, str, str2, map2, true);
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, String str2, Map<String, String> map2, boolean z11) {
        String str3;
        String str4;
        String str5;
        String strRefreshUtParam;
        String queryParameter;
        String queryParameter2;
        boolean z12;
        String str6;
        Object obj2;
        String str7;
        String str8;
        String str9;
        String str10;
        UTPageHitHelper.UTPageStateObject orNewUTPageStateObject = UTPageHitHelper.getInstance().getOrNewUTPageStateObject(obj);
        String queryParameter3 = null;
        if (orNewUTPageStateObject == null) {
            return null;
        }
        if (map2 != null) {
            str3 = map2.get("utparam-url");
            str4 = map2.get("utparam-cnt");
        } else {
            str3 = "";
            str4 = "";
        }
        if (z11) {
            String str11 = map.get("spm-cnt");
            strRefreshUtParam = map.get("utparam-cnt");
            queryParameter = map.get("spm-url");
            queryParameter2 = map.get("utparam-url");
            String queryParameter4 = map.get("scm");
            try {
                if (!TextUtils.isEmpty(str2)) {
                    Uri uri = Uri.parse(str2);
                    if (TextUtils.isEmpty(queryParameter)) {
                        queryParameter = uri.getQueryParameter("spm");
                    }
                    if (TextUtils.isEmpty(queryParameter2)) {
                        queryParameter2 = uri.getQueryParameter("utparam");
                    }
                    if (TextUtils.isEmpty(queryParameter4)) {
                        queryParameter4 = uri.getQueryParameter("scm");
                    }
                }
            } catch (Exception unused) {
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    Uri uri2 = Uri.parse(str);
                    if (TextUtils.isEmpty(queryParameter)) {
                        queryParameter = uri2.getQueryParameter("spm");
                    }
                    if (TextUtils.isEmpty(queryParameter2)) {
                        queryParameter2 = uri2.getQueryParameter("utparam");
                    }
                    if (TextUtils.isEmpty(queryParameter4)) {
                        queryParameter4 = uri2.getQueryParameter("scm");
                    }
                }
            } catch (Exception unused2) {
            }
            str5 = str11;
            queryParameter3 = queryParameter4;
        } else {
            str5 = map.get("spmcnt");
            strRefreshUtParam = map.get("utparamcnt");
            try {
                Uri uri3 = Uri.parse(str);
                String queryParameter5 = uri3.getQueryParameter("spm");
                try {
                    queryParameter2 = uri3.getQueryParameter("utparam");
                    try {
                        queryParameter3 = uri3.getQueryParameter("scm");
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                    queryParameter2 = null;
                }
                queryParameter = queryParameter5;
            } catch (Exception unused5) {
                queryParameter = null;
                queryParameter2 = null;
            }
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mSpmUrl)) {
            orNewUTPageStateObject.mSpmUrl = queryParameter;
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mUtparamUrl)) {
            orNewUTPageStateObject.mUtparamUrl = queryParameter2;
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mScmUrl)) {
            orNewUTPageStateObject.mScmUrl = queryParameter3;
        }
        if (orNewUTPageStateObject.mIsH5Page) {
            z12 = true;
        } else {
            orNewUTPageStateObject.mSpmCnt = str5;
            orNewUTPageStateObject.mSpmUrl = queryParameter;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                orNewUTPageStateObject.mSpmPre = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
            }
            orNewUTPageStateObject.mScmUrl = queryParameter3;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                orNewUTPageStateObject.mScmPre = UTPageHitHelper.getInstance().getLastCacheKeyScmUrl();
            }
            orNewUTPageStateObject.mIsBack = true;
            strRefreshUtParam = UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam, str4);
            orNewUTPageStateObject.mUtparamCnt = strRefreshUtParam;
            queryParameter2 = UTPageHitHelper.getInstance().refreshUtParam(UTPageHitHelper.getInstance().refreshUtParam(queryParameter2, str3), UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt());
            orNewUTPageStateObject.mUtparamUrl = queryParameter2;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKeyUtParam())) {
                orNewUTPageStateObject.mUtparamPre = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
            }
            UTPageHitHelper.getInstance().setLastCacheKey(_getPageEventObjectCacheKey(obj));
            UTPageHitHelper.getInstance().setLastCacheKeySpmUrl(queryParameter);
            UTPageHitHelper.getInstance().setLastCacheKeyScmUrl(queryParameter3);
            UTPageHitHelper.getInstance().setLastCacheKeyUtParam(queryParameter2);
            UTPageHitHelper.getInstance().setLastCacheKeyUtParamCnt(strRefreshUtParam);
            z12 = true;
            AbstractC17461k.m57049f("h5Page", "mLastCacheKey:" + UTPageHitHelper.getInstance().getLastCacheKey() + ",mLastCacheKeySpmUrl:" + UTPageHitHelper.getInstance().getLastCacheKeySpmUrl() + ",mLastCacheKeyUtParam:" + UTPageHitHelper.getInstance().getLastCacheKeyUtParam() + ",mLastCacheKeyUtParamCnt:" + UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("UTHybridHelper lPageStateObject:");
            sb2.append(orNewUTPageStateObject.getPageStatMap(false).toString());
            AbstractC17461k.m57049f("h5Page", sb2.toString());
        }
        orNewUTPageStateObject.mIsH5Page = z12;
        String str12 = queryParameter2;
        if (z11) {
            str7 = strRefreshUtParam;
            str8 = map.get("spm-pre");
            str6 = queryParameter3;
            StringBuilder sb3 = new StringBuilder();
            obj2 = "scm";
            sb3.append("UTHybridHelper spm-pre:");
            sb3.append(str8);
            AbstractC17461k.m57049f("h5Page", sb3.toString());
            if (TextUtils.isEmpty(str8)) {
                str8 = orNewUTPageStateObject.mSpmPre;
                AbstractC17461k.m57049f("h5Page", "UTHybridHelper mSpmPre:" + str8);
            }
            String str13 = map.get("scm-pre");
            AbstractC17461k.m57049f("h5Page", "UTHybridHelper scm-pre:" + str13);
            if (TextUtils.isEmpty(str13)) {
                str9 = orNewUTPageStateObject.mScmPre;
                AbstractC17461k.m57049f("h5Page", "UTHybridHelper mScmPre:" + str9);
            } else {
                str9 = str13;
            }
            str10 = map.get("utparam-pre");
            AbstractC17461k.m57049f("h5Page", "UTHybridHelper utparam-pre:" + str10);
            if (TextUtils.isEmpty(str10)) {
                str10 = orNewUTPageStateObject.mUtparamPre;
                AbstractC17461k.m57049f("h5Page", "UTHybridHelper mUtparamPre:" + str10);
            }
        } else {
            str6 = queryParameter3;
            obj2 = "scm";
            str7 = strRefreshUtParam;
            String str14 = map.get("spmpre");
            AbstractC17461k.m57049f("h5Page", "UTHybridHelper _spmpre:" + str14);
            if (TextUtils.isEmpty(str14)) {
                String str15 = orNewUTPageStateObject.mSpmPre;
                AbstractC17461k.m57049f("h5Page", "UTHybridHelper mSpmPre:" + str15);
                str8 = str15;
            } else {
                str8 = str14;
            }
            String str16 = map.get("scmpre");
            AbstractC17461k.m57049f("h5Page", "UTHybridHelper _scmpre:" + str16);
            if (TextUtils.isEmpty(str16)) {
                str9 = orNewUTPageStateObject.mScmPre;
                AbstractC17461k.m57049f("h5Page", "UTHybridHelper mScmPre:" + str9);
            } else {
                str9 = str16;
            }
            str10 = map.get("utparampre");
            AbstractC17461k.m57049f("h5Page", "UTHybridHelper _utparampre:" + str10);
            if (TextUtils.isEmpty(str10)) {
                str10 = orNewUTPageStateObject.mUtparamPre;
                AbstractC17461k.m57049f("h5Page", "UTHybridHelper mUtparamPre:" + str10);
            }
        }
        HashMap map3 = new HashMap();
        if (!TextUtils.isEmpty(str5)) {
            map3.put("spm-cnt", str5);
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            map3.put("spm-url", queryParameter);
        }
        if (!TextUtils.isEmpty(str8)) {
            map3.put("spm-pre", str8);
        }
        if (!TextUtils.isEmpty(str6)) {
            map3.put(obj2, str6);
        }
        if (!TextUtils.isEmpty(str9)) {
            map3.put("scm-pre", str9);
        }
        if (!TextUtils.isEmpty(str7)) {
            map3.put("utparam-cnt", str7);
        }
        if (!TextUtils.isEmpty(str12)) {
            map3.put("utparam-url", str12);
        }
        if (!TextUtils.isEmpty(str10)) {
            map3.put("utparam-pre", str10);
        }
        return map3;
    }
}
