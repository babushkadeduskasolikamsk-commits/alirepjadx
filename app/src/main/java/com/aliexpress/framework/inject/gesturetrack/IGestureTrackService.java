package com.aliexpress.framework.inject.gesturetrack;

import android.app.Activity;
import android.app.Application;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import p548r9.AbstractC20694c;

/* loaded from: classes4.dex */
public abstract class IGestureTrackService extends AbstractC20694c {
    @Override // p548r9.AbstractC20694c
    public void init(Application application) {
    }

    public abstract void trackKeyEvent(int i11, @NonNull KeyEvent keyEvent, @NonNull Activity activity);

    public abstract void trackTouchEvent(@NonNull MotionEvent motionEvent, @NonNull Activity activity);
}
