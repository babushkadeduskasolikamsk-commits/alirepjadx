package com.taobao.statistic;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.alibaba.analytics.core.model.LogField;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTConstants;
import com.p129ut.mini.UTHitBuilders;
import com.p129ut.mini.UTHybridHelper;
import com.p129ut.mini.UTPageHitHelper;
import com.p129ut.mini.UTTracker;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p129ut.mini.internal.UTTeamWork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import org.json.JSONException;
import org.json.JSONObject;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17463m;
import p326j9.AbstractC17472v;

@Deprecated
/* loaded from: classes5.dex */
public class TBS {

    /* loaded from: classes.dex */
    public static class Adv {
        public static void ctrlClicked(String str, EnumC12977CT enumC12977CT, String str2, String... strArr) {
            Page._commitCtrlEvent(str, 2101, enumC12977CT, str2, 0, strArr);
        }

        public static void ctrlClickedOnPage(String str, EnumC12977CT enumC12977CT, String str2, String... strArr) {
            Page._commitCtrlEvent(str, 2101, enumC12977CT, str2, 0, strArr);
        }

        public static void ctrlLongClicked(String str, EnumC12977CT enumC12977CT, String str2, String... strArr) {
            Page._commitCtrlEvent(str, 2103, enumC12977CT, str2, 0, strArr);
        }

        public static void ctrlLongClickedOnPage(String str, EnumC12977CT enumC12977CT, String str2, String... strArr) {
            Page._commitCtrlEvent(str, 2103, enumC12977CT, str2, 0, strArr);
        }

        @Deprecated
        public static void destroy(String str, String... strArr) {
        }

        @Deprecated
        public static void easyTraceEnter(String str, boolean z11, String... strArr) {
        }

        @Deprecated
        public static void easyTraceInternalCtrlClick(String str, String str2, String... strArr) {
        }

        @Deprecated
        public static void easyTraceLeave(String str, boolean z11, String... strArr) {
        }

        @Deprecated
        public static void enter(String str, String... strArr) {
        }

        @Deprecated
        public static void enterWithPageName(String str, String str2, String... strArr) {
        }

        @Deprecated
        public static String getUtsid() {
            return UTTeamWork.getInstance().getUtsid();
        }

        public static void itemSelected(String str, EnumC12977CT enumC12977CT, String str2, int i11, String... strArr) {
            Page._commitCtrlEvent(str, 2102, enumC12977CT, str2, i11, strArr);
        }

        public static void itemSelectedOnPage(String str, EnumC12977CT enumC12977CT, String str2, int i11, String... strArr) {
            Page._commitCtrlEvent(str, 2102, enumC12977CT, str2, i11, strArr);
        }

        @Deprecated
        public static void keepKvs(String str, String... strArr) {
        }

        @Deprecated
        public static void leave(String str, String... strArr) {
        }

        @Deprecated
        public static void onCaughException(Throwable th2) {
        }

        @Deprecated
        public static void putKvs(String str, Object obj) {
        }

        @Deprecated
        public static void turnOffLogFriendly() {
        }

        @Deprecated
        public static void unKeepKvs(String str, String... strArr) {
        }

        @Deprecated
        public void forceUpload() {
        }

        public static void ctrlClicked(EnumC12977CT enumC12977CT, String str, String... strArr) {
            Page._commitCtrlEvent(null, 2101, enumC12977CT, str, 0, strArr);
        }

        public static void ctrlClickedOnPage(String str, EnumC12977CT enumC12977CT, String str2) {
            Page._commitCtrlEvent(str, 2101, enumC12977CT, str2, 0, new String[0]);
        }

        public static void ctrlLongClicked(EnumC12977CT enumC12977CT, String str, String... strArr) {
            Page._commitCtrlEvent(null, 2103, enumC12977CT, str, 0, strArr);
        }

        public static void ctrlLongClickedOnPage(String str, EnumC12977CT enumC12977CT, String str2) {
            Page._commitCtrlEvent(str, 2103, enumC12977CT, str2, 0, new String[0]);
        }

        public static void itemSelected(EnumC12977CT enumC12977CT, String str, int i11, String... strArr) {
            Page._commitCtrlEvent(null, 2102, enumC12977CT, str, i11, strArr);
        }

