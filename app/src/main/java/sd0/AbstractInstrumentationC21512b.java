package sd0;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.app.UiAutomation;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.TestLooperManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sd0.b */
/* loaded from: classes6.dex */
public abstract class AbstractInstrumentationC21512b extends Instrumentation {

    /* renamed from: a */
    public final Instrumentation f63771a;

    public AbstractInstrumentationC21512b(Instrumentation delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f63771a = delegate;
    }

    @Override // android.app.Instrumentation
    public TestLooperManager acquireLooperManager(Looper looper) {
        TestLooperManager testLooperManagerAcquireLooperManager = this.f63771a.acquireLooperManager(looper);
        Intrinsics.checkNotNullExpressionValue(testLooperManagerAcquireLooperManager, "acquireLooperManager(...)");
        return testLooperManagerAcquireLooperManager;
    }

    @Override // android.app.Instrumentation
    public void addMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        this.f63771a.addMonitor(activityMonitor);
    }

    @Override // android.app.Instrumentation
    public void addResults(Bundle bundle) {
        this.f63771a.addResults(bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnCreate(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnDestroy(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnNewIntent(activity, intent);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnPause(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPictureInPictureRequested(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnPictureInPictureRequested(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnPostCreate(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnRestart(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        this.f63771a.callActivityOnRestoreInstanceState(activity, savedInstanceState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnResume(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.f63771a.callActivityOnSaveInstanceState(activity, outState);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnStart(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnStop(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        this.f63771a.callActivityOnUserLeaving(activity);
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        this.f63771a.callApplicationOnCreate(application);
    }

    @Override // android.app.Instrumentation
    public boolean checkMonitorHit(Instrumentation.ActivityMonitor activityMonitor, int i11) {
        return this.f63771a.checkMonitorHit(activityMonitor, i11);
    }

    @Override // android.app.Instrumentation
    public void endPerformanceSnapshot() {
        this.f63771a.endPerformanceSnapshot();
    }

    @Override // android.app.Instrumentation
    public void finish(int i11, Bundle bundle) {
        this.f63771a.finish(i11, bundle);
    }

    @Override // android.app.Instrumentation
    public Bundle getAllocCounts() {
        Bundle allocCounts = this.f63771a.getAllocCounts();
        Intrinsics.checkNotNullExpressionValue(allocCounts, "getAllocCounts(...)");
        return allocCounts;
    }

    @Override // android.app.Instrumentation
    public Bundle getBinderCounts() {
        Bundle binderCounts = this.f63771a.getBinderCounts();
        Intrinsics.checkNotNullExpressionValue(binderCounts, "getBinderCounts(...)");
        return binderCounts;
    }

    @Override // android.app.Instrumentation
    public ComponentName getComponentName() {
        ComponentName componentName = this.f63771a.getComponentName();
        Intrinsics.checkNotNullExpressionValue(componentName, "getComponentName(...)");
        return componentName;
    }

    @Override // android.app.Instrumentation
    public Context getContext() {
        Context context = this.f63771a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // android.app.Instrumentation
    public String getProcessName() {
        String processName = this.f63771a.getProcessName();
        Intrinsics.checkNotNullExpressionValue(processName, "getProcessName(...)");
        return processName;
    }

    @Override // android.app.Instrumentation
    public Context getTargetContext() {
        Context targetContext = this.f63771a.getTargetContext();
        Intrinsics.checkNotNullExpressionValue(targetContext, "getTargetContext(...)");
        return targetContext;
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation() {
        UiAutomation uiAutomation = this.f63771a.getUiAutomation();
        Intrinsics.checkNotNullExpressionValue(uiAutomation, "getUiAutomation(...)");
        return uiAutomation;
    }

    @Override // android.app.Instrumentation
    public boolean invokeContextMenuAction(Activity activity, int i11, int i12) {
        return this.f63771a.invokeContextMenuAction(activity, i11, i12);
    }

    @Override // android.app.Instrumentation
    public boolean invokeMenuActionSync(Activity activity, int i11, int i12) {
        return this.f63771a.invokeMenuActionSync(activity, i11, i12);
    }

    @Override // android.app.Instrumentation
    public boolean isProfiling() {
        return this.f63771a.isProfiling();
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(Class cls, Context context, IBinder iBinder, Application application, Intent intent, ActivityInfo activityInfo, CharSequence charSequence, Activity activity, String str, Object obj) throws IllegalAccessException, InstantiationException {
        Activity activityNewActivity = this.f63771a.newActivity(cls, context, iBinder, application, intent, activityInfo, charSequence, activity, str, obj);
        Intrinsics.checkNotNullExpressionValue(activityNewActivity, "newActivity(...)");
        return activityNewActivity;
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Application applicationNewApplication = this.f63771a.newApplication(classLoader, str, context);
        Intrinsics.checkNotNullExpressionValue(applicationNewApplication, "newApplication(...)");
        return applicationNewApplication;
    }

    @Override // android.app.Instrumentation
    public void onCreate(Bundle bundle) {
        this.f63771a.onCreate(bundle);
    }

    @Override // android.app.Instrumentation
    public void onDestroy() {
        this.f63771a.onDestroy();
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th2) {
        return this.f63771a.onException(obj, th2);
    }

    @Override // android.app.Instrumentation
    public void onStart() {
        this.f63771a.onStart();
    }

    @Override // android.app.Instrumentation
    public void removeMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        this.f63771a.removeMonitor(activityMonitor);
    }

    @Override // android.app.Instrumentation
    public void resetInTouchMode() {
        this.f63771a.resetInTouchMode();
    }

    @Override // android.app.Instrumentation
    public void runOnMainSync(Runnable runnable) {
        this.f63771a.runOnMainSync(runnable);
    }

    @Override // android.app.Instrumentation
    public void sendCharacterSync(int i11) {
        this.f63771a.sendCharacterSync(i11);
    }

    @Override // android.app.Instrumentation
    public void sendKeyDownUpSync(int i11) {
        this.f63771a.sendKeyDownUpSync(i11);
    }

    @Override // android.app.Instrumentation
    public void sendKeySync(KeyEvent keyEvent) {
        this.f63771a.sendKeySync(keyEvent);
    }

    @Override // android.app.Instrumentation
    public void sendPointerSync(MotionEvent motionEvent) {
        this.f63771a.sendPointerSync(motionEvent);
    }

    @Override // android.app.Instrumentation
    public void sendStatus(int i11, Bundle bundle) {
        this.f63771a.sendStatus(i11, bundle);
    }

    @Override // android.app.Instrumentation
    public void sendStringSync(String str) {
        this.f63771a.sendStringSync(str);
    }

    @Override // android.app.Instrumentation
    public void sendTrackballEventSync(MotionEvent motionEvent) {
        this.f63771a.sendTrackballEventSync(motionEvent);
    }

    @Override // android.app.Instrumentation
    public void setAutomaticPerformanceSnapshots() {
        this.f63771a.setAutomaticPerformanceSnapshots();
    }

    @Override // android.app.Instrumentation
    public void setInTouchMode(boolean z11) {
        this.f63771a.setInTouchMode(z11);
    }

    @Override // android.app.Instrumentation
    public void start() {
        this.f63771a.start();
    }

    @Override // android.app.Instrumentation
    public Activity startActivitySync(Intent intent) {
        Activity activityStartActivitySync = this.f63771a.startActivitySync(intent);
        Intrinsics.checkNotNullExpressionValue(activityStartActivitySync, "startActivitySync(...)");
        return activityStartActivitySync;
    }

    @Override // android.app.Instrumentation
    public void startAllocCounting() {
        this.f63771a.startAllocCounting();
    }

    @Override // android.app.Instrumentation
    public void startPerformanceSnapshot() {
        this.f63771a.startPerformanceSnapshot();
    }

    @Override // android.app.Instrumentation
    public void startProfiling() {
        this.f63771a.startProfiling();
    }

    @Override // android.app.Instrumentation
    public void stopAllocCounting() {
        this.f63771a.stopAllocCounting();
    }

    @Override // android.app.Instrumentation
    public void stopProfiling() {
        this.f63771a.stopProfiling();
    }

    @Override // android.app.Instrumentation
    public void waitForIdle(Runnable runnable) {
        this.f63771a.waitForIdle(runnable);
    }

    @Override // android.app.Instrumentation
    public void waitForIdleSync() {
        this.f63771a.waitForIdleSync();
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        Activity activityWaitForMonitor = this.f63771a.waitForMonitor(activityMonitor);
        Intrinsics.checkNotNullExpressionValue(activityWaitForMonitor, "waitForMonitor(...)");
        return activityWaitForMonitor;
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitorWithTimeout(Instrumentation.ActivityMonitor activityMonitor, long j11) {
        Activity activityWaitForMonitorWithTimeout = this.f63771a.waitForMonitorWithTimeout(activityMonitor, j11);
        Intrinsics.checkNotNullExpressionValue(activityWaitForMonitorWithTimeout, "waitForMonitorWithTimeout(...)");
        return activityWaitForMonitorWithTimeout;
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(IntentFilter intentFilter, Instrumentation.ActivityResult activityResult, boolean z11) {
        Instrumentation.ActivityMonitor activityMonitorAddMonitor = this.f63771a.addMonitor(intentFilter, activityResult, z11);
        Intrinsics.checkNotNullExpressionValue(activityMonitorAddMonitor, "addMonitor(...)");
        return activityMonitorAddMonitor;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnCreate(activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnPostCreate(activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f63771a.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        this.f63771a.callActivityOnSaveInstanceState(activity, outState, outPersistentState);
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation(int i11) {
        UiAutomation uiAutomation = this.f63771a.getUiAutomation(i11);
        Intrinsics.checkNotNullExpressionValue(uiAutomation, "getUiAutomation(...)");
        return uiAutomation;
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Activity activityNewActivity = this.f63771a.newActivity(classLoader, str, intent);
        Intrinsics.checkNotNullExpressionValue(activityNewActivity, "newActivity(...)");
        return activityNewActivity;
    }

    @Override // android.app.Instrumentation
    public Activity startActivitySync(Intent intent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Activity activityStartActivitySync = this.f63771a.startActivitySync(intent, bundle);
        Intrinsics.checkNotNullExpressionValue(activityStartActivitySync, "startActivitySync(...)");
        return activityStartActivitySync;
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(String str, Instrumentation.ActivityResult activityResult, boolean z11) {
        Instrumentation.ActivityMonitor activityMonitorAddMonitor = this.f63771a.addMonitor(str, activityResult, z11);
        Intrinsics.checkNotNullExpressionValue(activityMonitorAddMonitor, "addMonitor(...)");
        return activityMonitorAddMonitor;
    }
}
