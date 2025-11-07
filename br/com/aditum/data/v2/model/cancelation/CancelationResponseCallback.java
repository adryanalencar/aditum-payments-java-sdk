/*     */ package br.com.aditum.data.v2.model.cancelation;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ 
/*     */ public interface CancelationResponseCallback
/*     */   extends IInterface {
/*     */   void onResponse(CancelationResponse paramCancelationResponse) throws RemoteException;
/*     */   
/*     */   public static class Default implements CancelationResponseCallback {
/*     */     public IBinder asBinder() {
/*  15 */       return null;
/*     */     }
/*     */     
/*     */     public void onResponse(CancelationResponse response) throws RemoteException {} }
/*     */   
/*     */   public static abstract class Stub extends Binder implements CancelationResponseCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback";
/*     */     static final int TRANSACTION_onResponse = 1;
/*     */     
/*     */     public Stub() {
/*  25 */       attachInterface(this, "br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static CancelationResponseCallback asInterface(IBinder obj) {
/*  33 */       if (obj == null) {
/*  34 */         return null;
/*     */       }
/*  36 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback");
/*  37 */       if (iin != null && iin instanceof CancelationResponseCallback) {
/*  38 */         return (CancelationResponseCallback)iin;
/*     */       }
/*  40 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  44 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       CancelationResponse _arg0;
/*  48 */       String descriptor = "br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback";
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
/*  61 */             _arg0 = (CancelationResponse)CancelationResponse.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/*  64 */             _arg0 = null;
/*     */           } 
/*  66 */           onResponse(_arg0);
/*  67 */           reply.writeNoException();
/*  68 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  72 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements CancelationResponseCallback {
/*     */       private IBinder mRemote;
/*     */       public static CancelationResponseCallback sDefaultImpl;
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
/*  89 */         return "br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback";
/*     */       }
/*     */       
/*     */       public void onResponse(CancelationResponse response) throws RemoteException {
/*  93 */         Parcel _data = Parcel.obtain();
/*  94 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/*  96 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback");
/*  97 */           if (response != null) {
/*  98 */             _data.writeInt(1);
/*  99 */             response.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 102 */             _data.writeInt(0);
/*     */           } 
/* 104 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 105 */           if (!_status && CancelationResponseCallback.Stub.getDefaultImpl() != null) {
/* 106 */             CancelationResponseCallback.Stub.getDefaultImpl().onResponse(response);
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
/*     */     public static boolean setDefaultImpl(CancelationResponseCallback impl) {
/* 123 */       if (Proxy.sDefaultImpl != null) {
/* 124 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 126 */       if (impl != null) {
/* 127 */         Proxy.sDefaultImpl = impl;
/* 128 */         return true;
/*     */       } 
/* 130 */       return false;
/*     */     }
/*     */     public static CancelationResponseCallback getDefaultImpl() {
/* 133 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements CancelationResponseCallback {
/*     */     private IBinder mRemote;
/*     */     public static CancelationResponseCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback";
/*     */     }
/*     */     
/*     */     public void onResponse(CancelationResponse response) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.cancelation.CancelationResponseCallback");
/*     */         if (response != null) {
/*     */           _data.writeInt(1);
/*     */           response.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && CancelationResponseCallback.Stub.getDefaultImpl() != null) {
/*     */           CancelationResponseCallback.Stub.getDefaultImpl().onResponse(response);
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


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/cancelation/CancelationResponseCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */