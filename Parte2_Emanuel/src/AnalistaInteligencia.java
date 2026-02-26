public class AnalistaInteligencia extends AgenteInteligencia
{
    public AnalistaInteligencia(String nombre, int experiencia)
    {
        super(nombre, experiencia);
    }

    @Override
    public void recopilarInformacion()
    {
        System.out.println(nombre + "(Analista de inteligencia): Procesando datos");
    }
}