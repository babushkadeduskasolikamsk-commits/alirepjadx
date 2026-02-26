package com.p125uc.webview.export.cyclone;

import android.content.Context;
import android.util.Pair;
import com.p125uc.webview.export.cyclone.service.UCServiceInterface;
import com.p125uc.webview.export.cyclone.service.UCUnSevenZip;
import com.p125uc.webview.export.cyclone.service.UCVmsize;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import p315j$.util.concurrent.ConcurrentHashMap;

@Constant
/* loaded from: classes5.dex */
public class UCService {
    private static final int MAX_CONFIG_CONTENT_LENGTH = 4096;
    private static final String LOG_TAG = "UCService";
    private static final int VERBOSE_TOKEN = UCLogger.createToken(MtopJSBridge.MtopJSParam.f38572V, LOG_TAG);
    private static final int DEBUG_TOKEN = UCLogger.createToken("d", LOG_TAG);
    private static final int WARNN_TOKEN = UCLogger.createToken("w", LOG_TAG);
    private static Context s_ctx = null;
    private static final UCSingleton<ConcurrentHashMap<Class<? extends UCServiceInterface>, UCServiceInterface>> s_serviceImpls = new UCSingleton<>(ConcurrentHashMap.class, new Class[0]);
    private static final UCSingleton<ConcurrentHashMap<String, Class<? extends UCServiceInterface>>> s_services = new UCSingleton<>(ConcurrentHashMap.class, new Class[0]);
    private static final UCSingleton<ConcurrentHashMap<Class<? extends UCServiceInterface>, ConcurrentLinkedQueue<Pair<String, String>>>> s_serviceImplQueues = new UCSingleton<>(ConcurrentHashMap.class, new Class[0]);

    static {
        registerDefaultImpl(UCUnSevenZip.class, "com.uc.webview.export.cyclone.service.UCUnSevenZipMultiThreadImpl");
        registerDefaultImpl(UCVmsize.class, "com.uc.webview.export.cyclone.service.UCVmsizeImpl");
    }

