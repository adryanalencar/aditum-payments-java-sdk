/*     */ package br.com.aditum.data.v2.model.callbacks;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ 
/*     */ public interface GetClearDataFinishedCallback extends IInterface {
/*     */   void getClearDataFinished(String paramString) throws RemoteException;
/*     */   
/*     */   void getClearDataAborted() throws RemoteException;
/*     */   
/*     */   public static class Default implements GetClearDataFinishedCallback {
/*     */     public void getClearDataFinished(String data) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  18 */       return null;
/*     */     }
/*     */     
/*     */     public void getClearDataAborted() throws RemoteException {} }
/*     */   
/*     */   public static abstract class Stub extends Binder implements GetClearDataFinishedCallback { private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback";
/*     */     static final int TRANSACTION_getClearDataFinished = 1;
/*     */     static final int TRANSACTION_getClearDataAborted = 2;
/*     */     
/*     */     public Stub() {
/*  28 */       attachInterface(this, "br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static GetClearDataFinishedCallback asInterface(IBinder obj) {
/*  36 */       if (obj == null) {
/*  37 */         return null;
/*     */       }
/*  39 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback");
/*  40 */       if (iin != null && iin instanceof GetClearDataFinishedCallback) {
/*  41 */         return (GetClearDataFinishedCallback)iin;
/*     */       }
/*  43 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  47 */       return (IBinder)this;
/*     */     }
/*     */     
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*  51 */       String _arg0, descriptor = "br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback";
/*  52 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  56 */           reply.writeString(descriptor);
/*  57 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  61 */           data.enforceInterface(descriptor);
/*     */           
/*  63 */           _arg0 = data.readString();
/*  64 */           getClearDataFinished(_arg0);
/*  65 */           reply.writeNoException();
/*  66 */           return true;
/*     */ 
/*     */         
/*     */         case 2:
/*  70 */           data.enforceInterface(descriptor);
/*  71 */           getClearDataAborted();
/*  72 */           reply.writeNoException();
/*  73 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  77 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements GetClearDataFinishedCallback {
/*     */       private IBinder mRemote;
/*     */       public static GetClearDataFinishedCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  86 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  90 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/*  94 */         return "br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback";
/*     */       }
/*     */       
/*     */       public void getClearDataFinished(String data) throws RemoteException {
/*  98 */         Parcel _data = Parcel.obtain();
/*  99 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 101 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback");
/* 102 */           _data.writeString(data);
/* 103 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 104 */           if (!_status && GetClearDataFinishedCallback.Stub.getDefaultImpl() != null) {
/* 105 */             GetClearDataFinishedCallback.Stub.getDefaultImpl().getClearDataFinished(data);
/*     */             return;
/*     */           } 
/* 108 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 111 */           _reply.recycle();
/* 112 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */       
/*     */       public void getClearDataAborted() throws RemoteException {
/* 117 */         Parcel _data = Parcel.obtain();
/* 118 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 120 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback");
/* 121 */           boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/* 122 */           if (!_status && GetClearDataFinishedCallback.Stub.getDefaultImpl() != null) {
/* 123 */             GetClearDataFinishedCallback.Stub.getDefaultImpl().getClearDataAborted();
/*     */             return;
/*     */           } 
/* 126 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 129 */           _reply.recycle();
/* 130 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(GetClearDataFinishedCallback impl) {
/* 141 */       if (Proxy.sDefaultImpl != null) {
/* 142 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 144 */       if (impl != null) {
/* 145 */         Proxy.sDefaultImpl = impl;
/* 146 */         return true;
/*     */       } 
/* 148 */       return false;
/*     */     }
/*     */     public static GetClearDataFinishedCallback getDefaultImpl() {
/* 151 */       return Proxy.sDefaultImpl;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class Proxy implements GetClearDataFinishedCallback {
/*     */     private IBinder mRemote;
/*     */     public static GetClearDataFinishedCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback";
/*     */     }
/*     */     
/*     */     public void getClearDataFinished(String data) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback");
/*     */         _data.writeString(data);
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && GetClearDataFinishedCallback.Stub.getDefaultImpl() != null) {
/*     */           GetClearDataFinishedCallback.Stub.getDefaultImpl().getClearDataFinished(data);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void getClearDataAborted() throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetClearDataFinishedCallback");
/*     */         boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/*     */         if (!_status && GetClearDataFinishedCallback.Stub.getDefaultImpl() != null) {
/*     */           GetClearDataFinishedCallback.Stub.getDefaultImpl().getClearDataAborted();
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


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/callbacks/GetClearDataFinishedCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */