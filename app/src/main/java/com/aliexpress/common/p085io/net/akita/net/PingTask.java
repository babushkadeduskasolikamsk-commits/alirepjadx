package com.aliexpress.common.p085io.net.akita.net;

import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p010a6.C0124e;
import p616t5.InterfaceC21758d;
import p616t5.InterfaceC21760f;
import p616t5.InterfaceC21761g;
import p616t5.InterfaceC21762h;
import p616t5.InterfaceC21763i;
import p805z5.C23334a;

/* loaded from: classes4.dex */
public class PingTask implements Runnable {
    private static final String FROM_PING = "From";
    private static final String LINE_CONNECTOR = "|";
    private static final String PARENTHESE_CLOSE_PING = ")";
    private static final String PARENTHESE_OPEN_PING = "(";
    private static final String PING = "PING";
    private static final String SMALL_FROM_PING = "from";
    private static final String TAG = "PingTask";
    private static final String TIME_PING = "time=";
    private static final String WORD_CONNECTOR = "-";
    private long elapsedTime;
    private String host;
    private String ipToPing;
    private PingFinishCallback pingFinishCallback;
    private int timeOut;
    private int ttlMax;
    private String type;
    private String uri;

    public class NetCallback implements InterfaceC21758d, InterfaceC21761g, InterfaceC21760f {
        public NetCallback() {
        }

        @Override // p616t5.InterfaceC21760f
        public void onDataReceived(InterfaceC21763i interfaceC21763i, Object obj) {
            AbstractC8190i.m30868f(PingTask.TAG, "[onDataReceived] event:" + interfaceC21763i, new Object[0]);
        }

        @Override // p616t5.InterfaceC21758d
        public void onFinished(InterfaceC21762h interfaceC21762h, Object obj) {
            AbstractC8190i.m30868f(PingTask.TAG, "[onFinished] event:" + interfaceC21762h, new Object[0]);
        }

        @Override // p616t5.InterfaceC21761g
        public boolean onResponseCode(int i11, Map<String, List<String>> map, Object obj) {
            AbstractC8190i.m30868f(PingTask.TAG, "[onResponseCode] code:" + i11 + " header" + map, new Object[0]);
            return false;
        }
    }

    public PingTask(int i11, int i12, String str, String str2, String str3, PingFinishCallback pingFinishCallback) {
        this.timeOut = i11;
        this.ttlMax = i12;
        this.host = str;
        this.uri = str2;
        this.type = str3;
        this.pingFinishCallback = pingFinishCallback;
    }

    private String launchPing(String str, int i11) throws IOException {
        String str2 = "ping -w %d -c 1 ";
        if (i11 > 0) {
            str2 = "ping -w %d -c 1 -t %d ";
        }
        String str3 = String.format(str2, Integer.valueOf(this.timeOut), Integer.valueOf(i11));
        long jNanoTime = System.nanoTime();
        Process processExec = Runtime.getRuntime().exec(str3 + str);
        InputStreamReader inputStreamReader = new InputStreamReader(processExec.getInputStream());
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        String str4 = "";
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                str4 = str4 + line + "\n";
            } else {
                try {
                    try {
                        break;
                    } catch (Exception e11) {
                        AbstractC8190i.m30864b(TAG, "destroy error", e11, new Object[0]);
                    }
                } catch (IllegalThreadStateException unused) {
                    processExec.destroy();
                }
            }
        }
        processExec.exitValue();
        this.elapsedTime = (System.nanoTime() - jNanoTime) / 1000000;
        if (i11 == 0) {
            this.ipToPing = parseIpToPingFromPing(str4);
            AbstractC8190i.m30868f(TAG, "modify ipToPing " + this.ipToPing, new Object[0]);
        }
        try {
            bufferedReader.close();
            inputStreamReader.close();
        } catch (Exception e12) {
            AbstractC8190i.m30866d("", e12, new Object[0]);
        }
        return str4;
    }

    private String parseIpFromPing(String str) {
        if (!str.contains(FROM_PING) && !str.contains("from")) {
            return "";
        }
        int iIndexOf = str.indexOf(FROM_PING);
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("from");
        }
        String strSubstring = str.substring(iIndexOf + 5);
        if (strSubstring.contains(PARENTHESE_OPEN_PING)) {
            return strSubstring.substring(strSubstring.indexOf(PARENTHESE_OPEN_PING) + 1, strSubstring.indexOf(PARENTHESE_CLOSE_PING));
        }
        String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf("\n"));
        return strSubstring2.substring(0, strSubstring2.contains(StringUtils.PROCESS_POSTFIX_DELIMITER) ? strSubstring2.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER) : strSubstring2.indexOf(" "));
    }

    private String parseIpToPingFromPing(String str) {
        if (!str.contains(PING)) {
            return "";
        }
        return str.substring(str.indexOf(PARENTHESE_OPEN_PING) + 1, str.indexOf(PARENTHESE_CLOSE_PING));
    }

    private String parseTimeFromPing(String str) {
        if (!str.contains(TIME_PING)) {
            return "";
        }
        String strSubstring = str.substring(str.indexOf(TIME_PING) + 5);
        return strSubstring.substring(0, strSubstring.indexOf(" "));
    }

    public String getUri() {
        return this.uri;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC8190i.m30868f(TAG, "run ", new Object[0]);
            ArrayList<TracerouteItem> arrayList = new ArrayList();
            int i11 = 0;
            while (i11 <= this.ttlMax) {
                String strLaunchPing = launchPing(i11 == 0 ? this.host : this.ipToPing, i11);
                String ipFromPing = parseIpFromPing(strLaunchPing);
                String timeFromPing = parseTimeFromPing(strLaunchPing);
                if (AbstractC8194m.m30883d(timeFromPing)) {
                    timeFromPing = "" + this.elapsedTime;
                }
                TracerouteItem tracerouteItem = new TracerouteItem(ipFromPing, timeFromPing, i11);
                arrayList.add(tracerouteItem);
                String str = tracerouteItem.f23978ip;
                if (str != null && str.equals(this.ipToPing) && i11 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
            StringBuilder sb2 = new StringBuilder(this.host);
            for (TracerouteItem tracerouteItem2 : arrayList) {
                sb2.append(LINE_CONNECTOR);
                sb2.append(tracerouteItem2.f23978ip + WORD_CONNECTOR + tracerouteItem2.time);
            }
            this.pingFinishCallback.callback(sb2.toString());
        } catch (Exception e11) {
            AbstractC8190i.m30866d(TAG, e11, new Object[0]);
        }
    }

    public void sendNetworkRequest() {
        try {
            C23334a c23334a = new C23334a(AbstractC8160a.m30717b());
            String str = "https://" + this.host + "/" + this.uri;
            AbstractC8190i.m30868f(TAG, "sendNetworkRequest " + str, new Object[0]);
            c23334a.mo69597a(new C0124e(str), AbstractC8160a.m30717b(), null, new NetCallback());
        } catch (Exception unused) {
        }
    }

    public void setUri(String str) {
        this.uri = str;
    }
}
