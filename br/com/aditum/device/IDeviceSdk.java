/*     */ package br.com.aditum.device;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface IDeviceSdk
/*     */   extends IInterface
/*     */ {
/*     */   IPrinterSdk getPrinterSdk() throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements IDeviceSdk
/*     */   {
/*     */     public IPrinterSdk getPrinterSdk() throws RemoteException {
/*  24 */       return null;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  28 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements IDeviceSdk {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.device.IDeviceSdk";
/*     */     static final int TRANSACTION_getPrinterSdk = 1;
/*     */     
/*     */     public Stub() {
/*  38 */       attachInterface(this, "br.com.aditum.device.IDeviceSdk");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static IDeviceSdk asInterface(IBinder obj) {
/*  46 */       if (obj == null) {
/*  47 */         return null;
/*     */       }
/*  49 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.device.IDeviceSdk");
/*  50 */       if (iin != null && iin instanceof IDeviceSdk) {
/*  51 */         return (IDeviceSdk)iin;
/*     */       }
/*  53 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  57 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       IPrinterSdk _result;
/*  61 */       String descriptor = "br.com.aditum.device.IDeviceSdk";
/*  62 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  66 */           reply.writeString(descriptor);
/*  67 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  71 */           data.enforceInterface(descriptor);
/*  72 */           _result = getPrinterSdk();
/*  73 */           reply.writeNoException();
/*  74 */           reply.writeStrongBinder((_result != null) ? _result.asBinder() : null);
/*  75 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  79 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements IDeviceSdk {
/*     */       private IBinder mRemote;
/*     */       public static IDeviceSdk sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  88 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  92 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/*  96 */         return "br.com.aditum.device.IDeviceSdk";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public IPrinterSdk getPrinterSdk() throws RemoteException {
/*     */         IPrinterSdk _result;
/* 105 */         Parcel _data = Parcel.obtain();
/* 106 */         Parcel _reply = Parcel.obtain();
/*     */         
/*     */         try {
/* 109 */           _data.writeInterfaceToken("br.com.aditum.device.IDeviceSdk");
/* 110 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 111 */           if (!_status && IDeviceSdk.Stub.getDefaultImpl() != null) {
/* 112 */             return IDeviceSdk.Stub.getDefaultImpl().getPrinterSdk();
/*     */           }
/* 114 */           _reply.readException();
/* 115 */           _result = IPrinterSdk.Stub.asInterface(_reply.readStrongBinder());
/*     */         } finally {
/*     */           
/* 118 */           _reply.recycle();
/* 119 */           _data.recycle();
/*     */         } 
/* 121 */         return _result;
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(IDeviceSdk impl) {
/* 130 */       if (Proxy.sDefaultImpl != null) {
/* 131 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 133 */       if (impl != null) {
/* 134 */         Proxy.sDefaultImpl = impl;
/* 135 */         return true;
/*     */       } 
/* 137 */       return false;
/*     */     }
/*     */     public static IDeviceSdk getDefaultImpl() {
/* 140 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements IDeviceSdk {
/*     */     private IBinder mRemote;
/*     */     public static IDeviceSdk sDefaultImpl;
/*     */     
/*     */     Proxy(IBinder remote) {
/*     */       this.mRemote = remote;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*     */       return this.mRemote;
/*     */     }
/*     */     
/*     */     public String getInterfaceDescriptor() {
/*     */       return "br.com.aditum.device.IDeviceSdk";
/*     */     }
/*     */     
/*     */     public IPrinterSdk getPrinterSdk() throws RemoteException {
/*     */       IPrinterSdk _result;
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.device.IDeviceSdk");
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && IDeviceSdk.Stub.getDefaultImpl() != null)
/*     */           return IDeviceSdk.Stub.getDefaultImpl().getPrinterSdk(); 
/*     */         _reply.readException();
/*     */         _result = IPrinterSdk.Stub.asInterface(_reply.readStrongBinder());
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */       return _result;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/device/IDeviceSdk.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */