package top.niunaijun.blackreflection;

import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import top.niunaijun.blackreflection.annotation.BClass;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BConstructor;
import top.niunaijun.blackreflection.annotation.BConstructorNotProcess;
import top.niunaijun.blackreflection.annotation.BField;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BParamClass;
import top.niunaijun.blackreflection.annotation.BParamClassName;
import top.niunaijun.blackreflection.utils.Reflector;
/* loaded from: classes.jar:top/niunaijun/blackreflection/BlackReflection.class */
public class BlackReflection {
    public static boolean CACHE;
    public static boolean DEBUG;
    private static final Map<Class<?>, Object> sProxyCache = new HashMap();
    private static final Map<Class<?>, Object> sProxyWithExceptionCache = new HashMap();
    private static final WeakHashMap<Object, Map<Class<?>, Object>> sCallerProxyCache = new WeakHashMap<>();

    public static <T> T create(Class<T> cls, Object obj, boolean z) {
        try {
            T t = (T) getProxy(cls, obj, z);
            if (t != null) {
                return t;
            }
            T t2 = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler(obj == null ? null : new WeakReference(obj), getClassNameByBlackClass(cls), z) { // from class: top.niunaijun.blackreflection.BlackReflection.1
                final Class val$aClass;
                final WeakReference val$weakCaller;
                final boolean val$withException;

                {
                    this.val$weakCaller = r4;
                    this.val$aClass = r5;
                    this.val$withException = z;
                }

                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj2, Method method, Object[] objArr) throws Throwable {
                    Object obj3;
                    Object callByCaller;
                    String name = method.getName();
                    Class<?> returnType = method.getReturnType();
                    try {
                        WeakReference weakReference = this.val$weakCaller;
                        boolean z2 = weakReference == null;
                        Object obj4 = z2 ? null : weakReference.get();
                        BField bField = (BField) method.getAnnotation(BField.class);
                        BFieldNotProcess bFieldNotProcess = (BFieldNotProcess) method.getAnnotation(BFieldNotProcess.class);
                        if (bField != null || bFieldNotProcess != null) {
                            Reflector field = Reflector.on(this.val$aClass).field(name);
                            if (z2) {
                                obj3 = field.get();
                            } else if (obj4 == null) {
                                return BlackReflection.generateNullValue(returnType);
                            } else {
                                obj3 = field.get(obj4);
                            }
                            return obj3;
                        } else if (((BFieldSetNotProcess) method.getAnnotation(BFieldSetNotProcess.class)) != null) {
                            Reflector field2 = Reflector.on(this.val$aClass).field(name.substring(5));
                            if (z2) {
                                field2.set(objArr[0]);
                            } else if (obj4 == null) {
                                return 0;
                            } else {
                                field2.set(obj4, objArr[0]);
                            }
                            return 0;
                        } else if (((BFieldCheckNotProcess) method.getAnnotation(BFieldCheckNotProcess.class)) != null) {
                            try {
                                return Reflector.on(this.val$aClass).field(name.substring(7)).getField();
                            } catch (Throwable th) {
                                return null;
                            }
                        } else {
                            Class<?>[] paramClass = BlackReflection.getParamClass(method);
                            if (((BMethodCheckNotProcess) method.getAnnotation(BMethodCheckNotProcess.class)) != null) {
                                try {
                                    return Reflector.on(this.val$aClass).method(name.substring(7), paramClass).getMethod();
                                } catch (Throwable th2) {
                                    return null;
                                }
                            }
                            BConstructor bConstructor = (BConstructor) method.getAnnotation(BConstructor.class);
                            BConstructorNotProcess bConstructorNotProcess = (BConstructorNotProcess) method.getAnnotation(BConstructorNotProcess.class);
                            if (bConstructor == null && bConstructorNotProcess == null) {
                                Reflector method2 = Reflector.on(this.val$aClass).method(name, paramClass);
                                if (z2) {
                                    callByCaller = method2.call(objArr);
                                } else if (obj4 == null) {
                                    return BlackReflection.generateNullValue(returnType);
                                } else {
                                    callByCaller = method2.callByCaller(obj4, objArr);
                                }
                                return callByCaller;
                            }
                            return Reflector.on(this.val$aClass).constructor(paramClass).newInstance(objArr);
                        }
                    } catch (Throwable th3) {
                        if (BlackReflection.DEBUG) {
                            if (th3.getCause() != null) {
                                th3.getCause().printStackTrace();
                            } else {
                                th3.printStackTrace();
                            }
                        }
                        if (th3 instanceof BlackNullPointerException) {
                            throw new NullPointerException(th3.getMessage());
                        }
                        if (this.val$withException) {
                            throw th3;
                        }
                        return BlackReflection.generateNullValue(returnType);
                    }
                }
            });
            if (obj == null) {
                if (z) {
                    sProxyWithExceptionCache.put(cls, t2);
                } else {
                    sProxyCache.put(cls, t2);
                }
            }
            return t2;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object generateNullValue(Class<?> cls) {
        if (cls == Void.TYPE) {
            return 0;
        }
        if (cls.isPrimitive()) {
            throw new BlackNullPointerException("value is null!");
        }
        return null;
    }

    private static Class<?> getClassNameByBlackClass(Class<?> cls) throws ClassNotFoundException {
        BClass bClass = (BClass) cls.getAnnotation(BClass.class);
        BClassName bClassName = (BClassName) cls.getAnnotation(BClassName.class);
        BClassNameNotProcess bClassNameNotProcess = (BClassNameNotProcess) cls.getAnnotation(BClassNameNotProcess.class);
        if (bClass == null && bClassName == null && bClassNameNotProcess == null) {
            throw new RuntimeException("Not found @BlackClass or @BlackStrClass");
        }
        return bClass != null ? bClass.value() : bClassName != null ? Class.forName(bClassName.value()) : Class.forName(bClassNameNotProcess.value());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Class<?>[] getParamClass(Method method) throws Throwable {
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] clsArr = new Class[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; i++) {
            Annotation[] annotationArr = parameterAnnotations[i];
            int length = annotationArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    clsArr[i] = parameterTypes[i];
                    break;
                }
                Annotation annotation = annotationArr[i2];
                if (annotation instanceof BParamClassName) {
                    clsArr[i] = Class.forName(((BParamClassName) annotation).value());
                    break;
                } else if (annotation instanceof BParamClass) {
                    clsArr[i] = ((BParamClass) annotation).value();
                    break;
                } else {
                    i2++;
                }
            }
        }
        return clsArr;
    }

    private static <T> T getProxy(Class<T> cls, Object obj, boolean z) {
        if (obj == null) {
            try {
                Object obj2 = z ? sProxyWithExceptionCache.get(cls) : sProxyCache.get(cls);
                if (obj2 != null) {
                    return (T) obj2;
                }
                return null;
            } catch (Throwable th) {
                return null;
            }
        }
        return null;
    }
}