        public static void itemSelectedOnPage(String str, EnumC12977CT enumC12977CT, String str2, int i11) {
            Page._commitCtrlEvent(str, 2103, enumC12977CT, str2, i11, new String[0]);
        }

        public static void ctrlClicked(String str, EnumC12977CT enumC12977CT, String str2) {
            Page._commitCtrlEvent(str, 2101, enumC12977CT, str2, 0, new String[0]);
        }

        public static void ctrlLongClicked(String str, EnumC12977CT enumC12977CT, String str2) {
            Page._commitCtrlEvent(str, 2103, enumC12977CT, str2, 0, new String[0]);
        }

        public static void itemSelected(String str, EnumC12977CT enumC12977CT, String str2, int i11) {
            Page._commitCtrlEvent(str, 2102, enumC12977CT, str2, i11, new String[0]);
        }
    }

    public static class CrashHandler {

        public interface OnCrashCaughtListener {
            Arg OnCrashCaught(Thread thread, Throwable th2, Arg arg);
        }

        public interface OnDaemonThreadCrashCaughtListener {
            void OnDaemonThreadCrashCaught(Thread thread);
        }

        @Deprecated
        public static void disableEffect() {
        }

        @Deprecated
        public static void removeDaemonCrashCaughtListener(String str) {
        }

        @Deprecated
        public static void setContinueWhenDaemonThreadUncaughException() {
        }

        @Deprecated
        public static void setOnCrashCaughtListener(OnCrashCaughtListener onCrashCaughtListener) {
        }

        @Deprecated
        public static void setOnDaemonCrashCaughtListener(OnDaemonThreadCrashCaughtListener onDaemonThreadCrashCaughtListener) {
        }

        @Deprecated
        public static void setSubmitToSystemFlag() {
        }

        @Deprecated
        public static void setToastStyle(int i11, String str) {
        }

        @Deprecated
        public static void turnOff() {
        }

        @Deprecated
        public static void withRestart(Activity activity, int i11, int i12) {
        }

        @Deprecated
        public static void setOnDaemonCrashCaughtListener(String str, OnDaemonThreadCrashCaughtListener onDaemonThreadCrashCaughtListener) {
        }
    }

    public static class DelayEventObject {
        private long mTimestamp = 0;
        private Properties mProperties = null;
        private String mBeginOrEnd = "begin";

        public Properties getProperties() {
            return this.mProperties;
        }

        public long getTimestamp() {
            return this.mTimestamp;
        }

        public boolean isBegin() {
            return this.mBeginOrEnd.equals("begin");
        }

        public void setBegin() {
            this.mBeginOrEnd = "begin";
        }

        public void setEnd() {
            this.mBeginOrEnd = "end";
        }

        public void setProperties(Properties properties) {
            this.mProperties = properties;
        }

        public void setTimestamp(long j11) {
            this.mTimestamp = j11;
        }
    }

    public static class EasyTrace {
        @Deprecated
        public static void easyTraceCtrlClickManual(View view, String str, String... strArr) {
        }

        public static void easyTraceEnterManual(Activity activity, String str) {
            UTAnalytics.getInstance().getDefaultTracker().pageAppear(activity);
            UTAnalytics.getInstance().getDefaultTracker().updatePageName(activity, str);
        }

        @TargetApi(11)
        public static void easyTraceFragmentEnterManual(Fragment fragment) {
            UTAnalytics.getInstance().getDefaultTracker().pageAppear(fragment);
        }

        @TargetApi(11)
        public static void easyTraceFragmentLeaveManual(Fragment fragment) {
            UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(fragment);
        }

        public static void easyTraceFragmentV4EnterManual(androidx.fragment.app.Fragment fragment) {
            UTAnalytics.getInstance().getDefaultTracker().pageAppear(fragment);
        }

        public static void easyTraceFragmentV4LeaveManual(androidx.fragment.app.Fragment fragment) {
            UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(fragment);
        }

        public static void easyTraceLeaveManual(Activity activity, String str) {
            UTAnalytics.getInstance().getDefaultTracker().updatePageName(activity, str);
            UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(activity);
        }

        @Deprecated
        public static void easyTraceUpdatePageNameManual(String str, String str2) {
        }

        @Deprecated
        public static Runtime getUserTrackRuntime() {
            return null;
        }

        @Deprecated
        public static void updateEasyTraceActivityProperties(Activity activity, Properties properties) {
            if (UTAnalytics.getInstance().getDefaultTracker() != null) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(activity, AbstractC17463m.m57068b(properties));
            }
        }

