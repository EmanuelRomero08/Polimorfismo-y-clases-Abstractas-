import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<AgenteInteligencia> agentes = new ArrayList<>();

        agentes.add(new AgenteCampo());
        agentes.add(new AgenteContrainteligencia());
        agentes.add(new AnalistaInteligencia());

        System.out.println("-------MISION-------");

        for (AgenteInteligencia agente : agentes)
        {
            agente.recopilarInformacion();
        }

    }
}
