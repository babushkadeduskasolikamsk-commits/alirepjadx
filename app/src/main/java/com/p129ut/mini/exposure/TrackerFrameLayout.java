package com.p129ut.mini.exposure;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.fastjson.JSONArray;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTPageHitHelper;
import com.p129ut.mini.internal.ExposureViewHandle;
import com.p129ut.mini.internal.IExposureViewHandleExt;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import p315j$.util.DesugarCollections;
import p315j$.util.concurrent.ConcurrentHashMap;
import p326j9.AbstractC17463m;

/* loaded from: classes5.dex */
public class TrackerFrameLayout extends FrameLayout implements GestureDetector.OnGestureListener {
    private static final float CLICK_LIMIT = 20.0f;
    private static final String TAG = "TrackerFrameLayout";
    public static long TIME_INTERVAL = 100;
    public static final int TRIGGER_VIEW_CHANGED = 0;
    public static final int TRIGGER_VIEW_STATUS_CHANGED = 3;
    public static final int TRIGGER_WINDOW_CHANGED = 1;
    private static final int UT_EXPORSURE_MAX_LENGTH = 25600;
    private static final String UT_SCM_TAG = "scm";
    private static final String UT_SPM_TAG = "spm";
    private static final int eventId = 2201;
    private Map<String, ExposureView> currentViews;
    private long lastDispatchDrawSystemTimeMillis;
    private Rect mGlobalVisibleRect;
    private float mOriX;
    private float mOriY;
    private Runnable traceTask;
    private long traverseTime;
    private static HashMap<String, Object> mCommonInfo = new HashMap<>();
    private static HashMap<String, HashSet<String>> mHasExposureSet = new HashMap<>();
    private static Map<String, ArrayList> mHasExposrueMap = DesugarCollections.synchronizedMap(new HashMap());
    private static HashMap<String, Integer> mHasExposrueDataLength = new HashMap<>();
    private static final Object HasExposrueObjectLock = new Object();
    private static List<String> mImmediatelyCommitBlockList = new Vector();

    public static class ExposureEntity implements Serializable {
        public double area;
        public long duration;
        public Map<String, String> exargs;
        public String scm;
        public String spm;
        public String viewid;

        public ExposureEntity(String str, String str2, Map map, long j11, double d11, String str3) {
            this.spm = str;
            this.scm = str2;
            this.exargs = map;
            this.duration = j11;
            this.area = d11;
            this.viewid = str3;
        }

        public int length() {
            String str = this.spm;
            int length = str != null ? str.length() + 8 : 0;
            String str2 = this.scm;
            if (str2 != null) {
                length += str2.length() + 8;
            }
            Map<String, String> map = this.exargs;
            if (map != null) {
                for (String str3 : map.keySet()) {
                    if (str3 != null) {
                        length += str3.length();
                    }
                    String str4 = this.exargs.get(str3);
                    if (str4 != null) {
                        length += str4.toString().length();
                    }
                    length += 5;
                }
            }
            String str5 = this.viewid;
            if (str5 != null) {
                length += str5.length() + 11;
            }
            return length + 50;
        }
    }

    public static class PageChangerMonitor implements UTPageHitHelper.PageChangeListener {
        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageAppear(Object obj) {
            View viewFindViewById;
            if (obj instanceof Activity) {
                try {
                    viewFindViewById = ((Activity) obj).findViewById(R.id.content);
                } catch (Exception e11) {
                    ExpLogger.m47438e(TrackerFrameLayout.TAG, e11, new Object[0]);
                    viewFindViewById = null;
                }
                if (!(viewFindViewById instanceof ViewGroup)) {
                    ExpLogger.m47440w(TrackerFrameLayout.TAG, "contentView", viewFindViewById);
                    return;
                }
                View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
                if (childAt instanceof TrackerFrameLayout) {
                    ((TrackerFrameLayout) childAt).trace(1, true);
                } else {
                    ExpLogger.m47440w(TrackerFrameLayout.TAG, "cannot found the trace view", childAt);
                }
            }
        }

        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageDisAppear(Object obj) {
            View viewFindViewById;
            if (obj instanceof Activity) {
                try {
                    viewFindViewById = ((Activity) obj).findViewById(R.id.content);
                } catch (Exception e11) {
                    ExpLogger.m47438e(TrackerFrameLayout.TAG, e11, new Object[0]);
                    viewFindViewById = null;
                }
                if (!(viewFindViewById instanceof ViewGroup)) {
                    ExpLogger.m47440w(TrackerFrameLayout.TAG, "contentView", viewFindViewById);
                    return;
                }
                View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
                if (childAt instanceof TrackerFrameLayout) {
                    ((TrackerFrameLayout) childAt).onPageDisAppear();
                } else {
                    ExpLogger.m47440w(TrackerFrameLayout.TAG, "cannot found the trace view ", childAt);
                }
            }
        }
    }

    static {
        UTPageHitHelper.addPageChangerListener(new PageChangerMonitor());
    }

