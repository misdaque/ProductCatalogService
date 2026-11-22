package com.misdaque.productcatalogservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.List;

@Setter
@Getter
@Entity
public class Category extends BaseModel {

    private String name;

    private String description;

//    @OneToMany(fetch = jakarta.persistence.FetchType.EAGER, mappedBy = "category")
//    private List<Product> products;

//    //1. When Fetch Type is Lazy and Fetch Mode is select. 2 select query will be run if we ask
//    //for product details. If we don't ask for product details anywhere in our code then only 1 select query
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "category")
    @Fetch(FetchMode.SELECT)
    private List<Product> products;

//    2. When Fetch Type is Eager and Fetch Mode is select. 2 select query will be run.
//    irrespective of if we want products or not.
//    @OneToMany(fetch = FetchType.EAGER, mappedBy = "category")
//    @Fetch(FetchMode.SELECT)
//    private List<Product> products;

    //3. When fetch type is LAZY and mode is JOIN. 1 join query will be run
    // irrespective of if we want products or not. LAZY + JOIN = EAGER
//    @OneToMany(fetch = FetchType.LAZY, mappedBy = "category")
//    @Fetch(FetchMode.JOIN)
//    private List<Product> products;

    //4. When fetch type is EAGER and mode is JOIN. 1 join query will be run
    //  irrespective of if we want products or not.
//    @OneToMany(fetch = FetchType.EAGER, mappedBy = "category")
//    @Fetch(FetchMode.JOIN)
//    private List<Product> products;

//    //5. When fetch type is LAZY and mode is SUBSELECT. 2 select query will be run if we ask for products
//    //  and 1 select query if we don't want the product.
//    @OneToMany(fetch = FetchType.LAZY, mappedBy = "category")
//    @Fetch(FetchMode.SUBSELECT)
//    private List<Product> products;

    //6. When fetch type is EAGER and mode is SUBSELECT. 2 select query will be run irrespective if we ask for products
    //  or not in the case where we are asking for the ids. If we ask for al the category ids then (n + 1) problem will be resolved
    /**
     * Important to note - If we ask for a category id and based on the category if products has to be found then
     * 2 select queries will run as it will be faster that subqueries
     **/
//    @OneToMany(fetch = FetchType.EAGER, mappedBy = "category")
//    @Fetch(FetchMode.SUBSELECT)
//    private List<Product> products;


    /**
     * With the help of the annotation @BatchSize this n+1 problem can be resolved as the products will be accumulated based on the batch size that we give.
     * Ex: If there are 50 categories and if we give batch size as 10 then one query will be executed to get all the category ids, and then 10 categories will be
     * given in the Products table and then again 10 till all the 50 categories are found.
     * So, in total it will be 1 + 5 Queries
     *
     **/
//    @OneToMany(fetch = FetchType.EAGER, mappedBy = "category")
//    @Fetch(FetchMode.SELECT)
//    @BatchSize(size = 2)
//    private List<Product> products;

}
