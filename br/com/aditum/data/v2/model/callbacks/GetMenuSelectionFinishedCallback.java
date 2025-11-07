/*     */ package br.com.aditum.data.v2.model.callbacks;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ 
/*     */ public interface GetMenuSelectionFinishedCallback extends IInterface {
/*     */   void getMenuSelectionFinished(int paramInt) throws RemoteException;
/*     */   
/*     */   void getMenuSelectionAborted() throws RemoteException;
/*     */   
/*     */   public static class Default implements GetMenuSelectionFinishedCallback {
/*     */     public void getMenuSelectionFinished(int index) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  18 */       return null;
/*     */     }
/*     */     
/*     */     public void getMenuSelectionAborted() throws RemoteException {} }
/*     */   
/*     */   public static abstract class Stub extends Binder implements GetMenuSelectionFinishedCallback { private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback";
/*     */     static final int TRANSACTION_getMenuSelectionFinished = 1;
/*     */     static final int TRANSACTION_getMenuSelectionAborted = 2;
/*     */     
/*     */     public Stub() {
/*  28 */       attachInterface(this, "br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static GetMenuSelectionFinishedCallback asInterface(IBinder obj) {
/*  36 */       if (obj == null) {
/*  37 */         return null;
/*     */       }
/*  39 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback");
/*  40 */       if (iin != null && iin instanceof GetMenuSelectionFinishedCallback) {
/*  41 */         return (GetMenuSelectionFinishedCallback)iin;
/*     */       }
/*  43 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  47 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       int _arg0;
/*  51 */       String descriptor = "br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback";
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
/*  63 */           _arg0 = data.readInt();
/*  64 */           getMenuSelectionFinished(_arg0);
/*  65 */           reply.writeNoException();
/*  66 */           return true;
/*     */ 
/*     */         
/*     */         case 2:
/*  70 */           data.enforceInterface(descriptor);
/*  71 */           getMenuSelectionAborted();
/*  72 */           reply.writeNoException();
/*  73 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  77 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements GetMenuSelectionFinishedCallback {
/*     */       private IBinder mRemote;
/*     */       public static GetMenuSelectionFinishedCallback sDefaultImpl;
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
/*  94 */         return "br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback";
/*     */       }
/*     */       
/*     */       public void getMenuSelectionFinished(int index) throws RemoteException {
/*  98 */         Parcel _data = Parcel.obtain();
/*  99 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 101 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback");
/* 102 */           _data.writeInt(index);
/* 103 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 104 */           if (!_status && GetMenuSelectionFinishedCallback.Stub.getDefaultImpl() != null) {
/* 105 */             GetMenuSelectionFinishedCallback.Stub.getDefaultImpl().getMenuSelectionFinished(index);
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
/*     */       public void getMenuSelectionAborted() throws RemoteException {
/* 117 */         Parcel _data = Parcel.obtain();
/* 118 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 120 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback");
/* 121 */           boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/* 122 */           if (!_status && GetMenuSelectionFinishedCallback.Stub.getDefaultImpl() != null) {
/* 123 */             GetMenuSelectionFinishedCallback.Stub.getDefaultImpl().getMenuSelectionAborted();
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
/*     */     public static boolean setDefaultImpl(GetMenuSelectionFinishedCallback impl) {
/* 141 */       if (Proxy.sDefaultImpl != null) {
/* 142 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 144 */       if (impl != null) {
/* 145 */         Proxy.sDefaultImpl = impl;
/* 146 */         return true;
/*     */       } 
/* 148 */       return false;
/*     */     }
/*     */     public static GetMenuSelectionFinishedCallback getDefaultImpl() {
/* 151 */       return Proxy.sDefaultImpl;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class Proxy implements GetMenuSelectionFinishedCallback {
/*     */     private IBinder mRemote;
/*     */     public static GetMenuSelectionFinishedCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback";
/*     */     }
/*     */     
/*     */     public void getMenuSelectionFinished(int index) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback");
/*     */         _data.writeInt(index);
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && GetMenuSelectionFinishedCallback.Stub.getDefaultImpl() != null) {
/*     */           GetMenuSelectionFinishedCallback.Stub.getDefaultImpl().getMenuSelectionFinished(index);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */     
/*     */     public void getMenuSelectionAborted() throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.callbacks.GetMenuSelectionFinishedCallback");
/*     */         boolean _status = this.mRemote.transact(2, _data, _reply, 0);
/*     */         if (!_status && GetMenuSelectionFinishedCallback.Stub.getDefaultImpl() != null) {
/*     */           GetMenuSelectionFinishedCallback.Stub.getDefaultImpl().getMenuSelectionAborted();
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


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/callbacks/GetMenuSelectionFinishedCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */