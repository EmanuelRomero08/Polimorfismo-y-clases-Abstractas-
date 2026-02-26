public class AgenteContrainteligencia extends AgenteInteligencia
{
    public AgenteContrainteligencia(String nombre, int experiencia)
    {
        super(nombre, experiencia);
    }

    @Override
    public void recopilarInformacion()
    {
        System.out.println(nombre + "(Agente de contrainteligencia): Interceptando comunicaciones");
    }
}
