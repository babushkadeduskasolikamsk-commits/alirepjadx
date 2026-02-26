package com.p125uc.webview.export.cyclone;

import android.os.AsyncTask;
import android.os.Environment;
import android.os.Process;
import android.util.Base64;
import android.webkit.ValueCallback;
import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;

@Constant
/* loaded from: classes5.dex */
public class Log {
    private static final String EXTRA_TAG = "cyclone.";
    public static final int LOG_LEVEL_D = 0;
    public static final int LOG_LEVEL_E = 3;
    public static final int LOG_LEVEL_I = 1;
    public static final int LOG_LEVEL_W = 2;
    private static final String TAG = "Log";
    private static final String[] LOG_LEVEL_TAG = {"d", "i", "w", "e"};
    private static final Integer CURRENT_PID = Integer.valueOf(Process.myPid());
    private static volatile boolean sEnabled = false;
    private static volatile boolean sDebug = false;
    private static volatile Logcat sLogcat = null;
    private static volatile CallbackChannel sCallbackChannel = null;
    private static volatile CachedLogs sCachedLogs = new CachedLogs();

    public static final class CachedLogs {
        private static final int MAX_SIZE = 512;
        private static final int MAX_SIZE_AFTER_EVICT = 460;
        private LinkedList<Message> mLogs = new LinkedList<>();

        private void evict() {
            while (this.mLogs.size() > MAX_SIZE_AFTER_EVICT) {
                this.mLogs.pop();
            }
        }

        public final void add(Message message) {
            synchronized (this) {
                try {
                    LinkedList<Message> linkedList = this.mLogs;
                    if (linkedList == null) {
                        return;
                    }
                    if (linkedList.size() > 512) {
                        evict();
                    }
                    this.mLogs.add(message);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final LinkedList<Message> take() {
            LinkedList<Message> linkedList;
            synchronized (this) {
                linkedList = this.mLogs;
                this.mLogs = null;
            }
            return linkedList;
        }
    }

    public static final class CallbackChannel {
        private static volatile ValueCallback<Object[]> mCallback;
        private static volatile boolean mIsRunning;
        private static volatile ConcurrentLinkedQueue<Message> mMessages;
        private final Runnable mTask;

        public CallbackChannel(ValueCallback<Object[]> valueCallback) {
            mIsRunning = false;
            mCallback = valueCallback;
            mMessages = new ConcurrentLinkedQueue<>();
            this.mTask = getAsyncTask();
        }

        private static Runnable getAsyncTask() {
            return new Runnable() { // from class: com.uc.webview.export.cyclone.Log.CallbackChannel.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ValueCallback valueCallback = CallbackChannel.mCallback;
                        if (valueCallback == null) {
                            CallbackChannel.mMessages.clear();
                            return;
                        }
                        do {
                            for (Message message = (Message) CallbackChannel.mMessages.poll(); message != null; message = (Message) CallbackChannel.mMessages.poll()) {
                                valueCallback.onReceiveValue(message.getAllInfo());
                            }
                            try {
                                Thread.sleep(200L);
                            } catch (InterruptedException e11) {
                                e11.printStackTrace();
                            }
                        } while (CallbackChannel.mMessages.peek() != null);
                    } catch (Throwable th2) {
                        try {
                            th2.printStackTrace();
                        } finally {
                            boolean unused = CallbackChannel.mIsRunning = false;
                        }
                    }
                }
            };
        }

        public final void call(Message message) {
            mMessages.add(message);
            if (mIsRunning) {
                return;
            }
            mIsRunning = true;
            AsyncTask.THREAD_POOL_EXECUTOR.execute(this.mTask);
        }
    }

    public static final class Logcat {
        private static final Method[] mMtds = new Method[4];

