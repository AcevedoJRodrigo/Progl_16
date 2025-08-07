public class Main {
  public static void main(String[] args) {
    CajaAhorro ca1 = new CajaAhorro(123, 45);
    CuentaCorriente cc1 = new CuentaCorriente(123, 45);
    TarjetaCredito tc1 = new TarjetaCredito(123, 45, 987);

    System.out.println("CA: Nro " + ca1.getNumeroProducto() + " Banco " + ca1.getBanco() + " Sucursal " + ca1.getSucursal());
    System.out.println("CC: Nro " + cc1.getNumeroProducto() + " Banco " + cc1.getBanco() + " Sucursal " + cc1.getSucursal());
    System.out.println("TC: Nro " + tc1.getNumeroProducto() + " Banco " + tc1.getBanco() + " Sucursal " + tc1.getSucursal() + " Clave: " + tc1.getClaveSeguridad());
  }
}
