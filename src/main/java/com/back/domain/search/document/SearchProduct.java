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

@Setting(settingPath = "elasticsearch/products-settings.json")
@Document(indexName = "products")
@Getter
@AllArgsConstructor
public class SearchProduct {
    @Id
    private String id;

    @Field(type = FieldType.Text, analyzer = "korean_index_analyzer", searchAnalyzer = "korean_search_analyzer")
    private String name;

    @Field(type = FieldType.Text, analyzer = "autocomplete_analyzer", searchAnalyzer = "standard")
    private String autoName;

    @Field(type = FieldType.Text, analyzer = "korean_index_analyzer", searchAnalyzer = "korean_search_analyzer")
    private String normalizedName;

    @Field(type = FieldType.Keyword)
    private String category;

    public static SearchProduct from(Product product){
        return new SearchProduct(
                product.getId().toString(),
                product.getName(),
                product.getName(),
                Normalizer.normalize(product.getName(), Normalizer.Form.NFD),
                product.getCategory()
        );
    }
}
