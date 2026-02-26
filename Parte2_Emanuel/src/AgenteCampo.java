public class AgenteCampo extends AgenteInteligencia
{
    public AgenteCampo(String nombre, int experiencia)
    {
        super(nombre, experiencia);
    }

    @Override
    public void recopilarInformacion()
    {
        System.out.println(nombre + " (Agente de campo): Infiltrandose en el area");
    }
}
