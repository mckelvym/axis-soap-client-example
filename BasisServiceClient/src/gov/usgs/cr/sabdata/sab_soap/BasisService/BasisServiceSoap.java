/**
 * BasisServiceSoap.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package gov.usgs.cr.sabdata.sab_soap.BasisService;

public interface BasisServiceSoap extends java.rmi.Remote {
    public java.lang.String test(java.lang.String message) throws java.rmi.RemoteException;
    public gov.usgs.cr.sabdata.sab_soap.BasisService.Result basisExists(int basisID) throws java.rmi.RemoteException;
    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisInfo getBasisInfo(int basisID) throws java.rmi.RemoteException;
    public gov.usgs.cr.sabdata.sab_soap.BasisService.Basis[] getBasisIDs() throws java.rmi.RemoteException;
    public gov.usgs.cr.sabdata.sab_soap.BasisService.Basis[] getActiveBasisIDs() throws java.rmi.RemoteException;
}