        @Deprecated
        public static void updateEasyTraceActivityPropertiesManual(Activity activity, String str, Properties properties) {
            UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(activity, AbstractC17463m.m57068b(properties));
            UTAnalytics.getInstance().getDefaultTracker().updatePageName(activity, str);
        }

        @TargetApi(11)
        public static void updateEasyTraceFragmentProperties(Fragment fragment, Properties properties) {
            UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(fragment, AbstractC17463m.m57068b(properties));
        }

        @Deprecated
        public static void updateEasyTraceFragmentV4Properties(androidx.fragment.app.Fragment fragment, Properties properties) {
            UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(fragment, AbstractC17463m.m57068b(properties));
        }

        @Deprecated
        public static void easyTraceCtrlClickManual(View view, String... strArr) {
        }

        public static void easyTraceUpdatePageNameManual(Activity activity, String str) {
            UTAnalytics.getInstance().getDefaultTracker().updatePageName(activity, str);
        }
    }

    public static class Network {
        @Deprecated
        public static void download(String str, String str2, long j11, long j12, String str3, String str4, boolean z11) {
        }

        @Deprecated
        public static void pushArrive(String str) {
        }

        @Deprecated
        public static void pushDisplay(String str) {
        }

        @Deprecated
        public static void pushView(String str) {
        }

        @Deprecated
        public static void searchKeyword(String str, String str2) {
        }

        @Deprecated
        public static void updateUTCookie(String str, Map<String, String> map) {
        }

        @Deprecated
        public static void updateUTSIDToCookie(String str) {
        }

        @Deprecated
        public static void weiboShare(String str, String str2) {
        }

        @Deprecated
        public static void download(String str, String str2, long j11, long j12, boolean z11) {
        }
    }

    @Deprecated
    public interface OnInitFinishListener {
        void onFinish(int i11);
    }

    /* loaded from: classes.dex */
    public static class Page {
        private static String _calControlName(String str, EnumC12977CT enumC12977CT, String str2) {
            if (str == null || str2 == null) {
                return null;
            }
            if (!str.startsWith("Page_")) {
                str = "Page_" + str;
            }
            return str + "_" + enumC12977CT.toString() + "-" + str2;
        }

        private static String _calPageName(String str) {
            if (str == null || str.startsWith("Page_")) {
                return str;
            }
            return "Page_" + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void _commitCtrlEvent(String str, int i11, EnumC12977CT enumC12977CT, String str2, int i12, String... strArr) {
            String str_getCurPageName = str == null ? _getCurPageName() : _calPageName(str);
            if (AbstractC17472v.m57098f(str_getCurPageName)) {
                return;
            }
            String str_calControlName = _calControlName(str_getCurPageName, enumC12977CT, str2);
            if (AbstractC17472v.m57098f(str_calControlName)) {
                return;
            }
            String str_convertStringAToKVSString = Ext._convertStringAToKVSString(strArr);
            HashMap map = new HashMap();
            map.put(LogField.PAGE.toString(), str_getCurPageName);
            map.put(LogField.EVENTID.toString(), "" + i11);
            map.put(LogField.ARG1.toString(), str_calControlName);
            map.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, "yes");
            if (i11 == 2102) {
                map.put(LogField.ARG3.toString(), "" + i12);
            }
            if (str_convertStringAToKVSString != null) {
                map.put(LogField.ARGS.toString(), str_convertStringAToKVSString);
            }
            UTAnalytics.getInstance().getDefaultTracker().send(map);
        }

        private static String _getCurPageName() {
            String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
            if (currentPageName == null || currentPageName.startsWith("Page_")) {
                return currentPageName;
            }
            return "Page_" + currentPageName;
        }

        public static void buttonClicked(String str) {
            ctrlClicked(EnumC12977CT.Button, str);
        }

        @Deprecated
        public static void create(String str) {
        }

        public static void ctrlClicked(EnumC12977CT enumC12977CT, String str) {
            _commitCtrlEvent(null, 2101, enumC12977CT, str, 0, new String[0]);
        }

        public static void ctrlLongClicked(EnumC12977CT enumC12977CT, String str) {
            _commitCtrlEvent(null, 2103, enumC12977CT, str, 0, new String[0]);
        }

        @Deprecated
        public static void destroy(String str) {
        }

        @Deprecated
        public static void enter(String str) {
        }

        @Deprecated
        public static void enterWithPageName(String str, String str2) {
        }

        @Deprecated
        public static void goBack() {
        }

        public static void itemSelected(EnumC12977CT enumC12977CT, String str, int i11) {
            _commitCtrlEvent(null, 2102, enumC12977CT, str, i11, new String[0]);
        }

        @Deprecated
        public static void leave(String str) {
        }

        @Deprecated
        public static void updatePageName(String str, String str2) {
        }

        @Deprecated
        public static void updatePageProperties(String str, Properties properties) {
        }

        @Deprecated
        public static void create(String str, String str2) {
        }
    }

    @Deprecated
    public static synchronized String getSharedProperty(String str) {
        return null;
    }

    @Deprecated
    public static void h5UT(String str, WebView webView) throws JSONException, IllegalAccessException, InstantiationException, NumberFormatException {
        h5UT(null, str, webView);
    }

    @Deprecated
    public static void init() {
    }

    @Deprecated
    public static void setChannel(String str) {
    }

    @Deprecated
    public static void setEnvironment(Context context) {
    }

    public static void setH5Url(String str) {
        UTHybridHelper.getInstance().setH5Url(str);
    }

    @Deprecated
    public static void setKey(String str, String str2) {
    }

    @Deprecated
    public static void setVersion(String str) {
    }

    @Deprecated
    public static void swithFromSimplePipeLineToCommon(boolean z11) {
    }

    @Deprecated
    public static void trade(String str) {
    }

    @Deprecated
    public static void turnDebug() {
    }

    @Deprecated
    public static void turnOnSecuritySDKSupport() {
    }

    @Deprecated
    public static void uninit() {
    }

    public static void updateGPSInfo(String str, double d11, double d12) {
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(str, 1005, "" + d11, "" + d12, null, null).build());
    }

    public static void updateNextPageProperties(Properties properties) {
        UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(AbstractC17463m.m57068b(properties));
    }

    public static void updateSessionProperties(Properties properties) {
        UTAnalytics.getInstance().updateSessionProperties(AbstractC17463m.m57068b(properties));
    }

    @Deprecated
    public static synchronized void updateSharedProprety(String str, String str2) {
    }

    public static void updateUserAccount(String str) {
        UTAnalytics.getInstance().updateUserAccount(str, null);
    }

    public static void userRegister(String str) {
        UTAnalytics.getInstance().userRegister(str);
    }

    private static void h5UT(String str, String str2, Object obj) throws JSONException, IllegalAccessException, InstantiationException, NumberFormatException {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!AbstractC17472v.m57098f(next)) {
                    String string = jSONObject.getString(next);
                    if (!AbstractC17472v.m57098f(string)) {
                        map.put(next, string);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (obj != null) {
            UTHybridHelper.getInstance().h5UT(map, obj);
        }
    }

    @Deprecated
    public static void setEnvironment(Context context, String str) {
    }

    public static void updateUserAccount(String str, String str2) {
        UTAnalytics.getInstance().updateUserAccount(str, str2);
    }

    /* loaded from: classes.dex */
    public static class Ext {
        private static final String PAGE_EXTEND = "Page_Extend";

        /* renamed from: a */
        public static final /* synthetic */ int f38563a = 0;
        private static HashMap<String, DelayEventObject> mDelayEventObject = new HashMap<>();
        private static Object lCommitEventLockObj = new Object();

        /* JADX INFO: Access modifiers changed from: private */
        public static String _convertStringAToKVSString(String... strArr) {
            if (strArr != null && strArr.length == 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            if (strArr != null && strArr.length > 0) {
                boolean z11 = false;
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    if (!AbstractC17472v.m57098f(strArr[i11])) {
                        if (z11) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(strArr[i11]);
                        z11 = true;
                    }
                }
            }
            return stringBuffer.toString();
        }

        public static void commitEvent(String str, Properties properties) throws IllegalAccessException, InstantiationException {
            if (AbstractC17472v.m57098f(str)) {
                return;
            }
            UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
            uTCustomHitBuilder.setProperties(AbstractC17463m.m57068b(properties));
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker != null) {
                defaultTracker.send(uTCustomHitBuilder.build());
            } else {
                AbstractC17461k.m57063t("TBS", "please call UTAnalytics.getInstance().setAppApplicationInstance() before this method");
            }
        }

        public static void commitEventBegin(String str, Properties properties) {
            if (AbstractC17472v.m57098f(str)) {
                return;
            }
            synchronized (lCommitEventLockObj) {
                try {
                    if (mDelayEventObject.size() > 2000) {
                        mDelayEventObject.clear();
                    }
                    if (mDelayEventObject.containsKey(str)) {
                        mDelayEventObject.remove(str);
                    }
                    DelayEventObject delayEventObject = new DelayEventObject();
                    delayEventObject.setTimestamp(System.currentTimeMillis());
                    delayEventObject.setProperties(properties);
                    delayEventObject.setBegin();
                    mDelayEventObject.put(str, delayEventObject);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static void commitEventEnd(String str, Properties properties) {
            if (AbstractC17472v.m57098f(str)) {
                return;
            }
            synchronized (lCommitEventLockObj) {
                try {
                    if (mDelayEventObject.containsKey(str)) {
                        DelayEventObject delayEventObject = mDelayEventObject.get(str);
                        mDelayEventObject.remove(str);
                        if (delayEventObject != null && delayEventObject.isBegin()) {
                            Properties properties2 = delayEventObject.getProperties();
                            HashMap map = new HashMap();
                            if (properties2 != null) {
                                map.putAll(AbstractC17463m.m57068b(properties2));
                            }
                            if (properties != null) {
                                map.putAll(AbstractC17463m.m57068b(properties));
                            }
                            HashMap map2 = new HashMap();
                            map2.put(LogField.EVENTID.toString(), "19999");
                            map2.put(LogField.ARG1.toString(), str);
                            map2.put(LogField.ARG3.toString(), "" + (System.currentTimeMillis() - delayEventObject.getTimestamp()));
                            map2.putAll(map);
                            map2.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, "yes");
                            UTAnalytics.getInstance().getDefaultTracker().send(map2);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static void commitEvent(String str, int i11) {
            commitEvent(str, i11, null, null, null, null);
        }

        public static void commitEvent(String str, int i11, Object obj) {
            commitEvent(str, i11, obj, null, null, null);
        }

        public static void commitEvent(String str, int i11, Object obj, Object obj2) {
            commitEvent(str, i11, obj, obj2, null, null);
        }

        public static void commitEvent(String str, int i11, Object obj, Object obj2, Object obj3) {
            commitEvent(str, i11, obj, obj2, obj3, null);
        }

        public static void commitEvent(String str, int i11, Object obj, Object obj2, Object obj3, String... strArr) {
            String str_convertStringAToKVSString = _convertStringAToKVSString(strArr);
            HashMap map = new HashMap();
            map.put(LogField.PAGE.toString(), str);
            map.put(LogField.EVENTID.toString(), "" + i11);
            map.put(LogField.ARG1.toString(), AbstractC17472v.m57095c(obj));
            map.put(LogField.ARG2.toString(), AbstractC17472v.m57095c(obj2));
            map.put(LogField.ARG3.toString(), AbstractC17472v.m57095c(obj3));
            if (str_convertStringAToKVSString != null) {
                map.put(LogField.ARGS.toString(), str_convertStringAToKVSString);
            }
            map.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, "yes");
            UTAnalytics.getInstance().getDefaultTracker().send(map);
        }

        public static void commitEvent(int i11) {
            commitEvent(PAGE_EXTEND, i11, null, null, null, null);
        }

        public static void commitEvent(int i11, Object obj) {
            commitEvent(PAGE_EXTEND, i11, obj, null, null, null);
        }

        public static void commitEvent(int i11, Object obj, Object obj2) {
            commitEvent(PAGE_EXTEND, i11, obj, obj2, null, null);
        }

        public static void commitEvent(int i11, Object obj, Object obj2, Object obj3) {
            commitEvent(PAGE_EXTEND, i11, obj, obj2, obj3, null);
        }

        public static void commitEvent(int i11, Object obj, Object obj2, Object obj3, String... strArr) {
            commitEvent(PAGE_EXTEND, i11, obj, obj2, obj3, strArr);
        }
    }

    @Deprecated
    public static void h5UT(String str, Context context) throws JSONException, IllegalAccessException, InstantiationException, NumberFormatException {
        h5UT(null, str, context);
    }
}
