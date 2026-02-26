package com.twitter.sdk.android.core.services.params;

/* loaded from: classes5.dex */
public abstract class Geocode {

    public enum Distance {
        MILES("mi"),
        KILOMETERS("km");

        public final String identifier;

        Distance(String str) {
            this.identifier = str;
        }
    }
}