    private static String getAsciiContents(File file) throws Exception {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[4096];
            fileInputStream.read(bArr);
            String str = new String(bArr, "US-ASCII");
            UCCyclone.close(fileInputStream);
            return str;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            UCCyclone.close(fileInputStream2);
            throw th;
        }
    }

    private static UCServiceInterface getImpl(Class<? extends UCServiceInterface> cls) {
        UCSingleton<ConcurrentHashMap<Class<? extends UCServiceInterface>, UCServiceInterface>> uCSingleton = s_serviceImpls;
        if (uCSingleton.getInst() == null) {
            return null;
        }
        return uCSingleton.getInst().get(cls);
    }

    private static ConcurrentLinkedQueue<Pair<String, String>> getImplQueue(Class<? extends UCServiceInterface> cls) {
        UCSingleton<ConcurrentHashMap<Class<? extends UCServiceInterface>, ConcurrentLinkedQueue<Pair<String, String>>>> uCSingleton = s_serviceImplQueues;
        if (uCSingleton.getInst() == null) {
            return null;
        }
        return uCSingleton.getInst().get(cls);
    }

    private static Class<? extends UCServiceInterface> getService(String str) {
        UCSingleton<ConcurrentHashMap<String, Class<? extends UCServiceInterface>>> uCSingleton = s_services;
        if (uCSingleton.getInst() == null) {
            return null;
        }
        return uCSingleton.getInst().get(str);
    }

    public static <T extends UCServiceInterface> T initImpl(Class<T> cls) {
        ConcurrentLinkedQueue<Pair<String, String>> implQueue;
        T t11;
        ClassLoader dexClassLoader;
        T t12 = (T) getImpl(cls);
        if (t12 != null || (implQueue = getImplQueue(cls)) == null) {
            return t12;
        }
        synchronized (cls) {
            while (!implQueue.isEmpty()) {
                try {
                    Pair<String, String> pairPoll = implQueue.poll();
                    try {
                        if (pairPoll.second == null) {
                            dexClassLoader = cls.getClassLoader();
                        } else if (s_ctx != null) {
                            String parent = new File((String) pairPoll.second).getParent();
                            dexClassLoader = new DexClassLoader((String) pairPoll.second, parent, parent, cls.getClassLoader());
                        } else {
                            dexClassLoader = null;
                        }
                        Class<?> cls2 = Class.forName((String) pairPoll.first, true, dexClassLoader);
                        UCLogger.print(DEBUG_TOKEN, "initImpl " + cls + "=>" + cls2 + " with " + ((String) pairPoll.first) + "," + ((String) pairPoll.second), new Throwable[0]);
                    } catch (Throwable th2) {
                        UCLogger.print(WARNN_TOKEN, "initImpl exception", th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            t11 = (T) getImpl(cls);
        }
        return t11;
    }

    private static void registerDefaultImpl(Class<? extends UCServiceInterface> cls, String str) {
        UCLogger.print(VERBOSE_TOKEN, "registerDefaultImpl " + cls + "," + str, new Throwable[0]);
        try {
            registerService(cls.getSimpleName(), cls);
            registerImpl(cls, str, null);
        } catch (Throwable th2) {
            UCLogger uCLoggerCreate = UCLogger.create("w", LOG_TAG);
            if (uCLoggerCreate != null) {
                uCLoggerCreate.print("registerDefaultImpl register exception:" + th2, new Throwable[0]);
            }
        }
    }

    public static void registerImpl(Class<? extends UCServiceInterface> cls, String str, String str2) throws Exception {
        UCLogger.print(DEBUG_TOKEN, "registerImpl " + cls + "," + str + "," + str2, new Throwable[0]);
        if (cls == null) {
            throw new UCKnownException(ErrorCode.UCSERVICE_PARAM_NULL, "registerImpl param null.");
        }
        if (str == null || str.length() <= 0) {
            throw new UCKnownException(ErrorCode.UCSERVICE_PARAM_NULL, "registerImpl param null.");
        }
        UCSingleton<ConcurrentHashMap<Class<? extends UCServiceInterface>, ConcurrentLinkedQueue<Pair<String, String>>>> uCSingleton = s_serviceImplQueues;
        ConcurrentLinkedQueue<Pair<String, String>> concurrentLinkedQueue = uCSingleton.initInst(new Object[0]).get(cls);
        if (concurrentLinkedQueue == null) {
            synchronized (cls) {
                try {
                    concurrentLinkedQueue = uCSingleton.initInst(new Object[0]).get(cls);
                    if (concurrentLinkedQueue == null) {
                        concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                        uCSingleton.initInst(new Object[0]).put(cls, concurrentLinkedQueue);
                    }
                } finally {
                }
            }
        }
        if (getImpl(cls) != null) {
            throw new UCKnownException(ErrorCode.UCSERVICE_IMPL_INSTANCED, "registerImpl: the service has instanced. Please registers service impl before use it");
        }
        concurrentLinkedQueue.add(new Pair<>(str, str2));
    }

    public static void registerService(String str, Class<? extends UCServiceInterface> cls) throws Exception {
        UCLogger.print(DEBUG_TOKEN, "registerService " + str + "," + cls, new Throwable[0]);
        UCSingleton<ConcurrentHashMap<String, Class<? extends UCServiceInterface>>> uCSingleton = s_services;
        Class<? extends UCServiceInterface> cls2 = uCSingleton.initInst(new Object[0]).get(str);
        if (cls2 == null || cls2 == cls) {
            uCSingleton.initInst(new Object[0]).put(str, cls);
            return;
        }
        throw new UCKnownException(ErrorCode.UCSERVICE_NAME_REGISTERED, "registerService service name '" + str + "' is registered by '" + cls2 + "' but now '" + cls + "' requested.");
    }

    public static int search(Context context, File file) {
        if (file != null && file.isDirectory()) {
            s_ctx = context.getApplicationContext();
            LinkedList linkedList = new LinkedList();
            do {
                UCLogger.print(DEBUG_TOKEN, "searching " + file, new Throwable[0]);
                for (File file2 : file.listFiles()) {
                    if (file2 != null && file2.exists() && file2.getName().replace(".", "").replace("/", "").replace(" ", "").length() != 0) {
                        if (file2.isDirectory()) {
                            linkedList.add(file2);
                        } else if (file2.isFile() && file2.getName().startsWith("cyclone.UCService.") && file2.length() < 4096) {
                            String[] strArrSplit = file2.getName().split("\\.", 4);
                            if (strArrSplit.length >= 4) {
                                String str = strArrSplit[2];
                                String str2 = strArrSplit[3];
                                int i11 = DEBUG_TOKEN;
                                UCLogger.print(i11, "search config file:" + str + "=>" + str2, new Throwable[0]);
                                File file3 = new File(file, str2);
                                if (file3.isFile()) {
                                    try {
                                        Class<? extends UCServiceInterface> service = getService(str);
                                        if (service == null) {
                                            UCLogger.print(WARNN_TOKEN, "search service:" + str + " not registered.", new Throwable[0]);
                                        } else {
                                            String asciiContents = getAsciiContents(file2);
                                            if (asciiContents == null || asciiContents.length() == 0) {
                                                UCLogger.print(WARNN_TOKEN, "search config contents is null.", new Throwable[0]);
                                            } else {
                                                String[] strArrSplit2 = asciiContents.split(",");
                                                if (strArrSplit2.length == 0) {
                                                    UCLogger.print(WARNN_TOKEN, "search no impl class defined in config.", new Throwable[0]);
                                                } else {
                                                    UCLogger.print(i11, "search config contents:" + asciiContents, new Throwable[0]);
                                                    for (String str3 : strArrSplit2) {
                                                        String strTrim = str3.trim();
                                                        if (strTrim.length() != 0) {
                                                            try {
                                                                registerImpl(service, strTrim, file3.getAbsolutePath());
                                                            } catch (Exception e11) {
                                                                UCLogger.print(WARNN_TOKEN, "search exception", e11);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e12) {
                                        UCLogger.print(WARNN_TOKEN, "search exception", e12);
                                    }
                                }
                            }
                        }
                    }
                }
                file = (File) linkedList.poll();
            } while (!linkedList.isEmpty());
        }
        return 0;
    }

    public static boolean registerImpl(Class<? extends UCServiceInterface> cls, UCServiceInterface uCServiceInterface) throws Exception {
        UCLogger.print(DEBUG_TOKEN, "registerImpl " + cls + "=>" + uCServiceInterface, new Throwable[0]);
        if (cls == null) {
            throw new UCKnownException(2013, "registerImpl: serviceInterface is null.");
        }
        if (uCServiceInterface == null) {
            s_serviceImpls.initInst(new Object[0]).remove(cls);
            return true;
        }
        UCSingleton<ConcurrentHashMap<Class<? extends UCServiceInterface>, UCServiceInterface>> uCSingleton = s_serviceImpls;
        UCServiceInterface uCServiceInterface2 = uCSingleton.initInst(new Object[0]).get(cls);
        if (uCServiceInterface2 != null && uCServiceInterface2.getServiceVersion() >= uCServiceInterface.getServiceVersion()) {
            return false;
        }
        if (cls.isInstance(uCServiceInterface)) {
            uCSingleton.initInst(new Object[0]).put(cls, uCServiceInterface);
            return true;
        }
        throw new UCKnownException(2014, "registerImpl: impl" + uCServiceInterface + " is not compatible with interface " + cls + ".");
    }
}
