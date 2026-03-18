public class PhysicalProductFactory extends ProductFactory{
    @Override
    public Product createProduct() {
        return new PhysicalProduct();
    }
}
