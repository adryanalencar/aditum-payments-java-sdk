/*     */ package br.com.aditum.data.v2.model.payment;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ 
/*     */ 
/*     */ public interface PaymentResponseCallback
/*     */   extends IInterface
/*     */ {
/*     */   void onResponse(PaymentResponse paramPaymentResponse) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements PaymentResponseCallback
/*     */   {
/*     */     public void onResponse(PaymentResponse response) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  21 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements PaymentResponseCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.payment.PaymentResponseCallback";
/*     */     static final int TRANSACTION_onResponse = 1;
/*     */     
/*     */     public Stub() {
/*  31 */       attachInterface(this, "br.com.aditum.data.v2.model.payment.PaymentResponseCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static PaymentResponseCallback asInterface(IBinder obj) {
/*  39 */       if (obj == null) {
/*  40 */         return null;
/*     */       }
/*  42 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.payment.PaymentResponseCallback");
/*  43 */       if (iin != null && iin instanceof PaymentResponseCallback) {
/*  44 */         return (PaymentResponseCallback)iin;
/*     */       }
/*  46 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  50 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       PaymentResponse _arg0;
/*  54 */       String descriptor = "br.com.aditum.data.v2.model.payment.PaymentResponseCallback";
/*  55 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  59 */           reply.writeString(descriptor);
/*  60 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  64 */           data.enforceInterface(descriptor);
/*     */           
/*  66 */           if (0 != data.readInt()) {
/*  67 */             _arg0 = (PaymentResponse)PaymentResponse.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/*  70 */             _arg0 = null;
/*     */           } 
/*  72 */           onResponse(_arg0);
/*  73 */           reply.writeNoException();
/*  74 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  78 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements PaymentResponseCallback {
/*     */       private IBinder mRemote;
/*     */       public static PaymentResponseCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  87 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  91 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/*  95 */         return "br.com.aditum.data.v2.model.payment.PaymentResponseCallback";
/*     */       }
/*     */       
/*     */       public void onResponse(PaymentResponse response) throws RemoteException {
/*  99 */         Parcel _data = Parcel.obtain();
/* 100 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 102 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.payment.PaymentResponseCallback");
/* 103 */           if (response != null) {
/* 104 */             _data.writeInt(1);
/* 105 */             response.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 108 */             _data.writeInt(0);
/*     */           } 
/* 110 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 111 */           if (!_status && PaymentResponseCallback.Stub.getDefaultImpl() != null) {
/* 112 */             PaymentResponseCallback.Stub.getDefaultImpl().onResponse(response);
/*     */             return;
/*     */           } 
/* 115 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 118 */           _reply.recycle();
/* 119 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(PaymentResponseCallback impl) {
/* 129 */       if (Proxy.sDefaultImpl != null) {
/* 130 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 132 */       if (impl != null) {
/* 133 */         Proxy.sDefaultImpl = impl;
/* 134 */         return true;
/*     */       } 
/* 136 */       return false;
/*     */     }
/*     */     public static PaymentResponseCallback getDefaultImpl() {
/* 139 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements PaymentResponseCallback {
/*     */     private IBinder mRemote;
/*     */     public static PaymentResponseCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.data.v2.model.payment.PaymentResponseCallback";
/*     */     }
/*     */     
/*     */     public void onResponse(PaymentResponse response) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.payment.PaymentResponseCallback");
/*     */         if (response != null) {
/*     */           _data.writeInt(1);
/*     */           response.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && PaymentResponseCallback.Stub.getDefaultImpl() != null) {
/*     */           PaymentResponseCallback.Stub.getDefaultImpl().onResponse(response);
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


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/payment/PaymentResponseCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */