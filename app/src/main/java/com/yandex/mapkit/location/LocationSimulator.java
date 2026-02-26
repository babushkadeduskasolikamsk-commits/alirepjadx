package com.yandex.mapkit.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.mapkit.geometry.Polyline;
import com.yandex.mapkit.geometry.PolylinePosition;

/* loaded from: classes5.dex */
public interface LocationSimulator extends LocationManager {
    @Nullable
    Polyline getGeometry();

    double getSpeed();

    boolean isActive();

    @NonNull
    PolylinePosition polylinePosition();

    void setGeometry(@Nullable Polyline polyline);

    void setLocationSpeedProviding(boolean z11);

    void setSpeed(double d11);

    void startSimulation(@NonNull SimulationAccuracy simulationAccuracy);

    void stopSimulation();

    void subscribeForSimulatorEvents(@NonNull LocationSimulatorListener locationSimulatorListener);

    void unsubscribeFromSimulatorEvents(@NonNull LocationSimulatorListener locationSimulatorListener);
}
