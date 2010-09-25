/**
 * BasisServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package gov.usgs.cr.sabdata.sab_soap.BasisService;

public class BasisServiceLocator extends org.apache.axis.client.Service implements gov.usgs.cr.sabdata.sab_soap.BasisService.BasisService {

    public BasisServiceLocator() {
    }


    public BasisServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public BasisServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for BasisServiceSoap12
    private java.lang.String BasisServiceSoap12_address = "http://sabdata.cr.usgs.gov/sab_soap/BasisService.asmx";

    public java.lang.String getBasisServiceSoap12Address() {
        return BasisServiceSoap12_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String BasisServiceSoap12WSDDServiceName = "BasisServiceSoap12";

    public java.lang.String getBasisServiceSoap12WSDDServiceName() {
        return BasisServiceSoap12WSDDServiceName;
    }

    public void setBasisServiceSoap12WSDDServiceName(java.lang.String name) {
        BasisServiceSoap12WSDDServiceName = name;
    }

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap12() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(BasisServiceSoap12_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getBasisServiceSoap12(endpoint);
    }

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap12(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap12Stub _stub = new gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap12Stub(portAddress, this);
            _stub.setPortName(getBasisServiceSoap12WSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setBasisServiceSoap12EndpointAddress(java.lang.String address) {
        BasisServiceSoap12_address = address;
    }


    // Use to get a proxy class for BasisServiceSoap
    private java.lang.String BasisServiceSoap_address = "http://sabdata.cr.usgs.gov/sab_soap/BasisService.asmx";

    public java.lang.String getBasisServiceSoapAddress() {
        return BasisServiceSoap_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String BasisServiceSoapWSDDServiceName = "BasisServiceSoap";

    public java.lang.String getBasisServiceSoapWSDDServiceName() {
        return BasisServiceSoapWSDDServiceName;
    }

    public void setBasisServiceSoapWSDDServiceName(java.lang.String name) {
        BasisServiceSoapWSDDServiceName = name;
    }

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(BasisServiceSoap_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getBasisServiceSoap(endpoint);
    }

    public gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap getBasisServiceSoap(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoapStub _stub = new gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoapStub(portAddress, this);
            _stub.setPortName(getBasisServiceSoapWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setBasisServiceSoapEndpointAddress(java.lang.String address) {
        BasisServiceSoap_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     * This service has multiple ports for a given interface;
     * the proxy implementation returned may be indeterminate.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap.class.isAssignableFrom(serviceEndpointInterface)) {
                gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap12Stub _stub = new gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap12Stub(new java.net.URL(BasisServiceSoap12_address), this);
                _stub.setPortName(getBasisServiceSoap12WSDDServiceName());
                return _stub;
            }
            if (gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap.class.isAssignableFrom(serviceEndpointInterface)) {
                gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoapStub _stub = new gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoapStub(new java.net.URL(BasisServiceSoap_address), this);
                _stub.setPortName(getBasisServiceSoapWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("BasisServiceSoap12".equals(inputPortName)) {
            return getBasisServiceSoap12();
        }
        else if ("BasisServiceSoap".equals(inputPortName)) {
            return getBasisServiceSoap();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("https://sabdata.cr.usgs.gov/sab_soap/BasisService", "BasisService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("https://sabdata.cr.usgs.gov/sab_soap/BasisService", "BasisServiceSoap12"));
            ports.add(new javax.xml.namespace.QName("https://sabdata.cr.usgs.gov/sab_soap/BasisService", "BasisServiceSoap"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("BasisServiceSoap12".equals(portName)) {
            setBasisServiceSoap12EndpointAddress(address);
        }
        else 
if ("BasisServiceSoap".equals(portName)) {
            setBasisServiceSoapEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
