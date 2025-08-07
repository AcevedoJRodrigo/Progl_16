public abstract class ProductoBancario {
  private static int contador = 1;
  private final int numeroProducto;
  private int banco;
  private int sucursal;

  public ProductoBancario(int banco, int sucursal) {
    this.banco = banco;
    this.sucursal = sucursal;
    this.numeroProducto = contador++;
  }

  public int getNumeroProducto() {
    return numeroProducto;
  }

  public int getBanco() {
    return banco;
  }

  public int getSucursal() {
    return sucursal;
  }
}
