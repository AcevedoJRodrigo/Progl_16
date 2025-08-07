public class TarjetaCredito extends ProductoBancario {
  private int claveSeguridad;

  public TarjetaCredito(int banco, int sucursal, int claveSeguridad) {
    super(banco, sucursal);
    this.claveSeguridad = claveSeguridad;
  }

  public int getClaveSeguridad() {
    return claveSeguridad;
  }

  public void setClaveSeguridad(int claveSeguridad) {
    this.claveSeguridad = claveSeguridad;
  }
}
