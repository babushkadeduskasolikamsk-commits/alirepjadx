package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.Location;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.cache.LocationDataCacheUpdateScheduler;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.location.impl.k */
/* loaded from: classes6.dex */
public final class C16781k implements ILastKnownUpdater, LocationControllerObserver {

    /* renamed from: a */
    public final Context f48968a;

    /* renamed from: b */
    public final PermissionExtractor f48969b;

    /* renamed from: c */
    public final C16786p f48970c;

    /* renamed from: d */
    public final IHandlerExecutor f48971d;

    /* renamed from: e */
    public final C16784n f48972e;

    /* renamed from: f */
    public final LocationDataCacheUpdateScheduler f48973f;

    /* renamed from: g */
    public boolean f48974g;

    /* renamed from: h */
    public final HashMap f48975h = new HashMap();

    /* renamed from: i */
    public final HashMap f48976i = new HashMap();

    public C16781k(@NonNull Context context, @NonNull PermissionExtractor permissionExtractor, @NonNull IHandlerExecutor iHandlerExecutor, @NonNull C16786p c16786p) {
        this.f48968a = context;
        this.f48970c = c16786p;
        this.f48969b = permissionExtractor;
        this.f48971d = iHandlerExecutor;
        this.f48972e = new C16784n(c16786p);
        LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler = new LocationDataCacheUpdateScheduler(iHandlerExecutor, this, c16786p.m55656a(), "loc");
        this.f48973f = locationDataCacheUpdateScheduler;
        c16786p.m55656a().setUpdateScheduler(locationDataCacheUpdateScheduler);
    }

    @Nullable
    /* renamed from: a */
    public final Location m55645a() {
        return (Location) this.f48970c.f48987b.getData();
    }

    /* renamed from: b */
    public final synchronized void m55649b() {
        try {
            this.f48973f.startUpdates();
            Iterator it = this.f48976i.values().iterator();
            while (it.hasNext()) {
                ((LocationReceiver) it.next()).startLocationUpdates();
            }
            updateLastKnown();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public final synchronized void m55652c() {
        this.f48973f.stopUpdates();
        Iterator it = this.f48976i.values().iterator();
        while (it.hasNext()) {
            ((LocationReceiver) it.next()).stopLocationUpdates();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final synchronized void startLocationTracking() {
        if (!this.f48974g) {
            this.f48974g = true;
            m55649b();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final synchronized void stopLocationTracking() {
        if (this.f48974g) {
            this.f48974g = false;
            m55652c();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater
    public final synchronized void updateLastKnown() {
        Iterator it = this.f48975h.values().iterator();
        while (it.hasNext()) {
            ((LastKnownLocationExtractor) it.next()).updateLastKnownLocation();
        }
    }

    @AnyThread
    /* renamed from: a */
    public final void m55646a(@NonNull C16779i c16779i) {
        this.f48971d.execute(new RunnableC16780j(this, c16779i));
    }

    @AnyThread
    /* renamed from: a */
    public final synchronized void m55647a(@NonNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        LastKnownLocationExtractor extractor = lastKnownLocationExtractorProvider.getExtractor(this.f48968a, this.f48969b, this.f48971d, this.f48972e);
        this.f48975h.put(lastKnownLocationExtractorProvider.getIdentifier(), extractor);
        if (this.f48974g) {
            extractor.updateLastKnownLocation();
        }
    }

    @AnyThread
    /* renamed from: b */
    public final synchronized void m55650b(@NonNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f48975h.remove(lastKnownLocationExtractorProvider.getIdentifier());
    }

    @AnyThread
    /* renamed from: b */
    public final synchronized void m55651b(@NonNull LocationReceiverProvider locationReceiverProvider) {
        LocationReceiver locationReceiver = (LocationReceiver) this.f48976i.remove(locationReceiverProvider.getIdentifier());
        if (locationReceiver != null && this.f48974g) {
            locationReceiver.stopLocationUpdates();
        }
    }

    @AnyThread
    /* renamed from: a */
    public final synchronized void m55648a(@NonNull LocationReceiverProvider locationReceiverProvider) {
        try {
            LocationReceiver locationReceiver = locationReceiverProvider.getLocationReceiver(this.f48968a, this.f48969b, this.f48971d, this.f48972e);
            LocationReceiver locationReceiver2 = (LocationReceiver) this.f48976i.put(locationReceiverProvider.getIdentifier(), locationReceiver);
            if (this.f48974g) {
                if (locationReceiver2 != null) {
                    locationReceiver2.stopLocationUpdates();
                }
                locationReceiver.startLocationUpdates();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
