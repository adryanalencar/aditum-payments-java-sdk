/*     */ package br.com.aditum.data.v2.model.transactions;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface ChargeResponseCallback
/*     */   extends IInterface
/*     */ {
/*     */   void onResponse(ChargeResponse paramChargeResponse) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements ChargeResponseCallback
/*     */   {
/*     */     public void onResponse(ChargeResponse response) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  29 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements ChargeResponseCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.transactions.ChargeResponseCallback";
/*     */     static final int TRANSACTION_onResponse = 1;
/*     */     
/*     */     public Stub() {
/*  39 */       attachInterface(this, "br.com.aditum.data.v2.model.transactions.ChargeResponseCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static ChargeResponseCallback asInterface(IBinder obj) {
/*  47 */       if (obj == null) {
/*  48 */         return null;
/*     */       }
/*  50 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.transactions.ChargeResponseCallback");
/*  51 */       if (iin != null && iin instanceof ChargeResponseCallback) {
/*  52 */         return (ChargeResponseCallback)iin;
/*     */       }
/*  54 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  58 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       ChargeResponse _arg0;
/*  62 */       String descriptor = "br.com.aditum.data.v2.model.transactions.ChargeResponseCallback";
/*  63 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  67 */           reply.writeString(descriptor);
/*  68 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  72 */           data.enforceInterface(descriptor);
/*     */           
/*  74 */           if (0 != data.readInt()) {
/*  75 */             _arg0 = (ChargeResponse)ChargeResponse.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/*  78 */             _arg0 = null;
/*     */           } 
/*  80 */           onResponse(_arg0);
/*  81 */           reply.writeNoException();
/*  82 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  86 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements ChargeResponseCallback {
/*     */       private IBinder mRemote;
/*     */       public static ChargeResponseCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  95 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  99 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/* 103 */         return "br.com.aditum.data.v2.model.transactions.ChargeResponseCallback";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void onResponse(ChargeResponse response) throws RemoteException {
/* 114 */         Parcel _data = Parcel.obtain();
/* 115 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 117 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.transactions.ChargeResponseCallback");
/* 118 */           if (response != null) {
/* 119 */             _data.writeInt(1);
/* 120 */             response.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 123 */             _data.writeInt(0);
/*     */           } 
/* 125 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 126 */           if (!_status && ChargeResponseCallback.Stub.getDefaultImpl() != null) {
/* 127 */             ChargeResponseCallback.Stub.getDefaultImpl().onResponse(response);
/*     */             return;
/*     */           } 
/* 130 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 133 */           _reply.recycle();
/* 134 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(ChargeResponseCallback impl) {
/* 144 */       if (Proxy.sDefaultImpl != null) {
/* 145 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 147 */       if (impl != null) {
/* 148 */         Proxy.sDefaultImpl = impl;
/* 149 */         return true;
/*     */       } 
/* 151 */       return false;
/*     */     }
/*     */     public static ChargeResponseCallback getDefaultImpl() {
/* 154 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements ChargeResponseCallback {
/*     */     private IBinder mRemote;
/*     */     public static ChargeResponseCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.data.v2.model.transactions.ChargeResponseCallback";
/*     */     }
/*     */     
/*     */     public void onResponse(ChargeResponse response) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.transactions.ChargeResponseCallback");
/*     */         if (response != null) {
/*     */           _data.writeInt(1);
/*     */           response.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && ChargeResponseCallback.Stub.getDefaultImpl() != null) {
/*     */           ChargeResponseCallback.Stub.getDefaultImpl().onResponse(response);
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


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/transactions/ChargeResponseCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */