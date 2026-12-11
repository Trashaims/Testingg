package com.gbox.fake.frameworks;

import android.os.IBinder;
import android.os.IInterface;
import com.gbox.GBoxCore;
import com.gbox.utils.Reflector;
import java.lang.reflect.ParameterizedType;
/* loaded from: classes.jar:com/gbox/fake/frameworks/BlackManager.class */
public abstract class BlackManager<Service extends IInterface> {
    public static final String TAG = "BlackManager";
    private Service mService;

    private Class<Service> getTClass() {
        return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    public Service getService() {
        Service service = this.mService;
        if (service != null && service.asBinder().pingBinder() && this.mService.asBinder().isBinderAlive()) {
            return this.mService;
        }
        try {
            Service service2 = (Service) Reflector.on(getTClass().getName() + "$Stub").method("asInterface", IBinder.class).call(GBoxCore.get().getService(getServiceName()));
            this.mService = service2;
            service2.asBinder().linkToDeath(new IBinder.DeathRecipient(this) { // from class: com.gbox.fake.frameworks.BlackManager.1
                final BlackManager this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    this.this$0.mService.asBinder().unlinkToDeath(this, 0);
                    this.this$0.mService = null;
                }
            }, 0);
            return getService();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    protected abstract String getServiceName();
}
