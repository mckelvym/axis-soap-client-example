import gov.usgs.cr.sabdata.sab_soap.BasisService.Basis;
import gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceLocator;
import gov.usgs.cr.sabdata.sab_soap.BasisService.BasisServiceSoap;
import gov.usgs.cr.sabdata.sab_soap.BasisService.Result;

import java.rmi.RemoteException;

import javax.xml.rpc.ServiceException;

import org.apache.axis.wsdl.WSDL2Java;

public class Test
{

	/**
	 * @param args
	 */
	public static void main(final String[] args)
	{
		// try{
		// String endpoint = "http://sabdata.cr.usgs.gov/sab_soap/BasisService";
		//
		// Service service = new Service();
		// Call call = (Call) service.createCall();
		// call.setTargetEndpointAddress( new java.net.URL(endpoint) );
		// call.setOperationName( new
		// QName("https://sabdata.cr.usgs.gov/sab_soap/BasisService", "Test") );
		//
		// String ret = (String) call.invoke( new Object[] {"Hello World"} );
		// System.out.println(ret);
		// }
		// catch(Exception e){
		// System.err.println(e.toString());
		// }

		final BasisServiceLocator locator = new BasisServiceLocator();
		BasisServiceSoap soap = null;
		try
		{
			soap = locator.getBasisServiceSoap();
		}
		catch (final ServiceException e)
		{
			e.printStackTrace();
			return;
		}

		Result result = null;
		final Integer basisIDs[] = new Integer[] { 1, 28, 99 };

		for (final Integer id : basisIDs)
		{
			try
			{
				result = soap.basisExists(id);
			}
			catch (final RemoteException e)
			{
				e.printStackTrace();
			}
			System.out.println("Basis " + id + " exists? "
					+ result.isDidSucceed());
		}

		try
		{
			final Basis ids[] = soap.getActiveBasisIDs();
			System.out.println("Active Basis IDs:");
			for (final Basis id : ids)
			{
				System.out.println("- " + id.getID());
			}
		}
		catch (final RemoteException e)
		{
			e.printStackTrace();
			return;
		}
		
		
	}

}
