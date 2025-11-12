package corbaServer;

import corbaBanque.*;
import service.BanqueImpl;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);

            POA rootpoa = (POA) orb.resolve_initial_references("RootPOA");
            rootpoa.the_POAManager().activate();

            BanqueImpl banqueServant = new BanqueImpl();
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueServant);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);

            Properties props = new Properties();
            props.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
            props.put(Context.PROVIDER_URL, "iiop://localhost:900");
            Context ctx = new InitialContext(props);

            ctx.bind("BanqueService", href);
            System.out.println(">> Serveur Banque démarré...");

            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
