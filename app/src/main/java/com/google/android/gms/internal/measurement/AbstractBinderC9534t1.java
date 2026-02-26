package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.HashMap;
import p764y.C23082f;
import q00.InterfaceC20340a;

/* renamed from: com.google.android.gms.internal.measurement.t1 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9534t1 extends AbstractBinderC9465p0 implements InterfaceC9551u1 {
    public AbstractBinderC9534t1() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC9551u1 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9551u1 ? (InterfaceC9551u1) iInterfaceQueryLocalInterface : new C9517s1(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC9465p0
    /* renamed from: u */
    public final boolean mo34802u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        InterfaceC9599x1 c9567v1 = null;
        InterfaceC9213a2 c9615y1 = null;
        InterfaceC9599x1 c9567v12 = null;
        InterfaceC9599x1 c9567v13 = null;
        InterfaceC9599x1 c9567v14 = null;
        InterfaceC9599x1 c9567v15 = null;
        InterfaceC9264d2 c9230b2 = null;
        InterfaceC9264d2 c9230b22 = null;
        InterfaceC9264d2 c9230b23 = null;
        InterfaceC9599x1 c9567v16 = null;
        InterfaceC9599x1 c9567v17 = null;
        InterfaceC9599x1 c9567v18 = null;
        InterfaceC9599x1 c9567v19 = null;
        InterfaceC9599x1 c9567v110 = null;
        InterfaceC9599x1 c9567v111 = null;
        InterfaceC9298f2 c9281e2 = null;
        InterfaceC9599x1 c9567v112 = null;
        InterfaceC9599x1 c9567v113 = null;
        InterfaceC9599x1 c9567v114 = null;
        InterfaceC9599x1 c9567v115 = null;
        InterfaceC9599x1 c9567v116 = null;
        switch (i11) {
            case 1:
                InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                zzdd zzddVar = (zzdd) AbstractC9482q0.m35415b(parcel, zzdd.CREATOR);
                long j11 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                initialize(interfaceC20340aM65071B2, zzddVar, j11);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                boolean zM35414a = AbstractC9482q0.m35414a(parcel);
                boolean zM35414a2 = AbstractC9482q0.m35414a(parcel);
                long j12 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                logEvent(string, string2, bundle, zM35414a, zM35414a2, j12);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v1 = iInterfaceQueryLocalInterface instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface : new C9567v1(strongBinder);
                }
                long j13 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                logEventAndBundle(string3, string4, bundle2, c9567v1, j13);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                InterfaceC20340a interfaceC20340aM65071B22 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                boolean zM35414a3 = AbstractC9482q0.m35414a(parcel);
                long j14 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setUserProperty(string5, string6, interfaceC20340aM65071B22, zM35414a3, j14);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zM35414a4 = AbstractC9482q0.m35414a(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v116 = iInterfaceQueryLocalInterface2 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface2 : new C9567v1(strongBinder2);
                }
                AbstractC9482q0.m35419f(parcel);
                getUserProperties(string7, string8, zM35414a4, c9567v116);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v115 = iInterfaceQueryLocalInterface3 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface3 : new C9567v1(strongBinder3);
                }
                AbstractC9482q0.m35419f(parcel);
                getMaxUserProperties(string9, c9567v115);
                break;
            case 7:
                String string10 = parcel.readString();
                long j15 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setUserId(string10, j15);
                break;
            case 8:
                Bundle bundle3 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setConditionalUserProperty(bundle3, j16);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v114 = iInterfaceQueryLocalInterface4 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface4 : new C9567v1(strongBinder4);
                }
                AbstractC9482q0.m35419f(parcel);
                getConditionalUserProperties(string13, string14, c9567v114);
                break;
            case 11:
                boolean zM35414a5 = AbstractC9482q0.m35414a(parcel);
                long j17 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setMeasurementEnabled(zM35414a5, j17);
                break;
            case 12:
                long j18 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                resetAnalyticsData(j18);
                break;
            case 13:
                long j19 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setMinimumSessionDuration(j19);
                break;
            case 14:
                long j21 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setSessionTimeoutDuration(j21);
                break;
            case 15:
                InterfaceC20340a interfaceC20340aM65071B23 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j22 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setCurrentScreen(interfaceC20340aM65071B23, string15, string16, j22);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v113 = iInterfaceQueryLocalInterface5 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface5 : new C9567v1(strongBinder5);
                }
                AbstractC9482q0.m35419f(parcel);
                getCurrentScreenName(c9567v113);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v112 = iInterfaceQueryLocalInterface6 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface6 : new C9567v1(strongBinder6);
                }
                AbstractC9482q0.m35419f(parcel);
                getCurrentScreenClass(c9567v112);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    c9281e2 = iInterfaceQueryLocalInterface7 instanceof InterfaceC9298f2 ? (InterfaceC9298f2) iInterfaceQueryLocalInterface7 : new C9281e2(strongBinder7);
                }
                AbstractC9482q0.m35419f(parcel);
                setInstanceIdProvider(c9281e2);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v111 = iInterfaceQueryLocalInterface8 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface8 : new C9567v1(strongBinder8);
                }
                AbstractC9482q0.m35419f(parcel);
                getCachedAppInstanceId(c9567v111);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v110 = iInterfaceQueryLocalInterface9 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface9 : new C9567v1(strongBinder9);
                }
                AbstractC9482q0.m35419f(parcel);
                getAppInstanceId(c9567v110);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v19 = iInterfaceQueryLocalInterface10 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface10 : new C9567v1(strongBinder10);
                }
                AbstractC9482q0.m35419f(parcel);
                getGmpAppId(c9567v19);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v18 = iInterfaceQueryLocalInterface11 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface11 : new C9567v1(strongBinder11);
                }
                AbstractC9482q0.m35419f(parcel);
                generateEventId(c9567v18);
                break;
            case 23:
                String string17 = parcel.readString();
                long j23 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                beginAdUnitExposure(string17, j23);
                break;
            case 24:
                String string18 = parcel.readString();
                long j24 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                endAdUnitExposure(string18, j24);
                break;
            case 25:
                InterfaceC20340a interfaceC20340aM65071B24 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                long j25 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityStarted(interfaceC20340aM65071B24, j25);
                break;
            case 26:
                InterfaceC20340a interfaceC20340aM65071B25 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityStopped(interfaceC20340aM65071B25, j26);
                break;
            case C16177c9.f47433J /* 27 */:
                InterfaceC20340a interfaceC20340aM65071B26 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                long j27 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityCreated(interfaceC20340aM65071B26, bundle5, j27);
                break;
            case 28:
                InterfaceC20340a interfaceC20340aM65071B27 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityDestroyed(interfaceC20340aM65071B27, j28);
                break;
            case C16177c9.f47434K /* 29 */:
                InterfaceC20340a interfaceC20340aM65071B28 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                long j29 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityPaused(interfaceC20340aM65071B28, j29);
                break;
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                InterfaceC20340a interfaceC20340aM65071B29 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                long j31 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityResumed(interfaceC20340aM65071B29, j31);
                break;
            case 31:
                InterfaceC20340a interfaceC20340aM65071B210 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v17 = iInterfaceQueryLocalInterface12 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface12 : new C9567v1(strongBinder12);
                }
                long j32 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivitySaveInstanceState(interfaceC20340aM65071B210, c9567v17, j32);
                break;
            case 32:
                Bundle bundle6 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v16 = iInterfaceQueryLocalInterface13 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface13 : new C9567v1(strongBinder13);
                }
                long j33 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                performAction(bundle6, c9567v16, j33);
                break;
            case 33:
                int i13 = parcel.readInt();
                String string19 = parcel.readString();
                InterfaceC20340a interfaceC20340aM65071B211 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                InterfaceC20340a interfaceC20340aM65071B212 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                InterfaceC20340a interfaceC20340aM65071B213 = InterfaceC20340a.a.m65071B2(parcel.readStrongBinder());
                AbstractC9482q0.m35419f(parcel);
                logHealthData(i13, string19, interfaceC20340aM65071B211, interfaceC20340aM65071B212, interfaceC20340aM65071B213);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c9230b23 = iInterfaceQueryLocalInterface14 instanceof InterfaceC9264d2 ? (InterfaceC9264d2) iInterfaceQueryLocalInterface14 : new C9230b2(strongBinder14);
                }
                AbstractC9482q0.m35419f(parcel);
                setEventInterceptor(c9230b23);
                break;
            case C16177c9.f47435L /* 35 */:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c9230b22 = iInterfaceQueryLocalInterface15 instanceof InterfaceC9264d2 ? (InterfaceC9264d2) iInterfaceQueryLocalInterface15 : new C9230b2(strongBinder15);
                }
                AbstractC9482q0.m35419f(parcel);
                registerOnMeasurementEventListener(c9230b22);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c9230b2 = iInterfaceQueryLocalInterface16 instanceof InterfaceC9264d2 ? (InterfaceC9264d2) iInterfaceQueryLocalInterface16 : new C9230b2(strongBinder16);
                }
                AbstractC9482q0.m35419f(parcel);
                unregisterOnMeasurementEventListener(c9230b2);
                break;
            case 37:
                HashMap mapM35418e = AbstractC9482q0.m35418e(parcel);
                AbstractC9482q0.m35419f(parcel);
                initForTests(mapM35418e);
                break;
            case C16177c9.f47436M /* 38 */:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v15 = iInterfaceQueryLocalInterface17 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface17 : new C9567v1(strongBinder17);
                }
                int i14 = parcel.readInt();
                AbstractC9482q0.m35419f(parcel);
                getTestFlag(c9567v15, i14);
                break;
            case 39:
                boolean zM35414a6 = AbstractC9482q0.m35414a(parcel);
                AbstractC9482q0.m35419f(parcel);
                setDataCollectionEnabled(zM35414a6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v14 = iInterfaceQueryLocalInterface18 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface18 : new C9567v1(strongBinder18);
                }
                AbstractC9482q0.m35419f(parcel);
                isDataCollectionEnabled(c9567v14);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case C16177c9.f47438O /* 42 */:
                Bundle bundle7 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j34 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                clearMeasurementEnabled(j34);
                break;
            case 44:
                Bundle bundle8 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                long j35 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setConsent(bundle8, j35);
                break;
            case 45:
                Bundle bundle9 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                long j36 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setConsentThirdParty(bundle9, j36);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v13 = iInterfaceQueryLocalInterface19 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface19 : new C9567v1(strongBinder19);
                }
                AbstractC9482q0.m35419f(parcel);
                getSessionId(c9567v13);
                break;
            case 48:
                Intent intent = (Intent) AbstractC9482q0.m35415b(parcel, Intent.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                setSgtmDebugInfo(intent);
                break;
            case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                zzdf zzdfVar = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j37 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                setCurrentScreenByScionActivityInfo(zzdfVar, string20, string21, j37);
                break;
            case 51:
                zzdf zzdfVar2 = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                long j38 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityStartedByScionActivityInfo(zzdfVar2, j38);
                break;
            case 52:
                zzdf zzdfVar3 = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                long j39 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityStoppedByScionActivityInfo(zzdfVar3, j39);
                break;
            case 53:
                zzdf zzdfVar4 = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                Bundle bundle10 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                long j41 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityCreatedByScionActivityInfo(zzdfVar4, bundle10, j41);
                break;
            case 54:
                zzdf zzdfVar5 = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                long j42 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityDestroyedByScionActivityInfo(zzdfVar5, j42);
                break;
            case 55:
                zzdf zzdfVar6 = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                long j43 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityPausedByScionActivityInfo(zzdfVar6, j43);
                break;
            case 56:
                zzdf zzdfVar7 = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                long j44 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivityResumedByScionActivityInfo(zzdfVar7, j44);
                break;
            case 57:
                zzdf zzdfVar8 = (zzdf) AbstractC9482q0.m35415b(parcel, zzdf.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c9567v12 = iInterfaceQueryLocalInterface20 instanceof InterfaceC9599x1 ? (InterfaceC9599x1) iInterfaceQueryLocalInterface20 : new C9567v1(strongBinder20);
                }
                long j45 = parcel.readLong();
                AbstractC9482q0.m35419f(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(zzdfVar8, c9567v12, j45);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    c9615y1 = iInterfaceQueryLocalInterface21 instanceof InterfaceC9213a2 ? (InterfaceC9213a2) iInterfaceQueryLocalInterface21 : new C9615y1(strongBinder21);
                }
                AbstractC9482q0.m35419f(parcel);
                retrieveAndUploadBatches(c9615y1);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
