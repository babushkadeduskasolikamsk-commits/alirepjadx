package com.aliexpress.module.traffic.service.interf;

import android.app.Activity;

/* loaded from: classes.dex */
public interface ITrafficManager {

    /* loaded from: classes4.dex */
    public enum UriScope {
        OUTSIDE("OUTSIDE"),
        INSIDE("INSIDE");

        private String mText;

        UriScope(String str) {
            this.mText = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mText;
        }
    }

    String getActivityReferrer(Activity activity);
}
