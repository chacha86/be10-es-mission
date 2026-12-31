package com.back.domain.product.search.document;

import com.back.domain.product.product.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

@Document(indexName = "products")
@Setting(settingPath = "elasticsearch/products-settings.json")
@Getter
@AllArgsConstructor
public class SearchProduct {
    @Id
    private String id;

    @Field(type = FieldType.Text, analyzer = "korean_index_analyzer")
    private String name;

    @Field(type = FieldType.Keyword)
    private String category;

    public static SearchProduct from(Product product) {
        return new SearchProduct(
                String.valueOf(product.getId()),
                product.getName(),
                product.getCategory()
        );
    }
}