    public TrackerFrameLayout(Context context) {
        super(context);
        this.currentViews = new ConcurrentHashMap();
        this.lastDispatchDrawSystemTimeMillis = 0L;
        this.mOriX = 0.0f;
        this.mOriY = 0.0f;
        this.traceTask = new Runnable() { // from class: com.ut.mini.exposure.TrackerFrameLayout.1
            @Override // java.lang.Runnable
            public void run() {
                TrackerFrameLayout.this.trace(0, true);
            }
        };
        this.mGlobalVisibleRect = new Rect();
        addCommonArgsInfo();
        ExposureConfigMgr.updateExposureConfig();
    }

    @TargetApi(4)
    private void addCommonArgsInfo() {
        if (getContext() == null || !(getContext() instanceof Activity)) {
            return;
        }
        View decorView = ((Activity) getContext()).getWindow().getDecorView();
        mCommonInfo.clear();
        HashMap<String, String> map = TrackerManager.getInstance().commonInfoMap;
        if (map != null) {
            mCommonInfo.putAll(map);
        }
        HashMap map2 = (HashMap) decorView.getTag(ExposureUtils.ut_exprosure_common_info_tag);
        if (map2 != null && !map2.isEmpty()) {
            mCommonInfo.putAll(map2);
            ExpLogger.m47437d(TAG, "addCommonArgsInfo mCommonInfo ", map2);
        }
        ExpLogger.m47437d(TAG, "addCommonArgsInfo all mCommonInfo ", map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void addToCommit(com.p129ut.mini.exposure.ExposureView r18) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p129ut.mini.exposure.TrackerFrameLayout.addToCommit(com.ut.mini.exposure.ExposureView):void");
    }

    private void checkViewState(int i11, ExposureView exposureView) {
        if (exposureView == null) {
            return;
        }
        if (isVisableToUser(exposureView.view)) {
            int i12 = exposureView.lastState;
            if (i12 == 0) {
                exposureView.lastState = 1;
                exposureView.beginTime = System.currentTimeMillis();
            } else if (i12 != 1) {
                if (i12 == 2) {
                    exposureView.lastState = 1;
                    exposureView.beginTime = System.currentTimeMillis();
                }
            } else if (i11 == 1 || i11 == 3) {
                exposureView.lastState = 2;
                exposureView.endTime = System.currentTimeMillis();
            }
        } else if (exposureView.lastState == 1) {
            exposureView.lastState = 2;
            exposureView.endTime = System.currentTimeMillis();
        }
        if (exposureView.isSatisfyTimeRequired()) {
            addToCommit(exposureView);
            this.currentViews.remove(String.valueOf(exposureView.view.hashCode()));
        } else if (exposureView.lastState == 2) {
            this.currentViews.remove(String.valueOf(exposureView.view.hashCode()));
            ExpLogger.m47437d(TAG, "时间不满足，元素", exposureView.tag);
        }
    }

    private void checkViewsStates(int i11) {
        Map<String, ExposureView> map = this.currentViews;
        if (map == null || map.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, ExposureView>> it = this.currentViews.entrySet().iterator();
        while (it.hasNext()) {
            checkViewState(i11, this.currentViews.get(String.valueOf(it.next().getValue().view.hashCode())));
        }
    }

    public static void commitExposureData() {
        Object[] array;
        synchronized (HasExposrueObjectLock) {
            try {
                array = mHasExposrueMap.keySet().toArray();
            } catch (Throwable unused) {
                array = null;
            }
            if (array != null) {
                try {
                    if (array.length > 0) {
                        for (Object obj : array) {
                            commitToUT(obj + "", mCommonInfo);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            mHasExposrueMap.clear();
        }
    }

    private static void commitToUT(String str, HashMap<String, Object> map) {
        Map mapM57067a;
        ExpLogger.m47436d();
        ArrayList arrayListRemove = mHasExposrueMap.remove(str);
        HashMap map2 = new HashMap();
        if (map != null && map.size() > 0 && (mapM57067a = AbstractC17463m.m57067a(map)) != null) {
            map2.putAll(mapM57067a);
        }
        map2.put("expdata", getExpData(arrayListRemove));
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(UTPageHitHelper.getInstance().getCurrentPageName(), 2201, str, null, null, map2).build());
        mHasExposrueDataLength.remove(str);
    }

    private static String getExpData(ArrayList<ExposureEntity> arrayList) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.addAll(arrayList);
        return jSONArray.toJSONString();
    }

    private static Object getRootViewTag(View view, int i11) {
        while (view != null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
            if (view != null && view.getTag(i11) != null) {
                return view.getTag(i11);
            }
        }
        return null;
    }

    private boolean isExposured(String str, String str2) {
        HashSet<String> hashSet = mHasExposureSet.get(str);
        if (hashSet == null) {
            return false;
        }
        return hashSet.contains(str2);
    }

    private boolean isVisableToUser(View view) {
        return viewSize(view) >= ExposureConfigMgr.dimThreshold;
    }

    public static void refreshExposureData() {
        mHasExposureSet.clear();
    }

    public static void refreshExposureDataByViewId(String str, String str2) {
        HashSet<String> hashSet;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (hashSet = mHasExposureSet.get(str)) == null) {
            return;
        }
        hashSet.remove(str2);
    }

    public static void setCommitImmediatelyExposureBlock(String str) {
        mImmediatelyCommitBlockList.add(str);
    }

    private void setExposuredTag(String str, String str2) {
        HashSet<String> hashSet = mHasExposureSet.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            mHasExposureSet.put(str, hashSet);
        }
        hashSet.add(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trace(int i11, boolean z11) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z11 && jCurrentTimeMillis - this.traverseTime < TIME_INTERVAL) {
                if (ExpLogger.enableLog) {
                    ExpLogger.m47437d(TAG, "triggerTime interval is too close to " + TIME_INTERVAL + "ms");
                    return;
                }
                return;
            }
            ExpLogger.m47437d(TAG, "扫描开始");
            this.traverseTime = jCurrentTimeMillis;
            traverseViewTree(this);
            checkViewsStates(i11);
            if (ExpLogger.enableLog) {
                ExpLogger.m47437d(TAG, "扫描结束，耗时:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (Throwable th2) {
            ExpLogger.m47438e(TAG, th2, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    @android.annotation.TargetApi(4)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void traverseViewTree(android.view.View r18) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p129ut.mini.exposure.TrackerFrameLayout.traverseViewTree(android.view.View):void");
    }

    private double viewSize(View view) {
        int width = view.getWidth() * view.getHeight();
        if (!view.getGlobalVisibleRect(this.mGlobalVisibleRect) || width <= 0) {
            return 0.0d;
        }
        return ((this.mGlobalVisibleRect.width() * this.mGlobalVisibleRect.height()) * 1.0d) / width;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ExpLogger.m47437d(TAG, "dispatchDraw");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastDispatchDrawSystemTimeMillis > 1000) {
            this.lastDispatchDrawSystemTimeMillis = jCurrentTimeMillis;
            addCommonArgsInfo();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (ExpLogger.enableLog) {
            ExpLogger.m47437d(TAG, "action:", Integer.valueOf(motionEvent.getAction()));
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mOriX = motionEvent.getX();
            this.mOriY = motionEvent.getY();
        } else if (action == 1) {
            Handler threadHandle = TrackerManager.getInstance().getThreadHandle();
            if (threadHandle != null) {
                threadHandle.removeCallbacks(this.traceTask);
                threadHandle.postDelayed(this.traceTask, 1000L);
            }
        } else if (action == 2) {
            if (Math.abs(motionEvent.getX() - this.mOriX) > CLICK_LIMIT || Math.abs(motionEvent.getY() - this.mOriY) > CLICK_LIMIT) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ExpLogger.m47437d(TAG, " begin");
                trace(0, false);
                if (ExpLogger.enableLog) {
                    ExpLogger.m47437d(TAG, "end costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--\n");
                }
            } else {
                ExpLogger.m47437d(TAG, "onInterceptTouchEvent ACTION_MOVE but not in click limit");
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchVisibilityChanged(View view, int i11) {
        if (i11 == 8) {
            ExpLogger.m47437d(TAG, "begin");
            long jCurrentTimeMillis = System.currentTimeMillis();
            trace(1, false);
            if (ExpLogger.enableLog) {
                ExpLogger.m47437d(TAG, "end costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--");
            }
        } else {
            ExpLogger.m47437d(TAG, "visibility", Integer.valueOf(i11));
        }
        super.dispatchVisibilityChanged(view, i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchWindowFocusChanged(boolean z11) {
        ExpLogger.m47437d(TAG, "begin");
        long jCurrentTimeMillis = System.currentTimeMillis();
        trace(1, false);
        if (ExpLogger.enableLog) {
            ExpLogger.m47437d(TAG, "end" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--");
        }
        super.dispatchWindowFocusChanged(z11);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        ExpLogger.m47437d(TAG, "begin");
        long jCurrentTimeMillis = System.currentTimeMillis();
        trace(0, false);
        if (ExpLogger.enableLog) {
            ExpLogger.m47437d(TAG, "end costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--");
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    public void onPageDisAppear() {
        Handler threadHandle = TrackerManager.getInstance().getThreadHandle();
        if (threadHandle != null) {
            threadHandle.removeCallbacks(this.traceTask);
        }
        trace(1, true);
        commitExposureData();
        mImmediatelyCommitBlockList.clear();
        this.currentViews.clear();
        if (!ExposureConfigMgr.notClearTagAfterDisAppear) {
            mHasExposureSet.clear();
        }
        ExposureViewHandle exposureViewHandle = TrackerManager.getInstance().getExposureViewHandle();
        if (exposureViewHandle instanceof IExposureViewHandleExt) {
            ((IExposureViewHandleExt) exposureViewHandle).onExposureDataCleared();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (ExpLogger.enableLog) {
            ExpLogger.m47437d(TAG, "action:", Integer.valueOf(motionEvent.getAction()));
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public static void refreshExposureData(String str) {
        ExpLogger.m47437d(TAG, "[refreshExposureData]block", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        mHasExposureSet.remove(str);
    }
}
