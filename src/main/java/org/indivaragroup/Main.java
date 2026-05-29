package org.indivaragroup;

import org.indivaragroup.lambda.exam.dto.Product;
import org.indivaragroup.lambda.exam.interfacing.ExampleInterface;
import org.indivaragroup.lambda.exam.interfacing.ExampleParameterInterface;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class Main<T> {

    public static void main(String[] args) {

//        ExampleInterface exampleInterface1 = new ExampleInterface() {
//            @Override
//            public void run() {
//                System.out.println("Running");
//            }
//        };
//
//        ExampleInterface exampleInterface2 = () -> System.out.println("Running");
//
//        exampleInterface1.run();
//        exampleInterface2.run();
//
//        ExampleParameterInterface exampleParameterInterfaceUppercase = exampleValue -> exampleValue.toUpperCase();
//
//        ExampleParameterInterface exampleParameterInterfaceLowercase = exampleValue -> exampleValue.toLowerCase();
//
//        System.out.println(exampleParameterInterfaceUppercase.runTranform("Hello"));
//        System.out.println(exampleParameterInterfaceLowercase.runTranform("Hello"));
//
//        // custom function di consumer
//        Consumer<String> printer = new  Consumer<String>() {
//            @Override
//            public void accept(String value) {
//                System.out.println(value.toUpperCase());
//            }
//        };
//
//        Consumer<String> example = (value) -> System.out.println(value);
//        BiConsumer<String, Integer> example1 = (value1, value2) -> System.out.println(value1 + value2.toString());
//
//        example.accept("halo");
//        example1.accept("halo ", 1);
//
//
//        Function<String, String> nameUppercase = text -> text.toUpperCase();
//        System.out.println(nameUppercase.apply("bagus"));
//
//        Function<String, String> addGreeting = name -> "Halo " + name;
//
//        Function<String, String> addWelcome = text -> "Welcome, " + text;
//
//        Function<String, String> getUpper = nameUppercase.andThen(addGreeting).andThen(addWelcome);
//        System.out.println(getUpper.apply("bagus"));
//
//        Function<String, String> getUpperCompose = addWelcome.compose(nameUppercase.andThen(addGreeting));
//        System.out.println(getUpperCompose.apply("bagus"));
//
//
//        Predicate<String> predicateName = name -> !name.isBlank();
//        System.out.println(predicateName.test("bagus"));
//
//        Predicate<Integer> isEven = num -> num % 2 == 0;
//        Predicate<Integer> isPositive = num -> num > 0;
//
//        Predicate<Integer> isPositiveEven = isPositive.and(isEven);
//
//        System.out.println(isPositiveEven.test(4));
//        System.out.println(isPositiveEven.test(-4));
//
//        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
//
//        Predicate<Integer> isEven2 = num -> num % 2 == 0;
//
//        Function<List<Integer>, List<Integer>> filterEven = list -> list.stream().filter(isEven2).toList();
//
//        System.out.println(filterEven.apply(numbers));
//
//        Supplier<Integer> randomNum = () -> (int)(Math.random() * 100);
//        System.out.println(randomNum.get());
//        System.out.println(randomNum.get());



//        BAGUS

//        STEP 1 - [Consumer]
//        Bagus datang ke toko, melihat-lihat produk di etalase.
//        → Consumer<List<Product>> : tampilkan semua produk di etalase.
        System.out.println("// BAGUS");
        System.out.println("STEP 1");
        List<Product> catalog = List.of(
                new Product("segitiga", "Indivara", "biasa", 50000.00, "XL", 100),
                new Product("belalai", "Indivara", "boxer", 20000.00, "L", 15),
                new Product("cdcewe", "Inteleq", "tipis", 10000.00, "M", 5)
        );

        Consumer<List<Product>> displayCatalog = (listProduct) -> {
            for (Product product : listProduct) {
                product.showDetail();
            }
        };
        System.out.println("==== ALL CATALOG====");
        displayCatalog.accept(catalog);
        System.out.println();

//        STEP 2 - [Predicate]
//        Bagus bingung memilih antara 2 model:
//        a. Model Segitiga (celana dalam biasa)
//        b. Model Belalai (boxer/trunk)
//        → Predicate<Product> : filter produk berdasarkan model/category.

        System.out.println("STEP 2");

        Predicate<Product> isSegitiga =  product -> product.name().equals("segitiga");
        Predicate<Product> isBelalai =  product -> product.name().equals("belalai");

        System.out.println("Apakah produk ini segitiga? " + isSegitiga.test(catalog.get(0)));

//        STEP 3 - [BiPredicate]
//        Bagus menentukan pilihan: Model Segitiga.
//        → BiPredicate<Product, String> : validasi produk sesuai model & size.

        System.out.println("STEP 3");

        BiPredicate<Product, String> filteringModel = ((product, model) -> product.name().equals(model) );
        BiPredicate<Product, String> filteringSize = ((product, size) -> product.size().equals(size) );
        System.out.println("Apakah ini model segitiga? " + filteringModel.test(catalog.get(0), "segitiga"));
        System.out.println("Apakah ini model XL? "  + filteringSize.test(catalog.get(0), "XL"));

        System.out.println("BAGUS memilih produk ini : ");
        catalog.get(0).showDetail();

//        STEP 4 - [Function]
//        Bagus ingin tahu harga Model Segitiga.
//        Function<Product, String> : ambil info harga dari produk yang dipilih.
        System.out.println("STEP 4");

        Function<Product,String> checkPriceProduct = product -> product.price().toString();
        System.out.println("Harga model segitiga : " + checkPriceProduct.apply(catalog.get(0)));

//        STEP 5 - [BiFunction]
//        Bagus compare harga Model Segitiga vs Model Belalai.
//        → BiFunction<Product, Product, String> : bandingkan harga 2 produk,
//        return hasil perbandingan.
        System.out.println("STEP 5");

        BiFunction<Product, Product, String> comparePriceProducts = (product1, product2) -> {
              if(product1.price().compareTo(product2.price()) == 0){
                  return product1.name() + " = " + product2.name();
              } else if (product1.price().compareTo(product2.price()) > 0) {
                  return product1.name() + " > " + product2.name();
              } else {
                  return product1.name() + " < " + product2.name();
              }
        };
        System.out.println("Bandingin harga segitiga vs belalai");
        System.out.println(comparePriceProducts.apply(catalog.get(0), catalog.get(1)));


//        STEP 6 - [Predicate]
//        Bagus memprediksi harga Model Segitiga akan naik di kemudian hari.
//        → Predicate<Product> : cek apakah produk termasuk kategori yang
//        harganya cenderung naik (misal: limited edition / trending).


        Predicate<Product> isProductTrending = product -> product.totalSold() > 100;
        System.out.println("Apakah produk ini trending? " + isProductTrending.test(catalog.get(0)));

//        STEP 7 - [Supplier]
//        Bagus akhirnya memutuskan untuk beli Model Belalai.
//        → Supplier<Product> : supply/generate keputusan akhir produk yang dibeli.
//        → Consumer<Product> : proses pembelian & cetak struk.

        Supplier<Product> buyProductBagus =  () -> catalog.get(0);
        Consumer<Product> processCheckout = product -> {
            System.out.println("===== PRINT RECEIPT =====");
            System.out.println("Produk : " + product.name());
            System.out.println("Category : " + product.category());
            System.out.println("Size : " + product.size());
            System.out.println("Harga : " + product.price());
        };

        // kirim ke consumer
        processCheckout.accept(buyProductBagus.get());


        System.out.println();
        System.out.println();
        System.out.println();

//        STEP 1 - [Function + Predicate]
//        Rena melihat etalase, langsung filter produk:
//        harus kategori "tipis" (bahan ringan).
//        → Predicate<Product> : filter berdasarkan kategori bahan.
//        → Function<List<Product>, List<Product>> : transform list → hasil filter.
        System.out.println("// RENA");
        System.out.println("STEP 1");
        Predicate<Product> isProductTipis = product -> product.category().equals("tipis");
        Function<List<Product>, List<Product>> listProductFilteredTipis = productList -> productList.stream().filter(isProductTipis).toList();
        displayCatalog.accept(listProductFilteredTipis.apply(catalog));

//        STEP 2 - [BiConsumer]
//        Rena masih bingung setelah filter. Pemilik toko memberi saran:
//        "Beli yang tipis, merek X, model Y."
//        → BiConsumer<Product, String> : tampilkan saran (produk + alasan/rekomendasi).
        System.out.println("STEP 2");
        BiConsumer<Product, String> suggestBuyer = (product, category) -> {
            if(product.category().equals(category)){
                System.out.println("BELI INI SAJA");
                product.showDetail();
            }
        };
        suggestBuyer.accept(catalog.get(2), "tipis");

//        STEP 3 - [Supplier + Consumer]
//        Rena setuju dengan saran pemilik toko, memilih produk yang disarankan.
//        → Supplier<Product> : supply produk rekomendasi dari pemilik toko.
//        → Consumer<Product> : Rena menerima/mengambil produk tersebut.
        System.out.println("STEP 3");
        Supplier<Product> buyProductRena =  () -> catalog.get(2);
        Consumer<Product> choosedProductRena = product -> {
            System.out.println("Rena memilih product ini");
            product.showDetail();
        };
        choosedProductRena.accept(buyProductRena.get());

//        STEP 4 - [Function]
//        Rena bertanya: "Harganya berapa?"
//        → Function<Product, Double> : ambil harga produk.
//        → Consumer<String> : tampilkan harga ke customer.
        System.out.println("STEP 4");
        System.out.println("Harganya berapa pak : " + checkPriceProduct.apply(buyProductRena.get()));
        Function<Product, Double> checkPriceProductRena = (product) -> product.price();
        System.out.println("Harganya berapa pak?" + checkPriceProductRena.apply(buyProductRena.get()));
        Consumer<Product> showPrice = product -> System.out.println("Price : " + product.price());;
        showPrice.accept(buyProductRena.get());
    }
}