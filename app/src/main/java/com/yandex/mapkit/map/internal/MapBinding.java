package com.yandex.mapkit.map.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.mapkit.Animation;
import com.yandex.mapkit.ScreenRect;
import com.yandex.mapkit.geometry.Geometry;
import com.yandex.mapkit.geometry.geo.Projection;
import com.yandex.mapkit.layers.GeoObjectTapListener;
import com.yandex.mapkit.layers.Layer;
import com.yandex.mapkit.layers.LayerOptions;
import com.yandex.mapkit.logo.Logo;
import com.yandex.mapkit.map.CameraBounds;
import com.yandex.mapkit.map.CameraListener;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.map.CreateTileDataSource;
import com.yandex.mapkit.map.GeoObjectSelectionMetadata;
import com.yandex.mapkit.map.InputListener;
import com.yandex.mapkit.map.Map;
import com.yandex.mapkit.map.MapLoadedListener;
import com.yandex.mapkit.map.MapObjectCollection;
import com.yandex.mapkit.map.MapType;
import com.yandex.mapkit.map.VisibleRegion;
import com.yandex.runtime.NativeObject;
import com.yandex.runtime.subscription.Subscription;

/* loaded from: classes5.dex */
public class MapBinding implements Map {
    private final NativeObject nativeObject;
    protected Subscription<GeoObjectTapListener> geoObjectTapListenerSubscription = new Subscription<GeoObjectTapListener>() { // from class: com.yandex.mapkit.map.internal.MapBinding.1
        @Override // com.yandex.runtime.subscription.Subscription
        public NativeObject createNativeListener(GeoObjectTapListener geoObjectTapListener) {
            return MapBinding.createGeoObjectTapListener(geoObjectTapListener);
        }
    };
    protected Subscription<CameraListener> cameraListenerSubscription = new Subscription<CameraListener>() { // from class: com.yandex.mapkit.map.internal.MapBinding.2
        @Override // com.yandex.runtime.subscription.Subscription
        public NativeObject createNativeListener(CameraListener cameraListener) {
            return MapBinding.createCameraListener(cameraListener);
        }
    };
    protected Subscription<InputListener> inputListenerSubscription = new Subscription<InputListener>() { // from class: com.yandex.mapkit.map.internal.MapBinding.3
        @Override // com.yandex.runtime.subscription.Subscription
        public NativeObject createNativeListener(InputListener inputListener) {
            return MapBinding.createInputListener(inputListener);
        }
    };
    protected Subscription<MapLoadedListener> mapLoadedListenerSubscription = new Subscription<MapLoadedListener>() { // from class: com.yandex.mapkit.map.internal.MapBinding.4
        @Override // com.yandex.runtime.subscription.Subscription
        public NativeObject createNativeListener(MapLoadedListener mapLoadedListener) {
            return MapBinding.createMapLoadedListener(mapLoadedListener);
        }
    };

