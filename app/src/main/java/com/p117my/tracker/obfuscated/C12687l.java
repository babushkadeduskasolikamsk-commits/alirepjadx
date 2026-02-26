package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: com.my.tracker.obfuscated.l */
/* loaded from: classes5.dex */
public final class C12687l {

    /* renamed from: b */
    public static int f38065b = 5;

    /* renamed from: a */
    private volatile boolean f38066a = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m46080a(ScanResult scanResult, ScanResult scanResult2) {
        return Integer.compare(scanResult2.level, scanResult.level);
    }

    /* renamed from: c */
    public void m46096c(C12696n0 c12696n0, Context context) {
        if (this.f38066a) {
            m46081a(c12696n0, context);
            m46092b(c12696n0, context);
        }
    }

    /* renamed from: a */
    public void m46093a(Context context) {
    }

    /* renamed from: b */
    public void m46095b(Context context) {
    }

    /* renamed from: a */
    public static void m46081a(C12696n0 c12696n0, Context context) {
        List<CellInfo> allCellInfo;
        if (Build.VERSION.SDK_INT < 29) {
            if (!C12676i0.m46057a("android.permission.ACCESS_COARSE_LOCATION", context)) {
                C12728v0.m46439a("EnvironmentParamsDataProvider: can't access information");
                return;
            }
        } else if (!C12676i0.m46057a("android.permission.ACCESS_FINE_LOCATION", context)) {
            C12728v0.m46439a("EnvironmentParamsDataProvider: can't access information");
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && (allCellInfo = telephonyManager.getAllCellInfo()) != null && !allCellInfo.isEmpty()) {
                boolean z11 = true;
                for (CellInfo cellInfo : allCellInfo) {
                    if (cellInfo.isRegistered()) {
                        if (cellInfo instanceof CellInfoCdma) {
                            m46082a(c12696n0, (CellInfoCdma) cellInfo);
                        } else if (cellInfo instanceof CellInfoGsm) {
                            m46083a(c12696n0, (CellInfoGsm) cellInfo);
                        } else if (cellInfo instanceof CellInfoLte) {
                            m46084a(c12696n0, (CellInfoLte) cellInfo);
                        } else {
                            int i11 = Build.VERSION.SDK_INT;
                            if (cellInfo instanceof CellInfoWcdma) {
                                m46087a(c12696n0, (CellInfoWcdma) cellInfo);
                            } else if (i11 >= 29 && C12672h1.m46053a(cellInfo)) {
                                m46086a(c12696n0, C12677i1.m46058a(cellInfo));
                            } else if (i11 >= 29 && C12681j1.m46069a(cellInfo)) {
                                m46085a(c12696n0, C12685k1.m46079a(cellInfo));
                            }
                        }
                        z11 = false;
                    }
                }
                if (z11) {
                    m46088a(c12696n0, telephonyManager);
                }
            }
        } catch (Throwable th2) {
            C12728v0.m46440a("EnvironmentParamsDataProvider: exception during collecting c-info", th2);
        }
    }

    /* renamed from: b */
    public static void m46092b(C12696n0 c12696n0, Context context) {
        C12696n0 c12696n02;
        List<ScanResult> scanResults;
        if (C12676i0.m46057a("android.permission.ACCESS_WIFI_STATE", context)) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null && wifiManager.isWifiEnabled()) {
                    WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                    if (connectionInfo != null) {
                        c12696n02 = c12696n0;
                        c12696n02.m46263a(connectionInfo.getSSID(), connectionInfo.getBSSID(), connectionInfo.getRssi(), connectionInfo.getNetworkId(), connectionInfo.getLinkSpeed());
                    } else {
                        c12696n02 = c12696n0;
                    }
                    if ((Build.VERSION.SDK_INT < 24 || C12676i0.m46057a("android.permission.ACCESS_FINE_LOCATION", context) || C12676i0.m46057a("android.permission.ACCESS_COARSE_LOCATION", context)) && (scanResults = wifiManager.getScanResults()) != null && !scanResults.isEmpty()) {
                        Collections.sort(scanResults, new Comparator() { // from class: com.my.tracker.obfuscated.n1
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                return C12687l.m46080a((ScanResult) obj, (ScanResult) obj2);
                            }
                        });
                        int iMin = Math.min(scanResults.size(), f38065b);
                        for (int i11 = 0; i11 < iMin; i11++) {
                            ScanResult scanResult = scanResults.get(i11);
                            c12696n02.m46262a(scanResult.SSID, scanResult.BSSID, scanResult.level);
                        }
                    }
                }
            } catch (Throwable th2) {
                C12728v0.m46440a("EnvironmentParamsDataProvider: exception during collecting w-info", th2);
            }
        }
    }

    /* renamed from: a */
    public static void m46082a(C12696n0 c12696n0, CellInfoCdma cellInfoCdma) {
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        CellSignalStrengthCdma cellSignalStrength = cellInfoCdma.getCellSignalStrength();
        c12696n0.m46255a(cellIdentity.getNetworkId(), cellIdentity.getSystemId(), cellIdentity.getBasestationId(), cellIdentity.getLatitude(), cellIdentity.getLongitude(), cellSignalStrength.getCdmaLevel(), cellSignalStrength.getCdmaDbm(), cellSignalStrength.getCdmaEcio(), cellSignalStrength.getEvdoLevel(), cellSignalStrength.getEvdoDbm(), cellSignalStrength.getEvdoEcio(), cellSignalStrength.getEvdoSnr());
    }

    /* renamed from: a */
    public static void m46083a(C12696n0 c12696n0, CellInfoGsm cellInfoGsm) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
        int i11 = Build.VERSION.SDK_INT;
        c12696n0.m46265a(i11 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i11 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellIdentity.getCid(), cellIdentity.getLac(), i11 >= 24 ? cellIdentity.getArfcn() : Integer.MAX_VALUE, i11 >= 24 ? cellIdentity.getBsic() : Integer.MAX_VALUE, cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel(), i11 >= 26 ? cellSignalStrength.getTimingAdvance() : Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static void m46084a(C12696n0 c12696n0, CellInfoLte cellInfoLte) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
        int i11 = Build.VERSION.SDK_INT;
        c12696n0.m46278b(i11 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i11 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellIdentity.getCi(), cellIdentity.getTac(), i11 >= 24 ? cellIdentity.getEarfcn() : Integer.MAX_VALUE, i11 >= 24 ? cellIdentity.getPci() : Integer.MAX_VALUE, cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel(), i11 >= 26 ? cellSignalStrength.getTimingAdvance() : Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static void m46085a(C12696n0 c12696n0, CellInfoNr cellInfoNr) {
        CellIdentityNr cellIdentityNrM46137a = C12689l1.m46137a(cellInfoNr.getCellIdentity());
        CellSignalStrengthNr cellSignalStrengthNrM46245a = C12693m1.m46245a(cellInfoNr.getCellSignalStrength());
        c12696n0.m46266a(cellIdentityNrM46137a.getMccString(), cellIdentityNrM46137a.getMncString(), cellIdentityNrM46137a.getNci(), cellIdentityNrM46137a.getTac(), cellIdentityNrM46137a.getNrarfcn(), cellIdentityNrM46137a.getPci(), cellSignalStrengthNrM46245a.getLevel(), cellSignalStrengthNrM46245a.getDbm(), cellSignalStrengthNrM46245a.getAsuLevel());
    }

    /* renamed from: a */
    public static void m46086a(C12696n0 c12696n0, CellInfoTdscdma cellInfoTdscdma) {
        CellIdentityTdscdma cellIdentity = cellInfoTdscdma.getCellIdentity();
        CellSignalStrengthTdscdma cellSignalStrength = cellInfoTdscdma.getCellSignalStrength();
        c12696n0.m46264a(cellIdentity.getMccString(), cellIdentity.getMncString(), cellIdentity.getCid(), cellIdentity.getLac(), cellIdentity.getUarfcn(), cellIdentity.getCpid(), cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel());
    }

    /* renamed from: a */
    public static void m46087a(C12696n0 c12696n0, CellInfoWcdma cellInfoWcdma) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        CellSignalStrengthWcdma cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
        int i11 = Build.VERSION.SDK_INT;
        c12696n0.m46277b(i11 >= 28 ? cellIdentity.getMccString() : String.valueOf(cellIdentity.getMcc()), i11 >= 28 ? cellIdentity.getMncString() : String.valueOf(cellIdentity.getMnc()), cellIdentity.getCid(), cellIdentity.getLac(), i11 >= 24 ? cellIdentity.getUarfcn() : Integer.MAX_VALUE, i11 >= 24 ? cellIdentity.getPsc() : Integer.MAX_VALUE, cellSignalStrength.getLevel(), cellSignalStrength.getDbm(), cellSignalStrength.getAsuLevel());
    }

    /* renamed from: a */
    public static void m46088a(C12696n0 c12696n0, TelephonyManager telephonyManager) {
        String str;
        String str2;
        String strSubstring;
        CellLocation cellLocation = telephonyManager.getCellLocation();
        if (cellLocation instanceof GsmCellLocation) {
            String networkOperator = telephonyManager.getNetworkOperator();
            String strSubstring2 = null;
            if (TextUtils.isEmpty(networkOperator)) {
                str = null;
                str2 = null;
            } else {
                try {
                    strSubstring = networkOperator.substring(0, 3);
                    try {
                        strSubstring2 = networkOperator.substring(3);
                    } catch (Throwable unused) {
                        C12728v0.m46439a("EnvironmentParamsDataProvider: unable to substring network operator " + networkOperator);
                        str = strSubstring;
                        str2 = strSubstring2;
                        GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                        c12696n0.m46265a(str, str2, gsmCellLocation.getCid(), gsmCellLocation.getLac(), Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
                    }
                } catch (Throwable unused2) {
                    strSubstring = null;
                }
                str = strSubstring;
                str2 = strSubstring2;
            }
            GsmCellLocation gsmCellLocation2 = (GsmCellLocation) cellLocation;
            c12696n0.m46265a(str, str2, gsmCellLocation2.getCid(), gsmCellLocation2.getLac(), Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
    }

    /* renamed from: a */
    public void m46094a(boolean z11) {
        this.f38066a = z11;
    }

    /* renamed from: a */
    public static boolean m46089a(int i11) {
        return Integer.MAX_VALUE != i11;
    }

    /* renamed from: a */
    public static boolean m46090a(long j11) {
        return LongCompanionObject.MAX_VALUE != j11;
    }
}
