package io.appmetrica.analytics.impl;

import android.location.Location;
import com.p125uc.webview.export.extension.UCCore;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.modulesapi.internal.common.AskForPermissionStrategyModuleProvider;
import io.appmetrica.analytics.modulesapi.internal.service.LocationServiceExtension;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigExtensionConfiguration;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Nc */
/* loaded from: classes6.dex */
public final class C15818Nc implements InterfaceC16705xc, InterfaceC16664vl, AskForPermissionStrategyModuleProvider {

    /* renamed from: a */
    public final String f46586a = "rp";

    /* renamed from: b */
    public final CopyOnWriteArrayList f46587b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public volatile AskForPermissionStrategyModuleProvider f46588c = new C15517B7();

    @Override // io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final void mo53935a(@NotNull C16539ql c16539ql) {
        SdkIdentifiers sdkIdentifiers = new SdkIdentifiers(c16539ql.m55274f(), c16539ql.m55270b(), c16539ql.m55271c());
        C16359jg c16359jg = new C16359jg(c16539ql.m55272d(), c16539ql.m55273e());
        for (ModuleServiceEntryPoint moduleServiceEntryPoint : this.f46587b) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = moduleServiceEntryPoint.getRemoteConfigExtensionConfiguration();
            if (remoteConfigExtensionConfiguration != null) {
                remoteConfigExtensionConfiguration.getRemoteConfigUpdateListener().onRemoteConfigUpdated(new C15672Hc(sdkIdentifiers, c16359jg, c16539ql.f48414B.get(moduleServiceEntryPoint.getIdentifier())));
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16705xc
    @NotNull
    /* renamed from: b */
    public final Map<String, C15647Gc> mo54095b() {
        CopyOnWriteArrayList<ModuleServiceEntryPoint> copyOnWriteArrayList = this.f46587b;
        ArrayList arrayList = new ArrayList();
        for (ModuleServiceEntryPoint moduleServiceEntryPoint : copyOnWriteArrayList) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = moduleServiceEntryPoint.getRemoteConfigExtensionConfiguration();
            Pair pairM57998to = remoteConfigExtensionConfiguration != null ? TuplesKt.m57998to(moduleServiceEntryPoint.getIdentifier(), new C15647Gc(remoteConfigExtensionConfiguration)) : null;
            if (pairM57998to != null) {
                arrayList.add(pairM57998to);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16705xc
    @NotNull
    /* renamed from: c */
    public final Map<String, Integer> mo54096c() {
        List listEmptyList;
        Map<String, Integer> blocks;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f46587b;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = ((ModuleServiceEntryPoint) it.next()).getRemoteConfigExtensionConfiguration();
            if (remoteConfigExtensionConfiguration == null || (blocks = remoteConfigExtensionConfiguration.getBlocks()) == null || (listEmptyList = MapsKt.toList(blocks)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, listEmptyList);
        }
        return MapsKt.toMap(arrayList);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16705xc
    @NotNull
    /* renamed from: d */
    public final List<Consumer<Location>> mo54097d() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f46587b;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            LocationServiceExtension locationServiceExtension = ((ModuleServiceEntryPoint) it.next()).getLocationServiceExtension();
            Consumer<Location> locationConsumer = locationServiceExtension != null ? locationServiceExtension.getLocationConsumer() : null;
            if (locationConsumer != null) {
                arrayList.add(locationConsumer);
            }
        }
        return arrayList;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16705xc
    @Nullable
    /* renamed from: e */
    public final ModuleLocationSourcesServiceController mo54098e() {
        ModuleLocationSourcesServiceController locationSourcesController;
        Iterator it = this.f46587b.iterator();
        do {
            locationSourcesController = null;
            if (!it.hasNext()) {
                break;
            }
            LocationServiceExtension locationServiceExtension = ((ModuleServiceEntryPoint) it.next()).getLocationServiceExtension();
            if (locationServiceExtension != null) {
                locationSourcesController = locationServiceExtension.getLocationSourcesController();
            }
        } while (locationSourcesController == null);
        return locationSourcesController;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16705xc
    @Nullable
    /* renamed from: f */
    public final Toggle mo54099f() {
        Toggle locationControllerAppStateToggle;
        Iterator it = this.f46587b.iterator();
        do {
            locationControllerAppStateToggle = null;
            if (!it.hasNext()) {
                break;
            }
            LocationServiceExtension locationServiceExtension = ((ModuleServiceEntryPoint) it.next()).getLocationServiceExtension();
            if (locationServiceExtension != null) {
                locationControllerAppStateToggle = locationServiceExtension.getLocationControllerAppStateToggle();
            }
        } while (locationControllerAppStateToggle == null);
        return locationControllerAppStateToggle;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16705xc
    @NotNull
    /* renamed from: g */
    public final List<String> mo54100g() {
        List<String> listEmptyList;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f46587b;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = ((ModuleServiceEntryPoint) it.next()).getRemoteConfigExtensionConfiguration();
            if (remoteConfigExtensionConfiguration == null || (listEmptyList = remoteConfigExtensionConfiguration.getFeatures()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, listEmptyList);
        }
        return arrayList;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.AskForPermissionStrategyModuleProvider
    @NotNull
    public final PermissionStrategy getAskForPermissionStrategy() {
        return this.f46588c.getAskForPermissionStrategy();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16705xc
    @NotNull
    /* renamed from: a */
    public final List<ModuleServicesDatabase> mo54092a() {
        Object objValueOf;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = this.f46587b;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ModuleServiceEntryPoint moduleServiceEntryPoint = (ModuleServiceEntryPoint) it.next();
            try {
                ModuleServicesDatabase moduleServicesDatabase = moduleServiceEntryPoint.getModuleServicesDatabase();
                objValueOf = moduleServicesDatabase != null ? Boolean.valueOf(arrayList.add(moduleServicesDatabase)) : null;
            } catch (Throwable th2) {
                hashSet.add(moduleServiceEntryPoint);
                String identifier = moduleServiceEntryPoint.getIdentifier();
                C16437mj c16437mj = AbstractC15824Ni.f46606a;
                Map mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(identifier, MapsKt.mapOf(TuplesKt.m57998to("db", ExceptionsKt.stackTraceToString(th2)))));
                c16437mj.getClass();
                c16437mj.m55109a(new C16387kj("module_errors", mapMapOf));
                objValueOf = Unit.INSTANCE;
            }
            if (objValueOf != null) {
                arrayList2.add(objValueOf);
            }
        }
        this.f46587b.removeAll(hashSet);
        return arrayList;
    }

    /* renamed from: a */
    public final void m54093a(@NotNull ModuleServiceEntryPoint<Object> moduleServiceEntryPoint) {
        this.f46587b.add(moduleServiceEntryPoint);
        if (Intrinsics.areEqual(this.f46586a, moduleServiceEntryPoint.getIdentifier()) && (moduleServiceEntryPoint instanceof AskForPermissionStrategyModuleProvider)) {
            this.f46588c = (AskForPermissionStrategyModuleProvider) moduleServiceEntryPoint;
        }
    }

    /* renamed from: a */
    public final void m54094a(@NotNull ServiceContext serviceContext, @NotNull C16539ql c16539ql) {
        HashSet hashSet = new HashSet();
        Iterator it = this.f46587b.iterator();
        while (it.hasNext()) {
            ModuleServiceEntryPoint moduleServiceEntryPoint = (ModuleServiceEntryPoint) it.next();
            try {
                moduleServiceEntryPoint.initServiceSide(serviceContext, new C15672Hc(new SdkIdentifiers(c16539ql.f48419d, c16539ql.f48416a, c16539ql.f48417b), new C16359jg(c16539ql.f48437v, c16539ql.f48436u), c16539ql.f48414B.get(moduleServiceEntryPoint.getIdentifier())));
                ModuleEventServiceHandlerFactory moduleEventServiceHandlerFactory = moduleServiceEntryPoint.getModuleEventServiceHandlerFactory();
                if (moduleEventServiceHandlerFactory != null) {
                    C15522Bc c15522Bc = C16278ga.f47728C.f47750t;
                    String identifier = moduleServiceEntryPoint.getIdentifier();
                    synchronized (c15522Bc) {
                        c15522Bc.f45918a.put(identifier, moduleEventServiceHandlerFactory);
                    }
                } else {
                    continue;
                }
            } catch (Throwable th2) {
                String identifier2 = moduleServiceEntryPoint.getIdentifier();
                C16437mj c16437mj = AbstractC15824Ni.f46606a;
                Map mapMapOf = MapsKt.mapOf(TuplesKt.m57998to(identifier2, MapsKt.mapOf(TuplesKt.m57998to(UCCore.LEGACY_EVENT_INIT, ExceptionsKt.stackTraceToString(th2)))));
                c16437mj.getClass();
                c16437mj.m55109a(new C16387kj("module_errors", mapMapOf));
                hashSet.add(moduleServiceEntryPoint);
            }
        }
        this.f46587b.removeAll(hashSet);
    }
}
