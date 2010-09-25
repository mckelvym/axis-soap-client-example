/**
 * BasisService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package gov.usgs.cr.sabdata.sab_soap.BasisService;

public interface BasisService extends javax.xml.rpc.Service {
    public java.lang.String getBasisServiceSoap12Address();

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap12() throws javax.xml.rpc.ServiceException;

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap12(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getBasisServiceSoapAddress();

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap() throws javax.xml.rpc.ServiceException;

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
