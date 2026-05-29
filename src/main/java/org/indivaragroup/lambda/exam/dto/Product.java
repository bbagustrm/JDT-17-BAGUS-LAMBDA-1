package org.indivaragroup.lambda.exam.dto;


public record Product(String name,String brand, String category, Double price, String size, Integer totalSold) {

    public void showDetail(){
        System.out.println(name + "("+ category + ")\t\t" + " " + size + "\t\t " + price);
    }
}