        static {
            try {
                Class<?> cls = Class.forName("android.util.Log");
                Class[] clsArr = {String.class, String.class, Throwable.class};
                initMethod(0, cls, clsArr);
                initMethod(1, cls, clsArr);
                initMethod(2, cls, clsArr);
                initMethod(3, cls, clsArr);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        private static void initMethod(int i11, Class cls, Class[] clsArr) {
            String str = Log.LOG_LEVEL_TAG[i11];
            try {
                try {
                    mMtds[i11] = cls.getDeclaredMethod(str, clsArr);
                } catch (Throwable unused) {
                    mMtds[i11] = cls.getMethod(str, clsArr);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        public static void rInfo(String str, String str2, Throwable th2) {
            try {
                mMtds[3].invoke(null, Log.EXTRA_TAG + str, str2, th2);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }

        public final void print(int i11, Message message) {
            try {
                mMtds[i11].invoke(null, message.getLogcatInfo());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static final class Message {
        private Object[] mInfo;

        public Message(int i11, String str, String str2, Throwable th2) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            Integer num = Log.CURRENT_PID;
            Integer numValueOf = Integer.valueOf(Process.myTid());
            String str3 = Log.LOG_LEVEL_TAG[i11];
            String str4 = Log.EXTRA_TAG;
            if (str != null) {
                str4 = Log.EXTRA_TAG + str;
            }
            this.mInfo = new Object[]{lValueOf, num, numValueOf, str3, str4, str2, th2};
        }

        public final Object[] getAllInfo() {
            return this.mInfo;
        }

        public final Object[] getLogcatInfo() {
            Object[] objArr = this.mInfo;
            return new Object[]{objArr[4], objArr[5], objArr[6]};
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Log.formatTime(((Long) this.mInfo[0]).longValue()));
            sb2.append(" ");
            sb2.append(this.mInfo[1]);
            sb2.append(" ");
            sb2.append(this.mInfo[2]);
            sb2.append(" ");
            sb2.append(this.mInfo[3]);
            sb2.append(" ");
            sb2.append(this.mInfo[4]);
            sb2.append(" ");
            sb2.append(this.mInfo[5]);
            Throwable th2 = (Throwable) this.mInfo[6];
            if (th2 != null) {
                sb2.append("\n");
                sb2.append(Log.getStackTraceString(th2));
            }
            return sb2.toString();
        }
    }

    static {
        checkLogConfig();
    }

    private static synchronized void checkLogConfig() {
        if (enabled()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            File file = new File(Environment.getExternalStorageDirectory(), "ucbslog");
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                if (new Date().before(new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).parse(new String(decryptLogConfigfile(bArr), Constants.ENCODING)))) {
                    sDebug = true;
                    setup(true, true, null);
                }
            }
        } catch (Throwable th2) {
            try {
                rInfo(TAG, "checkLogConfig failed", th2);
            } finally {
                rInfo(TAG, "checkLogConfig cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", enabled:" + sDebug);
            }
        }
    }

    /* renamed from: d */
    public static final void m46909d(String str, String str2) {
        m46910d(str, str2, null);
    }

    private static byte[] decryptLogConfigfile(byte[] bArr) throws Exception {
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDIfT7cb7mtrwWJr6PeLJe+s63nu3OE03e/GBO3IrRJigEsm95jUty30hhq6Mg+Eoo65Tr01rp6uqqUUSgdqPrMuC3lNu8CO5Q1nTJgpdzq5t7Bq4GjaxQLk7S5zHNNQAEB5+16pGE4K9qpY+qNuhjEF1WFZvhHb7RBBHXr+ZTpDQIDAQAB", 2));
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(2, KeyFactory.getInstance("RSA").generatePublic(x509EncodedKeySpec));
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i11;
            if (i13 <= 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
            byte[] bArrDoFinal = i13 > 128 ? cipher.doFinal(bArr, i11, 128) : cipher.doFinal(bArr, i11, i13);
            byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
            i12++;
            i11 = i12 * 128;
        }
    }

    /* renamed from: e */
    public static final void m46911e(String str, String str2) {
        m46912e(str, str2, null);
    }

    public static boolean enabled() {
        return sEnabled || sDebug;
    }

    public static final void flushCachedLogs(StringBuffer stringBuffer) {
        LinkedList<Message> linkedListTake;
        if (sCachedLogs == null) {
            return;
        }
        if (stringBuffer != null && (linkedListTake = sCachedLogs.take()) != null) {
            Iterator<Message> it = linkedListTake.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next().toString());
                stringBuffer.append("\n");
            }
        }
        sCachedLogs = null;
    }

    public static final String formatTime(long j11) {
        return new SimpleDateFormat("yyy-MM-dd kk:mm:ss.SSS").format(new Date(j11));
    }

    public static final String getStackTraceString(Throwable th2) {
        return android.util.Log.getStackTraceString(th2);
    }

    /* renamed from: i */
    public static final void m46913i(String str, String str2) {
        m46914i(str, str2, null);
    }

    public static final void print(int i11, String str, String str2, Throwable th2) {
        Message message = new Message(i11, str, str2, th2);
        if (sCachedLogs != null) {
            sCachedLogs.add(message);
        }
        if (enabled()) {
            if (sLogcat != null) {
                sLogcat.print(i11, message);
            }
            if (sCallbackChannel != null) {
                sCallbackChannel.call(message);
            }
        }
    }

    public static final void rInfo(String str, String str2) {
        rInfo(str, str2, null);
    }

    public static synchronized void setup(boolean z11, boolean z12, ValueCallback<Object[]> valueCallback) {
        try {
            sEnabled = z11;
            if (enabled()) {
                if (z12 && sLogcat == null) {
                    sLogcat = new Logcat();
                }
                if (valueCallback != null) {
                    sCallbackChannel = new CallbackChannel(valueCallback);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: w */
    public static final void m46915w(String str, String str2) {
        m46916w(str, str2, null);
    }

    /* renamed from: d */
    public static final void m46910d(String str, String str2, Throwable th2) {
        print(0, str, str2, th2);
    }

    /* renamed from: e */
    public static final void m46912e(String str, String str2, Throwable th2) {
        print(3, str, str2, th2);
    }

    /* renamed from: i */
    public static final void m46914i(String str, String str2, Throwable th2) {
        print(1, str, str2, th2);
    }

    public static final void rInfo(String str, String str2, Throwable th2) {
        if (enabled()) {
            m46912e(str, str2, th2);
        } else {
            Logcat.rInfo(str, str2, th2);
        }
    }

    /* renamed from: w */
    public static final void m46916w(String str, String str2, Throwable th2) {
        print(2, str, str2, th2);
    }
}
