package com.taobao.accs.p119ut.monitor;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.statistics.DBHelper;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UtilityImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import p009a5.AbstractC0115a;

/* loaded from: classes.dex */
public class TrafficsMonitor {
    private static final int CACHE_COUNT = 10;
    private static final String DIMENSION_BIZID = "bizId";
    private static final String DIMENSION_DATE = "date";
    private static final String DIMENSION_HOST = "host";
    private static final String DIMENSION_ISBACKGROUND = "isBackground";
    private static final String MEASURE_SIZE = "size";
    private static final String MODULE = "NetworkSDK";
    private static final String MONITOR_POINT = "TrafficStats";
    private static final String TAG = "TrafficsMonitor";
    private Context mContext;
    private Map<String, List<TrafficInfo>> trafficMap = new HashMap();
    private Map<String, String> bidMap = new HashMap<String, String>() { // from class: com.taobao.accs.ut.monitor.TrafficsMonitor.1
        private static final long serialVersionUID = 1;

        {
            put("im", "512");
            put("motu", "513");
            put("acds", "514");
            put(GlobalClientInfo.AGOO_SERVICE_ID, "515");
            put(AgooConstants.AGOO_SERVICE_AGOOACK, "515");
            put("agooTokenReport", "515");
            put("accsSelf", "1000");
        }
    };
    private int count = 0;
    private String lastSaveDay = "";

    @Monitor(module = TrafficsMonitor.MODULE, monitorPoint = TrafficsMonitor.MONITOR_POINT)
    /* loaded from: classes5.dex */
    public static class StatTrafficMonitor extends BaseMonitor {

        @Dimension
        public String bizId;

        @Dimension
        public String date;

        @Dimension
        public String host;

        @Dimension
        public boolean isBackground;

        @Dimension
        public String serviceId;

        @Measure
        public long size;
    }

    public TrafficsMonitor(Context context) {
        this.mContext = context;
    }

    private void commit() {
        List<TrafficInfo> traffics = DBHelper.getInstance(this.mContext).getTraffics(false);
        if (traffics == null) {
            return;
        }
        try {
            for (TrafficInfo trafficInfo : traffics) {
                if (trafficInfo != null) {
                    StatTrafficMonitor statTrafficMonitor = new StatTrafficMonitor();
                    statTrafficMonitor.bizId = trafficInfo.bid;
                    statTrafficMonitor.date = trafficInfo.date;
                    statTrafficMonitor.host = trafficInfo.host;
                    statTrafficMonitor.isBackground = trafficInfo.isBackground;
                    statTrafficMonitor.size = trafficInfo.trafficSize;
                    AbstractC0115a.m388b().mo392c(statTrafficMonitor);
                }
            }
            DBHelper.getInstance(this.mContext).clearTraffics();
        } catch (Throwable th2) {
            ALog.m46595e("", th2.toString(), new Object[0]);
            th2.printStackTrace();
        }
    }

    private void saveTraffics() {
        String str;
        boolean z11;
        synchronized (this.trafficMap) {
            try {
                String day = UtilityImpl.formatDay(System.currentTimeMillis());
                if (TextUtils.isEmpty(this.lastSaveDay) || this.lastSaveDay.equals(day)) {
                    str = day;
                    z11 = false;
                } else {
                    str = this.lastSaveDay;
                    z11 = true;
                }
                Iterator<String> it = this.trafficMap.keySet().iterator();
                while (it.hasNext()) {
                    for (TrafficInfo trafficInfo : this.trafficMap.get(it.next())) {
                        if (trafficInfo != null) {
                            DBHelper dBHelper = DBHelper.getInstance(this.mContext);
                            String str2 = trafficInfo.host;
                            String str3 = trafficInfo.serviceId;
                            dBHelper.onTraffics(str2, str3, this.bidMap.get(str3), trafficInfo.isBackground, trafficInfo.trafficSize, str);
                        }
                    }
                }
                ALog.Level level = ALog.Level.D;
                if (ALog.isPrintLog(level)) {
                    ALog.m46593d(TAG, "savetoDay:" + str + " saveTraffics" + this.trafficMap.toString(), new Object[0]);
                }
                if (z11) {
                    this.trafficMap.clear();
                    commit();
                } else if (ALog.isPrintLog(level)) {
                    ALog.m46593d(TAG, "no need commit lastsaveDay:" + this.lastSaveDay + " currday:" + day, new Object[0]);
                }
                this.lastSaveDay = day;
                this.count = 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addTrafficInfo(TrafficInfo trafficInfo) {
        String str;
        if (trafficInfo == null || trafficInfo.host == null || trafficInfo.trafficSize <= 0) {
            return;
        }
        trafficInfo.serviceId = TextUtils.isEmpty(trafficInfo.serviceId) ? "accsSelf" : trafficInfo.serviceId;
        synchronized (this.trafficMap) {
            try {
                String str2 = this.bidMap.get(trafficInfo.serviceId);
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                trafficInfo.bid = str2;
                ALog.isPrintLog(ALog.Level.D);
                List<TrafficInfo> arrayList = this.trafficMap.get(str2);
                if (arrayList != null) {
                    Iterator<TrafficInfo> it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            arrayList.add(trafficInfo);
                            break;
                        }
                        TrafficInfo next = it.next();
                        if (next.isBackground == trafficInfo.isBackground && (str = next.host) != null && str.equals(trafficInfo.host)) {
                            next.trafficSize += trafficInfo.trafficSize;
                            break;
                        }
                    }
                } else {
                    arrayList = new ArrayList<>();
                    arrayList.add(trafficInfo);
                }
                this.trafficMap.put(str2, arrayList);
                int i11 = this.count + 1;
                this.count = i11;
                if (i11 >= 10) {
                    saveTraffics();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void restoreTraffics() {
        try {
            synchronized (this.trafficMap) {
                this.trafficMap.clear();
            }
            List<TrafficInfo> traffics = DBHelper.getInstance(this.mContext).getTraffics(true);
            if (traffics == null) {
                return;
            }
            Iterator<TrafficInfo> it = traffics.iterator();
            while (it.hasNext()) {
                addTrafficInfo(it.next());
            }
        } catch (Exception e11) {
            ALog.m46599w(TAG, e11.toString(), new Object[0]);
        }
    }

    /* loaded from: classes5.dex */
    public static class TrafficInfo {
        String bid;
        String date;
        String host;
        boolean isBackground;
        String serviceId;
        long trafficSize;

        public TrafficInfo(String str, boolean z11, String str2, long j11) {
            this.serviceId = str;
            this.isBackground = z11;
            this.host = str2;
            this.trafficSize = j11;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("date:" + this.date);
            sb2.append(" ");
            sb2.append("bizId:" + this.bid);
            sb2.append(" ");
            sb2.append("serviceId:" + this.serviceId);
            sb2.append(" ");
            sb2.append("host:" + this.host);
            sb2.append(" ");
            sb2.append("isBackground:" + this.isBackground);
            sb2.append(" ");
            sb2.append("size:" + this.trafficSize);
            return sb2.toString();
        }

        public TrafficInfo(String str, String str2, String str3, boolean z11, String str4, long j11) {
            this.date = str;
            this.bid = str2;
            this.serviceId = str3;
            this.isBackground = z11;
            this.host = str4;
            this.trafficSize = j11;
        }
    }
}
