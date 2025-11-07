/*     */ package br.com.aditum.device.callbacks;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ import br.com.aditum.data.v2.enums.PrintStatus;
/*     */ 
/*     */ public interface IPrintStatusCallback extends IInterface {
/*     */   void finished(PrintStatus paramPrintStatus) throws RemoteException;
/*     */   
/*     */   public static class Default implements IPrintStatusCallback {
/*     */     public IBinder asBinder() {
/*  15 */       return null;
/*     */     }
/*     */     
/*     */     public void finished(PrintStatus status) throws RemoteException {} }
/*     */   
/*     */   public static abstract class Stub extends Binder implements IPrintStatusCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.device.callbacks.IPrintStatusCallback";
/*     */     static final int TRANSACTION_finished = 1;
/*     */     
/*     */     public Stub() {
/*  25 */       attachInterface(this, "br.com.aditum.device.callbacks.IPrintStatusCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static IPrintStatusCallback asInterface(IBinder obj) {
/*  33 */       if (obj == null) {
/*  34 */         return null;
/*     */       }
/*  36 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.device.callbacks.IPrintStatusCallback");
/*  37 */       if (iin != null && iin instanceof IPrintStatusCallback) {
/*  38 */         return (IPrintStatusCallback)iin;
/*     */       }
/*  40 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  44 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       PrintStatus _arg0;
/*  48 */       String descriptor = "br.com.aditum.device.callbacks.IPrintStatusCallback";
/*  49 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  53 */           reply.writeString(descriptor);
/*  54 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  58 */           data.enforceInterface(descriptor);
/*     */           
/*  60 */           if (0 != data.readInt()) {
/*  61 */             _arg0 = (PrintStatus)PrintStatus.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/*  64 */             _arg0 = null;
/*     */           } 
/*  66 */           finished(_arg0);
/*  67 */           reply.writeNoException();
/*  68 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  72 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements IPrintStatusCallback {
/*     */       private IBinder mRemote;
/*     */       public static IPrintStatusCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  81 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  85 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/*  89 */         return "br.com.aditum.device.callbacks.IPrintStatusCallback";
/*     */       }
/*     */       
/*     */       public void finished(PrintStatus status) throws RemoteException {
/*  93 */         Parcel _data = Parcel.obtain();
/*  94 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/*  96 */           _data.writeInterfaceToken("br.com.aditum.device.callbacks.IPrintStatusCallback");
/*  97 */           if (status != null) {
/*  98 */             _data.writeInt(1);
/*  99 */             status.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 102 */             _data.writeInt(0);
/*     */           } 
/* 104 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 105 */           if (!_status && IPrintStatusCallback.Stub.getDefaultImpl() != null) {
/* 106 */             IPrintStatusCallback.Stub.getDefaultImpl().finished(status);
/*     */             return;
/*     */           } 
/* 109 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 112 */           _reply.recycle();
/* 113 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(IPrintStatusCallback impl) {
/* 123 */       if (Proxy.sDefaultImpl != null) {
/* 124 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 126 */       if (impl != null) {
/* 127 */         Proxy.sDefaultImpl = impl;
/* 128 */         return true;
/*     */       } 
/* 130 */       return false;
/*     */     }
/*     */     public static IPrintStatusCallback getDefaultImpl() {
/* 133 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements IPrintStatusCallback {
/*     */     private IBinder mRemote;
/*     */     public static IPrintStatusCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.device.callbacks.IPrintStatusCallback";
/*     */     }
/*     */     
/*     */     public void finished(PrintStatus status) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.device.callbacks.IPrintStatusCallback");
/*     */         if (status != null) {
/*     */           _data.writeInt(1);
/*     */           status.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && IPrintStatusCallback.Stub.getDefaultImpl() != null) {
/*     */           IPrintStatusCallback.Stub.getDefaultImpl().finished(status);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/device/callbacks/IPrintStatusCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */