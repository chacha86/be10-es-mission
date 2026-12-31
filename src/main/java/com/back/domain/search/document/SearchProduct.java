package com.back.domain.search.document;

import com.back.domain.product.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

import java.text.Normalizer;

@Document(indexName = "products")
@Setting(settingPath = "elasticsearch/products-settings.json")
@Getter
@AllArgsConstructor
public class SearchProduct {

    @Id
    private String id;

    @Field(
            type = FieldType.Text, analyzer = "korean_index_analyzer",
            searchAnalyzer = "korean_search_analyzer"
    )
    private String name;

    @Field(type = FieldType.Keyword)
    private String category;

    @Field(
            type = FieldType.Text,
            analyzer = "autocomplete_analyzer",
            searchAnalyzer = "standard"
    )
    private String autoName;

    @Field(
            type = FieldType.Text,
            analyzer = "whitespace"
    )
    private String jamoName;

    public static SearchProduct from(Product product) {
        return new SearchProduct(
                String.valueOf(product.getId()),
                product.getName(),
                product.getCategory(),
                product.getName(),
                Normalizer.normalize(
                        product.getName(),
                        Normalizer.Form.NFD
                )
        );
    }
}