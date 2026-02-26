package com.alibaba.wireless.security.open.middletier.p066fc.p067ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import p315j$.util.Objects;

/* loaded from: classes.dex */
public final class LocalBroadcastManager {

    /* renamed from: f */
    private static final Object f16622f = new Object();

    /* renamed from: g */
    private static LocalBroadcastManager f16623g;

    /* renamed from: a */
    private final Context f16624a;

    /* renamed from: b */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f16625b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, ArrayList<ReceiverRecord>> f16626c = new HashMap<>();

    /* renamed from: d */
    private final ArrayList<BroadcastRecord> f16627d = new ArrayList<>();

    /* renamed from: e */
    private final Handler f16628e;

    /* loaded from: classes4.dex */
    public static class BroadcastRecord {

        /* renamed from: a */
        final Intent f16630a;

        /* renamed from: b */
        final ArrayList<ReceiverRecord> f16631b;

        public BroadcastRecord(Intent intent, ArrayList<ReceiverRecord> arrayList) {
            this.f16630a = intent;
            this.f16631b = arrayList;
        }
    }

    public static class ReceiverRecord {

        /* renamed from: a */
        final IntentFilter f16632a;

        /* renamed from: b */
        final BroadcastReceiver f16633b;

        /* renamed from: c */
        boolean f16634c;

        public ReceiverRecord(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f16632a = intentFilter;
            this.f16633b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.f16633b);
            sb2.append(" filter=");
            sb2.append(this.f16632a);
            sb2.append("}");
            return sb2.toString();
        }
    }

    private LocalBroadcastManager(Context context) {
        this.f16624a = context;
        this.f16628e = new Handler(context.getMainLooper()) { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.LocalBroadcastManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    LocalBroadcastManager.this.m19163a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19163a() {
        int size;
        BroadcastRecord[] broadcastRecordArr;
        while (true) {
            synchronized (this.f16625b) {
                try {
                    size = this.f16627d.size();
                    if (size <= 0) {
                        return;
                    }
                    broadcastRecordArr = new BroadcastRecord[size];
                    this.f16627d.toArray(broadcastRecordArr);
                    this.f16627d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i11 = 0; i11 < size; i11++) {
                BroadcastRecord broadcastRecord = broadcastRecordArr[i11];
                for (int i12 = 0; i12 < broadcastRecord.f16631b.size(); i12++) {
                    broadcastRecord.f16631b.get(i12).f16633b.onReceive(this.f16624a, broadcastRecord.f16630a);
                }
            }
        }
    }

    public static LocalBroadcastManager getInstance(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (f16622f) {
            try {
                if (f16623g == null) {
                    f16623g = new LocalBroadcastManager(context.getApplicationContext());
                }
                localBroadcastManager = f16623g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return localBroadcastManager;
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f16625b) {
            try {
                ReceiverRecord receiverRecord = new ReceiverRecord(intentFilter, broadcastReceiver);
                ArrayList<IntentFilter> arrayList = this.f16625b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f16625b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(intentFilter);
                for (int i11 = 0; i11 < intentFilter.countActions(); i11++) {
                    String action = intentFilter.getAction(i11);
                    ArrayList<ReceiverRecord> arrayList2 = this.f16626c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f16626c.put(action, arrayList2);
                    }
                    arrayList2.add(receiverRecord);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean sendBroadcast(Intent intent) {
        int iMatch;
        synchronized (this.f16625b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f16624a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z11 = (intent.getFlags() & 8) != 0;
                if (z11) {
                    intent.toString();
                }
                ArrayList<ReceiverRecord> arrayList = this.f16626c.get(intent.getAction());
                if (arrayList != null) {
                    if (z11) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        ReceiverRecord receiverRecord = arrayList.get(i11);
                        if (z11) {
                            Objects.toString(receiverRecord.f16632a);
                        }
                        if (!receiverRecord.f16634c && (iMatch = receiverRecord.f16632a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z11) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(receiverRecord);
                            receiverRecord.f16634c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                            ((ReceiverRecord) arrayList2.get(i12)).f16634c = false;
                        }
                        this.f16627d.add(new BroadcastRecord(intent, arrayList2));
                        if (!this.f16628e.hasMessages(1)) {
                            this.f16628e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void sendBroadcastSync(Intent intent) {
        if (sendBroadcast(intent)) {
            m19163a();
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f16625b) {
            try {
                ArrayList<IntentFilter> arrayListRemove = this.f16625b.remove(broadcastReceiver);
                if (arrayListRemove != null) {
                    for (int i11 = 0; i11 < arrayListRemove.size(); i11++) {
                        IntentFilter intentFilter = arrayListRemove.get(i11);
                        for (int i12 = 0; i12 < intentFilter.countActions(); i12++) {
                            String action = intentFilter.getAction(i12);
                            ArrayList<ReceiverRecord> arrayList = this.f16626c.get(action);
                            if (arrayList != null) {
                                int i13 = 0;
                                while (i13 < arrayList.size()) {
                                    if (arrayList.get(i13).f16633b == broadcastReceiver) {
                                        arrayList.remove(i13);
                                        i13--;
                                    }
                                    i13++;
                                }
                                if (arrayList.size() <= 0) {
                                    this.f16626c.remove(action);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
