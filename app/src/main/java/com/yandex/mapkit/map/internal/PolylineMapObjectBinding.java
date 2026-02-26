package com.yandex.mapkit.map.internal;

import androidx.annotation.NonNull;
import com.yandex.mapkit.geometry.Polyline;
import com.yandex.mapkit.geometry.PolylinePosition;
import com.yandex.mapkit.geometry.Subpolyline;
import com.yandex.mapkit.map.Arrow;
import com.yandex.mapkit.map.PolylineMapObject;
import com.yandex.runtime.NativeObject;
import java.util.List;

/* loaded from: classes5.dex */
public class PolylineMapObjectBinding extends MapObjectBinding implements PolylineMapObject {
    public PolylineMapObjectBinding(NativeObject nativeObject) {
        super(nativeObject);
    }

    @Override // com.yandex.mapkit.map.PolylineMapObject
    @NonNull
    public native Arrow addArrow(@NonNull PolylinePosition polylinePosition, float f11, int i11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    @NonNull
    public native List<Arrow> arrows();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getArcApproximationStep();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getDashLength();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getDashOffset();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getGapLength();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    @NonNull
    public native Polyline getGeometry();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getGradientLength();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native int getOutlineColor();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getOutlineWidth();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native int getPaletteColor(int i11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native int getStrokeColor(int i11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getStrokeWidth();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native float getTurnRadius();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void hide(@NonNull Subpolyline subpolyline);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void hide(@NonNull List<Subpolyline> list);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native boolean isInnerOutlineEnabled();

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void select(int i11, @NonNull Subpolyline subpolyline);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setArcApproximationStep(float f11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setDashLength(float f11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setDashOffset(float f11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setGapLength(float f11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setGeometry(@NonNull Polyline polyline);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setGradientLength(float f11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setInnerOutlineEnabled(boolean z11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setOutlineColor(int i11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setOutlineWidth(float f11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setPaletteColor(int i11, int i12);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setStrokeColor(int i11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setStrokeColors(@NonNull List<Integer> list);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setStrokeColors(@NonNull List<Integer> list, @NonNull List<Double> list2);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setStrokeWidth(float f11);

    @Override // com.yandex.mapkit.map.PolylineMapObject
    public native void setTurnRadius(float f11);
}
