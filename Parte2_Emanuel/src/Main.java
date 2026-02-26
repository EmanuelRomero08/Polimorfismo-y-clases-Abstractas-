import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<AgenteInteligencia> agentes = new ArrayList<>();

        agentes.add(new AgenteCampo("Carlos", 8));
        agentes.add(new AgenteContrainteligencia("Juancho", 5));
        agentes.add(new AnalistaInteligencia("Miguel Angel", 3));

        System.out.println("-----MISION-----");

        for (AgenteInteligencia agente : agentes)
        {
            agente.mostrarInformacion();
            agente.recopilarInformacion();
            System.out.println();
        }
    }
}
