public class AgenteContrainteligencia implements AgenteInteligencia
{
    @Override
    public void recopilarInformacion()
    {
        System.out.println("Interceptando comunicaciones");
    }
}