    public MapBinding(NativeObject nativeObject) {
        this.nativeObject = nativeObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native NativeObject createCameraListener(CameraListener cameraListener);

    /* JADX INFO: Access modifiers changed from: private */
    public static native NativeObject createGeoObjectTapListener(GeoObjectTapListener geoObjectTapListener);

    /* JADX INFO: Access modifiers changed from: private */
    public static native NativeObject createInputListener(InputListener inputListener);

    /* JADX INFO: Access modifiers changed from: private */
    public static native NativeObject createMapLoadedListener(MapLoadedListener mapLoadedListener);

    @Override // com.yandex.mapkit.map.Map
    public native void addCameraListener(@NonNull CameraListener cameraListener);

    @Override // com.yandex.mapkit.map.Map
    public native void addInputListener(@NonNull InputListener inputListener);

    @Override // com.yandex.mapkit.map.Map
    public native void addTapListener(@NonNull GeoObjectTapListener geoObjectTapListener);

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native Layer addTileLayer(@NonNull String str, @NonNull LayerOptions layerOptions, @NonNull CreateTileDataSource createTileDataSource);

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native CameraPosition cameraPosition(@NonNull Geometry geometry);

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native CameraPosition cameraPosition(@NonNull Geometry geometry, float f11, float f12, @Nullable ScreenRect screenRect);

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native CameraPosition cameraPosition(@NonNull Geometry geometry, @NonNull ScreenRect screenRect);

    @Override // com.yandex.mapkit.map.Map
    public native void deselectGeoObject();

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native CameraBounds getCameraBounds();

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native CameraPosition getCameraPosition();

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native Logo getLogo();

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native MapObjectCollection getMapObjects();

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native MapType getMapType();

    @Override // com.yandex.mapkit.map.Map
    @Nullable
    public native Integer getPoiLimit();

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native VisibleRegion getVisibleRegion();

    @Override // com.yandex.mapkit.map.Map
    public native boolean isFastTapEnabled();

    @Override // com.yandex.mapkit.map.Map
    public native boolean isNightModeEnabled();

    @Override // com.yandex.mapkit.map.Map
    public native boolean isRotateGesturesEnabled();

    @Override // com.yandex.mapkit.map.Map
    public native boolean isScrollGesturesEnabled();

    @Override // com.yandex.mapkit.map.Map
    public native boolean isTiltGesturesEnabled();

    @Override // com.yandex.mapkit.map.Map
    public native boolean isValid();

    @Override // com.yandex.mapkit.map.Map
    public native boolean isZoomGesturesEnabled();

    @Override // com.yandex.mapkit.map.Map
    public native void move(@NonNull CameraPosition cameraPosition);

    @Override // com.yandex.mapkit.map.Map
    public native void move(@NonNull CameraPosition cameraPosition, @NonNull Animation animation, @Nullable Map.CameraCallback cameraCallback);

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native Projection projection();

    @Override // com.yandex.mapkit.map.Map
    public native void removeCameraListener(@NonNull CameraListener cameraListener);

    @Override // com.yandex.mapkit.map.Map
    public native void removeInputListener(@NonNull InputListener inputListener);

    @Override // com.yandex.mapkit.map.Map
    public native void removeTapListener(@NonNull GeoObjectTapListener geoObjectTapListener);

    @Override // com.yandex.mapkit.map.Map
    public native void resetMapStyles();

    @Override // com.yandex.mapkit.map.Map
    public native void selectGeoObject(@NonNull GeoObjectSelectionMetadata geoObjectSelectionMetadata);

    @Override // com.yandex.mapkit.map.Map
    public native void set2DMode(boolean z11);

    @Override // com.yandex.mapkit.map.Map
    public native void setFastTapEnabled(boolean z11);

    @Override // com.yandex.mapkit.map.Map
    public native void setMapLoadedListener(@Nullable MapLoadedListener mapLoadedListener);

    @Override // com.yandex.mapkit.map.Map
    public native boolean setMapStyle(int i11, @NonNull String str);

    @Override // com.yandex.mapkit.map.Map
    public native boolean setMapStyle(@NonNull String str);

    @Override // com.yandex.mapkit.map.Map
    public native void setMapType(@NonNull MapType mapType);

    @Override // com.yandex.mapkit.map.Map
    public native void setNightModeEnabled(boolean z11);

    @Override // com.yandex.mapkit.map.Map
    public native void setPoiLimit(@Nullable Integer num);

    @Override // com.yandex.mapkit.map.Map
    public native void setRotateGesturesEnabled(boolean z11);

    @Override // com.yandex.mapkit.map.Map
    public native void setScrollGesturesEnabled(boolean z11);

    @Override // com.yandex.mapkit.map.Map
    public native void setTiltGesturesEnabled(boolean z11);

    @Override // com.yandex.mapkit.map.Map
    public native void setZoomGesturesEnabled(boolean z11);

    @Override // com.yandex.mapkit.map.Map
    @NonNull
    public native VisibleRegion visibleRegion(@NonNull CameraPosition cameraPosition);

    @Override // com.yandex.mapkit.map.Map
    public native void wipe();
}
