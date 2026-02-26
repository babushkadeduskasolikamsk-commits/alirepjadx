package com.taobao.process.interaction.utils.executor;

import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;
import java.util.concurrent.Executor;

@DefaultImpl("com.taobao.process.interaction.utils.executor.ExecutorImpl")
/* loaded from: classes.dex */
public interface RVExecutorService extends Proxiable {
    Executor getExecutor(ExecutorType executorType);
}
