package com.demo.product;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper {
    List<ProductResponse> selectAllProducts();
    ProductResponse selectProduct(long id);
    List<ProductResponse> selectProductsByIds(List<Long> ids);
    int updateStocks(List<Long> ids);
    int selectSoldOutCount();
}
