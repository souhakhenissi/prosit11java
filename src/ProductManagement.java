import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ProductManagement implements Management {

    @Override
    public void displayProducts(List<Product> products, Consumer<Product> con) {
        for (Product product : products) {
            con.accept(product);
        }
    }

    @Override
    public void displayProductsByFilter(List<Product> products, Predicate<Product> pre, Consumer<Product> con) {
        for (Product product : products){
            if (pre.test(product)){
                con.accept(product);
            }
        }
    }

    @Override
    public String returnProductsNames(List<Product> products, Function<Product, String> fun) {
        String result = "";
        for (int i = 0; i < products.size(); i++) {
            result += fun.apply(products.get(i));
            if (i < products.size() - 1) {
                result += ", ";
            }
        }
        return result;

    }

    @Override
    public Product createProduct(Supplier<Product> sup) {
        return sup.get();
    }

    @Override
    public List<Product> sortProductsById(List<Product> products, Comparator<Product> com) {
        products.sort(com);
        return products;
    }

    /*@Override
    public Stream<Product> convertToStream(List<Product> products) {
        return products.stream();
    }*/
}
