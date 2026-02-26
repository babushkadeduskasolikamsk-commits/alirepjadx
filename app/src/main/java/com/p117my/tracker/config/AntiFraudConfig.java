package com.p117my.tracker.config;

import com.p117my.tracker.obfuscated.C12676i0;

/* loaded from: classes.dex */
public final class AntiFraudConfig {
    public final boolean useGyroscope;
    public final boolean useLightSensor;
    public final boolean useMagneticFieldSensor;
    public final boolean usePressureSensor;
    public final boolean useProximitySensor;

    public static final class Builder {
        boolean useLightSensor = C12676i0.f38016a;
        boolean useMagneticFieldSensor = true;
        boolean useGyroscope = true;
        boolean usePressureSensor = true;
        boolean useProximitySensor = C12676i0.f38017b;

        public AntiFraudConfig build() {
            return new AntiFraudConfig(this.useLightSensor, this.useMagneticFieldSensor, this.useGyroscope, this.usePressureSensor, this.useProximitySensor);
        }

        public Builder useGyroscopeSensor(boolean z11) {
            this.useGyroscope = z11;
            return this;
        }

        public Builder useLightSensor(boolean z11) {
            this.useLightSensor = z11;
            return this;
        }

        public Builder useMagneticFieldSensor(boolean z11) {
            this.useMagneticFieldSensor = z11;
            return this;
        }

        public Builder usePressureSensor(boolean z11) {
            this.usePressureSensor = z11;
            return this;
        }

        public Builder useProximitySensor(boolean z11) {
            this.useProximitySensor = z11;
            return this;
        }
    }

    public AntiFraudConfig(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.useLightSensor = z11;
        this.useMagneticFieldSensor = z12;
        this.useGyroscope = z13;
        this.usePressureSensor = z14;
        this.useProximitySensor = z15;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
